package com.soft863.web.controller.biz;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.project.BizProjectOfferDetail;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.vo.BizBuildScheduleVO;
import com.soft863.biz.service.IBizProjectInfoService;
import com.soft863.biz.service.IBizProjectOfferDetailService;
import com.soft863.biz.service.IBizProjectScheduleService;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.constant.HttpStatus;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.common.core.page.PageDomain;
import com.soft863.common.core.page.TableSupport;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.minio.MinioUtils;
import com.soft863.system.service.ISysUserService;
import com.soft863.wx.service.IWxClientService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 项目管理Controller
 *
 * @author soft863
 * @date 2025-03-28
 */
@RestController
@Api(tags = "PC端_项目管理")
@RequestMapping("/biz/project")
public class BizProjectInfoController extends BaseController
{
    @Autowired
    private IBizProjectInfoService bizProjectInfoService;

    @Autowired
    private IWxClientService wxClientService;

    @Autowired
    private IBizProjectScheduleService bizProjectScheduleService;

    @Autowired
    private IBizProjectOfferDetailService bizProjectOfferDetailService;

    @Autowired
    private ISysUserService userService;

    @Value("${export.template.basePath}")
    private String templateBasePath;

    @Autowired
    private MinioUtils minioUtils;

    @Value("${minio.bucketName}")
    private String minioBucketName;

    /**
     * 查询项目管理列表
     */
    //@PreAuthorize("@ss.hasPermi('system:info:list')")
    @ApiOperation(value = "项目管理列表")
    @GetMapping("/list")
    public TableDataInfo list(BizProjectInfo bizProjectInfo)
    {
        /**获取当前登录用户**/
        SysUser user = userService.selectUserById(SecurityUtils.getUserId());
        if(user != null){
            /**团队负责人只看本团队的项目**/
            if(user.getRoleKey().equals("foreman")){
                if(StringUtils.isNotNull(user.getTeamId())){
                    bizProjectInfo.setTeamId(Long.parseLong(user.getTeamId()));
                }else {
                    return getDataTable(null);
                }
            }
            /**管家只看自己所在的项目**/
            if(user.getRoleKey().equals("majordomo")){
                bizProjectInfo.setUserId(user.getUserId());
            }
        }
        List<BizProjectInfo> list = bizProjectInfoService.selectBizProjectInfoList(bizProjectInfo);
        /**手动分页**/
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        List<BizProjectInfo> resList = list.stream().skip((pageNum - 1) * pageSize).limit(pageSize).collect(Collectors.toList());
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setRows(resList);
        rspData.setTotal(list.size());
        return rspData;
    }

    /**
     * 导出项目管理列表
     */
    //@PreAuthorize("@ss.hasPermi('system:info:export')")
    @Log(title = "项目管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizProjectInfo bizProjectInfo)
    {
        List<BizProjectInfo> list = bizProjectInfoService.selectBizProjectInfoList(bizProjectInfo);
        ExcelUtil<BizProjectInfo> util = new ExcelUtil<BizProjectInfo>(BizProjectInfo.class);
        util.exportExcel(response, list, "项目管理数据");
    }

    /**
     * 获取项目管理详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:info:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "项目管理详情")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bizProjectInfoService.selectBizProjectInfoById(id));
    }

    /**
     * 新增项目管理
     */
    //@PreAuthorize("@ss.hasPermi('system:info:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "项目管理", businessType = BusinessType.INSERT)
    @ApiOperation(value = "新增_项目管理")
    @PostMapping
    public AjaxResult add(@RequestBody BizProjectInfo bizProjectInfo) throws Exception {
        /**提交项目管理**/
        if(StringUtils.isNotNull(bizProjectInfo.getStatus()) && "1".equals(bizProjectInfo.getStatus())){
            if(StringUtils.isNull(bizProjectInfo.getStartDate())){
                return AjaxResult.error("客户尚未确定施工日期，只能保存，不能提交！");
            }
        }
        /**判断客户信息**/
        if(StringUtils.isNotNull(bizProjectInfo.getScheduleList())){
            bizProjectInfo.getScheduleList().stream().forEach(schedule ->{
                if(StringUtils.isNotEmpty(schedule.getClientPhone())){
                    WxClient wxClient = wxClientService.selectWxClientByPhone(schedule.getClientPhone());
                    if(wxClient != null){
                        schedule.setClientPhone(wxClient.getPhone());
                        schedule.setClientId(wxClient.getId());
                    }else {
                        schedule.setMsg("客户不存在，请检查之后再导入");
                    }
                }
            });
        }
        String msg = bizProjectInfoService.insertBizProjectInfo(bizProjectInfo);
        if(msg.contains("抱歉")){
            return AjaxResult.error(msg);
        }
        return AjaxResult.success(msg);
    }

    /**
     * 修改项目管理
     */
    //@PreAuthorize("@ss.hasPermi('system:info:edit')")
    @Transactional(rollbackFor = Exception.class)
    @Log(title = "项目管理", businessType = BusinessType.UPDATE)
    @ApiOperation(value = "编辑_项目管理")
    @PutMapping
    public AjaxResult edit(@RequestBody BizProjectInfo bizProjectInfo) {
        /**提交项目管理**/
        if(StringUtils.isNotNull(bizProjectInfo.getStatus()) && "1".equals(bizProjectInfo.getStatus())){
            BizProjectInfo projectInfo = bizProjectInfoService.selectBizProjectInfoById(bizProjectInfo.getId());
            if(projectInfo != null){
                if(StringUtils.isNull(projectInfo.getStartDate())){
                    return AjaxResult.error("客户尚未确定施工日期，只能保存，不能提交！");
                }else {
                    bizProjectInfo.setStage("0");
                }
            }
        }
        return toAjax(bizProjectInfoService.updateBizProjectInfo(bizProjectInfo));
    }

    /**
     * 删除项目管理
     */
    //@PreAuthorize("@ss.hasPermi('system:info:remove')")
    @Log(title = "项目管理", businessType = BusinessType.DELETE)
    @ApiOperation(value = "删除_项目管理")
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        /**查询要删除的数据是否是进行中或已完成的项目**/
        List<BizProjectInfo> infoList = bizProjectInfoService.getProjectByDelete(StringUtils.join(Arrays.asList(ids),","));
        if(infoList.size() > 0){
            return AjaxResult.error("只能删除未开始的项目，请您重新选择！");
        }
        return toAjax(bizProjectInfoService.deleteBizProjectInfoByIds(ids));
    }


    /**
     * 提交_项目管理
     */
    //@PreAuthorize("@ss.hasPermi('system:info:add')")
    @Transactional(rollbackFor = Exception.class)
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "项目管理", businessType = BusinessType.INSERT)
    @ApiOperation(value = "提交_项目管理")
    @GetMapping("/submit/{id}")
    public AjaxResult submit(@PathVariable("id") Long id)
    {
        return toAjax(bizProjectInfoService.submitProject(id));
    }

    @Log(title = "项目管理", businessType = BusinessType.INSERT)
    @ApiOperation(value = "管家_项目管理（装修报价、设计师信息）")
    @GetMapping("/getProjectByButler")
    public AjaxResult getProjectByButler(@RequestParam("projectId") Long projectId)
    {
        return AjaxResult.success(bizProjectInfoService.getProjectByButler(projectId));
    }

    /**
     * 項目管理导出模板
     * @param type
     * @param response
     * @throws Exception
     */
    @PostMapping("/downLoad")
    @ApiOperation(value = "模板导出_1、报价，2、排期")
    public void doGet(@RequestParam("type") String type, HttpServletResponse response) throws Exception {
        String filePath = templateBasePath+"详细报价模版.xlsx";
        String fileName = "详细报价模版.xlsx";
        if(type.equals("2")){
            filePath = templateBasePath+"施工排期模版.xlsx";
            fileName = "施工排期模版.xlsx";
        }
        File file = new File(filePath);
        Workbook workbook = WorkbookFactory.create(file);
        Sheet sheet = workbook.getSheetAt(0);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        sheet.getWorkbook().write(outputStream);
        byte[] byteArray = outputStream.toByteArray();
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.addHeader("Content-Disposition", "attachment; filename=" + URLEncoder.encode(fileName,"UTF-8"));
        response.setContentLength(byteArray.length);
        response.getOutputStream().write(byteArray);
        outputStream.flush();
        outputStream.close();
    }

    /**
     * 通用上传请求（单个）
     */
    @ApiOperation(value = "项目管理_导入排期、报价")
    @PostMapping("/upload")
    public AjaxResult uploadFile(@RequestParam("file") MultipartFile file,
                                 @RequestParam("folder") String folder,
                                 @RequestParam("type") String type,
                                 @RequestParam(value = "projectCode",required = false) String projectCode) throws Exception
    {
        AjaxResult ajax = AjaxResult.success();
        try
        {
            /**上传信息**/
            if(type.equals("1")){
                /**详细报价**/
                ExcelUtil<BizProjectOfferDetail> offerDetailExcelUtil = new ExcelUtil<>(BizProjectOfferDetail.class);
                List<BizProjectOfferDetail> offerDetailList = offerDetailExcelUtil.importExcel(file.getInputStream());
                String msg = bizProjectOfferDetailService.importDataByImport(offerDetailList,projectCode);
                if(msg.contains("抱歉")){
                    return AjaxResult.success(msg);
                }
            }else {
                ExcelUtil<BizProjectSchedule> scheduleExcelUtil = new ExcelUtil<>(BizProjectSchedule.class);
                List<BizProjectSchedule> scheduleList = scheduleExcelUtil.importExcel(file.getInputStream(),1);
                /**判断客户信息**/
                if(StringUtils.isNotNull(scheduleList)){
                    scheduleList.stream().forEach(schedule ->{
                        if(StringUtils.isNotEmpty(schedule.getClientPhone())){
                            WxClient wxClient = wxClientService.selectWxClientByPhone(schedule.getClientPhone());
                            if(wxClient != null){
                                schedule.setClientPhone(wxClient.getPhone());
                                schedule.setClientId(wxClient.getId());
                            }else {
                                schedule.setMsg("客户不存在，请检查之后再导入");
                            }
                        }
                    });
                }
                /**导入排期数据**/
                String msg = bizProjectScheduleService.importDataByImport(scheduleList,projectCode);
                if(msg.contains("抱歉")){
                    return AjaxResult.success(msg);
                }
            }
            Map<String, Object> map = minioUtils.uploadFile(minioBucketName, file,folder);
            String fileName = minioBucketName+"/" + map.get("fileName");
            String url = fileName;//保存相对路径
            ajax.put("fileName", file.getOriginalFilename());
            ajax.put("filePath", url);
            ajax.put("url", url);
            if(type.equals("1")){
                /**导入报价之后，计算总费用保存至项目管理**/
                BizProjectInfo bizProjectInfo = new BizProjectInfo();
                bizProjectInfo.setExpense(bizProjectOfferDetailService.getTotalNum(projectCode));
                bizProjectInfo.setProjectCode(projectCode);
                bizProjectInfoService.updateProjectByCode(bizProjectInfo);
            }else {
                /**导入排期后，更新项目施工结束时间**/
                BizBuildScheduleVO scheduleVO = bizProjectScheduleService.getBuildDateByItem(null,projectCode);
                if(scheduleVO != null){
                    BizProjectInfo bizProjectInfo = new BizProjectInfo();
                    bizProjectInfo.setEndDate(scheduleVO.getEndDate());
                    bizProjectInfo.setProjectCode(projectCode);
                    bizProjectInfoService.updateProjectByCode(bizProjectInfo);
                }
            }
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
        return ajax;
    }

}
