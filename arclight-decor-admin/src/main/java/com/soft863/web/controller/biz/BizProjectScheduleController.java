package com.soft863.web.controller.biz;

import java.util.List;

import com.soft863.biz.domain.BizSetBuildWorker;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.vo.BizBuildScheduleListVO;
import com.soft863.biz.service.IBizProjectScheduleService;
import com.soft863.biz.service.IBizSetBuildWorkerService;
import com.soft863.common.annotation.Log;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.wx.service.IWxClientService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 项目管理_施工排期Controller
 *
 * @author soft863
 * @date 2025-03-31
 */
@RestController
@Api(tags = "PC端_项目管理_施工排期")
@RequestMapping("/biz/schedule")
public class BizProjectScheduleController extends BaseController
{
    @Autowired
    private IBizProjectScheduleService bizProjectScheduleService;

    @Autowired
    private IWxClientService wxClientService;

    @Autowired
    private IBizSetBuildWorkerService setBuildWorkerService;

    /**
     * 查询项目管理_施工排期列表
     */
    //@PreAuthorize("@ss.hasPermi('system:schedule:list')")
    @ApiOperation(value = "施工排期列表")
    @GetMapping("/list")
    public AjaxResult list(BizProjectSchedule bizProjectSchedule)
    {
        List<BizProjectSchedule> list = bizProjectScheduleService.selectBizProjectScheduleList(bizProjectSchedule);
        return AjaxResult.success(list);
    }

    /**
     * 获取项目管理_施工排期详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:schedule:query')")
    @ApiOperation(value = "施工排期详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bizProjectScheduleService.selectBizProjectScheduleById(id));
    }

    /**
     * 导入施工排期
     * @return
     */
    @ApiOperation(value = "导入_施工排期")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, @RequestParam("projectCode") String projectCode) throws Exception {
        ExcelUtil<BizProjectSchedule> scheduleExcelUtil = new ExcelUtil<BizProjectSchedule>(BizProjectSchedule.class);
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
        return AjaxResult.success(bizProjectScheduleService.importDataByImport(scheduleList,projectCode));
    }


    /**
     * 设置项目内容负责人
     */
    @ApiOperation(value = "项目施工计划_设置项目内容负责人")
    @Log(title = "设置项目内容负责人", businessType = BusinessType.UPDATE)
    @PostMapping
    public AjaxResult add(@RequestBody BizSetBuildWorker setBuildWorker)
    {
        return toAjax(setBuildWorkerService.insertBizSetBuildWorker(setBuildWorker));
    }

    @ApiOperation(value = "项目管理_根据项目编号获取施工排期")
    @GetMapping("/getList/{projectCode}")
    public TableDataInfo getList(@PathVariable("projectCode") String projectCode)
    {
        startPage();
        BizProjectSchedule bizProjectSchedule = new BizProjectSchedule();
        bizProjectSchedule.setProjectCode(projectCode);
        List<BizProjectSchedule> list = bizProjectScheduleService.selectBizProjectScheduleList(bizProjectSchedule);
        return getDataTable(list);
    }

    @ApiOperation(value = "项目管理_编辑施工排期")
    @PostMapping("/editSchedule")
    public AjaxResult editSchedule(@RequestBody BizProjectSchedule bizProjectSchedule)
    {
        return toAjax(bizProjectScheduleService.updateBizProjectSchedule(bizProjectSchedule));
    }

    @ApiOperation(value = "团队负责人_施工排期列表")
    @GetMapping("/getList")
    public AjaxResult getList(@RequestParam("projectCode") String projectCode,
                              @RequestParam(value = "item",required = false) String item)
    {
        BizBuildScheduleListVO scheduleListVO = bizProjectScheduleService.getScheduleVOList(projectCode, item);
        return AjaxResult.success(scheduleListVO);
    }
}
