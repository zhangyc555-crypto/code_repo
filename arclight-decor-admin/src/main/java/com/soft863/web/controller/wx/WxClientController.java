package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizWarrantyInfo;
import com.soft863.biz.domain.project.*;
import com.soft863.biz.domain.response.BizFitmentTeamVO;
import com.soft863.biz.domain.vo.BizBuildAchievementVO;
import com.soft863.biz.domain.vo.BizBuildCheckVO;
import com.soft863.biz.mapper.BizBuildCheckFileMapper;
import com.soft863.biz.mapper.BizFitmentTeamMemberMapper;
import com.soft863.biz.service.*;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.constant.HttpStatus;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.common.core.page.PageDomain;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.core.page.TableSupport;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.weixin.cp.WxSendMessageUtil;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.service.ISysMessageService;
import com.soft863.system.service.ISysUserService;
import com.soft863.wx.service.IWxClientService;
import com.soft863.wx.domain.WxBuildClockIn;
import com.soft863.wx.domain.WxClientCollectRecord;
import com.soft863.wx.domain.WxMaterialAlterApply;
import com.soft863.wx.domain.WxMaterialAlterAudit;
import com.soft863.wx.domain.vo.WxClientMineVO;
import com.soft863.wx.domain.vo.WxClockRecordVO;
import com.soft863.wx.domain.vo.WxServiceInfoVO;
import com.soft863.wx.mapper.WxMaterialAlterRecordMapper;
import com.soft863.wx.service.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 微信小程序_客户信息Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "wx_小程序端（客户）")
@RequestMapping("/wx/client")
public class WxClientController extends BaseController
{
    @Autowired
    private IWxClientService wxClientService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWxClientCollectRecordService clientCollectRecordService;
    @Autowired
    private IBizProjectInfoService bizProjectInfoService;
    @Autowired
    private IBizProjectScheduleService bizProjectScheduleService;
    @Autowired
    private IWxBuildClockInService clockInService;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private IWxMaterialAlterApplyService alterApplyService;
    @Autowired
    private IWxMaterialAlterAuditService alterAuditService;
    @Autowired
    private IBizBuildProblemFeedbackService bizBuildProblemFeedbackService;
    @Autowired
    private IBizBuildProblemFeedbackAuditService bizBuildProblemFeedbackAuditService;
    @Autowired
    private IBizBuildEvaluateRecordService bizBuildEvaluateRecordService;
    @Autowired
    private IBizBuildPostponeRecordService bizBuildPostponeRecordService;
    @Autowired
    private IBizBuildCheckRecordService bizBuildCheckRecordService;
    @Autowired
    private IBizBuildCheckRecordDetailService bizBuildCheckRecordDetailService;
    @Autowired
    private IBizBuildEffectRecordService bizBuildEffectRecordService;
    @Autowired
    private IBizBuildEffectDetailRecordService bizBuildEffectDetailRecordService;
    @Autowired
    private IBizProjectInfoService projectInfoService;
    @Autowired
    private IBizFitmentTeamService teamService;
    @Autowired
    private IWxWorkAlbumService wxWorkAlbumService;
    @Autowired
    private IBizFitmentTeamService fitmentTeamService;
    @Autowired
    private IBizProjectOfferDetailService bizProjectOfferDetailService;
    @Autowired
    private IBizProductService bizProductService;
    @Autowired
    private IBizWarrantyInfoService bizWarrantyInfoService;
    @Autowired
    private BizFitmentTeamMemberMapper fitmentTeamMemberMapper;
    @Autowired
    private BizBuildCheckFileMapper bizBuildCheckFileMapper;
    @Autowired
    private WxMaterialAlterRecordMapper alterRecordMapper;
    @Autowired
    private WxSendMessageUtil sendMessageUtil;

    /**
     * 查询微信小程序_客户信息列表
     */
   //@PreAuthorize("@ss.hasPermi('system:client:list')")
    @ApiOperation(value = "客户信息列表")
    @GetMapping("/list")
    public TableDataInfo list(WxClient wxClient)
    {
        startPage();
        List<WxClient> list = wxClientService.selectWxClientList(wxClient);
        return getDataTable(list);
    }

   //@PreAuthorize("@ss.hasPermi('system:client:export')")
    @ApiOperation(value = "编辑_客户信息")
    @Log(title = "编辑_客户信息", businessType = BusinessType.UPDATE)
    @PostMapping("/updateClient")
    public AjaxResult updateClient(@RequestBody WxClient wxClient)
    {
        return toAjax(wxClientService.updateWxClient(wxClient));
    }

    @ApiOperation(value = "禁用/启用_客户")
    @Log(title = "禁用/启用_客户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult editClientStatus(@RequestBody WxClient wxClient)
    {
        return toAjax(wxClientService.updateWxClient(wxClient));
    }

    /**
     * 获取微信小程序_客户信息详细信息
     */
   //@PreAuthorize("@ss.hasPermi('system:client:query')")
    @ApiOperation(value = "客户信息详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxClientService.selectWxClientById(id));
    }

    @ApiOperation(value = "管家列表")
    @GetMapping("/getMajordomoList")
    public TableDataInfo getMajordomoList(@RequestParam("clientId") Long clientId)
    {
        startPage();
        List<SysUser> list = userService.getClientUserByRoleKey("majordomo",clientId);
        return getDataTable(list);
    }

    @ApiOperation(value = "我的收藏列表")
    @GetMapping("/getMyCollectList")
    public TableDataInfo getMyCollectList(@RequestParam("type") String type,
                                          @RequestParam("clientId") Long clientId)
    {
        startPage();
        /**管家、设计师列表**/
        if(type.equals("0") || type.equals("2")){
            return getDataTable(userService.getCollectMajordomoList(clientId,type));
        }
        /**施工团队列表**/
        if(type.equals("1")){
            List<BizFitmentTeamVO> teamVOList = fitmentTeamService.getCollectTeamList(clientId);
            if(teamVOList.size() > 0){
                teamVOList.stream().forEach(t ->{
                    t.setTeamMemberList(fitmentTeamMemberMapper.selectListByTeamId(t.getId()));
                });
            }
            /**手动分页**/
            PageDomain pageDomain = TableSupport.buildPageRequest();
            Integer pageNum = pageDomain.getPageNum();
            Integer pageSize = pageDomain.getPageSize();
            List<BizFitmentTeamVO> resList = teamVOList.stream().skip((pageNum - 1) * pageSize).limit(pageSize).collect(Collectors.toList());
            TableDataInfo rspData = new TableDataInfo();
            rspData.setCode(HttpStatus.SUCCESS);
            rspData.setRows(resList);
            rspData.setTotal(resList.size());
            return rspData;
        }
        /**商品列表**/
        if(type.equals("3")){
            return getDataTable(bizProductService.getCollectProductList(clientId));
        }
        return getDataTable(null);
    }

    @ApiOperation(value = "收藏/取消收藏（通用）")
    @PostMapping("/setCollect")
    public AjaxResult setCollect(@RequestBody WxClientCollectRecord wxClientCollectRecord)
    {
        int res;
        if(wxClientCollectRecord.getIsCollect().equals("1")){
            /**收藏**/
            res = clientCollectRecordService.insertWxClientCollectRecord(wxClientCollectRecord);
        }else {
            /**取消收藏**/
            res = clientCollectRecordService.CancelCollect(wxClientCollectRecord);
        }
        return toAjax(res);
    }

    @ApiOperation(value = "添加到我的项目（通用）")
    @PostMapping("/updateMyProject")
    public AjaxResult updateMyProject(@RequestBody BizProjectInfo bizProjectInfo)
    {
        return toAjax(bizProjectInfoService.setMyProject(bizProjectInfo));
    }

    @ApiOperation(value = "项目详情_施工团队")
    @GetMapping("/getTeamInfo")
    public AjaxResult getTeamInfo(@RequestParam("projectId") Long projectId)
    {
        BizProjectInfo projectInfo = projectInfoService.getProjectInfoById(projectId);
        if(projectInfo != null){
            if(projectInfo.getTeamId()!=null){
                return AjaxResult.success(teamService.getFitmentTeamVOById(projectInfo.getTeamId(),projectInfo.getClientId()));
            }else {
                return AjaxResult.error("暂未绑定施工团队！！！");
            }
        }
        return AjaxResult.error("暂未绑定施工团队！！！");
    }

    @ApiOperation(value = "团队列表_施工团队")
    @GetMapping("/getTeamList")
    public TableDataInfo getTeamList(@RequestParam("clientId") Long clientId)
    {
        List<BizFitmentTeamVO> teamVOList = fitmentTeamService.getFitmentTeamList(clientId);
        if(teamVOList.size() > 0){
            teamVOList.stream().forEach(t ->{
                t.setTeamMemberList(fitmentTeamMemberMapper.selectListByTeamId(t.getId()));
            });
        }
        /**手动分页**/
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        List<BizFitmentTeamVO> resList = teamVOList.stream().skip((pageNum - 1) * pageSize).limit(pageSize).collect(Collectors.toList());
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setRows(resList);
        rspData.setTotal(resList.size());
        return rspData;
    }

    @ApiOperation(value = "工人详情")
    @GetMapping("/getWorkInfo")
    public AjaxResult getWorkInfo(@RequestParam("userId") Long userId)
    {
        return AjaxResult.success(wxWorkAlbumService.getAlbumList(userId));
    }

    @ApiOperation(value = "我的")
    @GetMapping("/getClientFitment")
    public AjaxResult getClientFitment(@RequestParam("openId") String openId)
    {
        WxClientMineVO wxMineVO = wxClientService.getMineInfo(openId);
        return AjaxResult.success(wxMineVO);
    }

    @ApiOperation(value = "项目跟进")
    @GetMapping("/getProjectFollowList")
    public AjaxResult getProjectFollowList(BizProjectInfo bizProjectInfo)
    {
        return AjaxResult.success(bizProjectInfoService.getProjectInfoList(bizProjectInfo));
    }

    @ApiOperation(value = "项目详情")
    @GetMapping("/getProjectDetail/{projectId}")
    public AjaxResult getProjectDetail(@PathVariable("projectId") Long projectId)
    {
        return AjaxResult.success(bizProjectInfoService.selectBizProjectInfoById(projectId));
    }

    @ApiOperation(value = "施工计划")
    @GetMapping("/getBuildPlan")
    public AjaxResult getBuildPlan(@RequestParam(value = "item",required = false) String item,
                                   @RequestParam("projectCode") String projectCode)
    {
        return AjaxResult.success(bizProjectScheduleService.getBuildDateByItem(item,projectCode));
    }

    @ApiOperation(value = "施工计划_项目内容")
    @GetMapping("/getBuildPlanDetail")
    public AjaxResult getBuildPlanDetail(@RequestParam(value = "item",required = false) String item,
                                   @RequestParam("dateStr") String dateStr,
                                   @RequestParam("projectCode") String projectCode) throws ParseException {
        return AjaxResult.success(bizProjectScheduleService.getBuildPlan(item,projectCode,dateStr));
    }

    @ApiOperation(value = "施工成果")
    @GetMapping("/getBuildAchievement")
    public AjaxResult getBuildAchievement(@RequestParam(value = "item",required = false) String item,
                                          @RequestParam("projectId") Long projectId)
    {
        BizBuildAchievementVO achievementVO = bizBuildEffectRecordService.getBuildAchievement(item, projectId);
        return AjaxResult.success(achievementVO);
    }

    @ApiOperation(value = "施工成果详情")
    @GetMapping("/getAchievementDetail")
    public AjaxResult getAchievementDetail(@RequestParam("effectId") Long effectId)
    {
        BizBuildEffectRecord record = bizBuildEffectRecordService.selectBizBuildEffectRecordById(effectId);
        if(record != null){
            BizBuildEffectDetailRecord detailRecord = new BizBuildEffectDetailRecord();
            detailRecord.setEffectId(effectId);
            record.setDetailRecordList(bizBuildEffectDetailRecordService.selectBizBuildEffectDetailRecordList(detailRecord));
        }
        return AjaxResult.success(record);
    }

    /**
     * 施工记录_施工阶段
     */
    @ApiOperation(value = "施工记录_施工阶段")
    @GetMapping("/buildTypeList")
    public AjaxResult buildTypeList(@RequestParam("projectCode") String projectCode)
    {
        List<String> list = bizProjectScheduleService.getBuildItem(projectCode);
        return AjaxResult.success(list);
    }

    @ApiOperation(value = "管家、团队负责人_查看施工记录")
    @GetMapping("/workBuildList")
    public AjaxResult workBuildList(@RequestParam(value = "item",required = false) String item,
                                    @RequestParam("projectId") Long projectId)
    {
        WxClockRecordVO recordVO = clockInService.getClockInfo(item,projectId);
        return AjaxResult.success(recordVO);
    }

    /**
     * 施工记录
     */
    @ApiOperation(value = "施工记录_管家打卡记录")
    @GetMapping("/buildList")
    public TableDataInfo buildList(WxBuildClockIn wxBuildClockIn)
    {
        startPage();
        wxBuildClockIn.setRoleKey("majordomo");
        List<WxBuildClockIn> list = clockInService.selectWxBuildClockInList(wxBuildClockIn);
        return getDataTable(list);
    }

    @ApiOperation(value = "材料变更列表")
    @GetMapping("/getMaterialsList")
    public TableDataInfo getMaterialsList(@RequestParam("projectCode") String projectCode,
                                          @RequestParam(value = "item",required = false) String item)
    {
        startPage();
        WxMaterialAlterApply alterApply = new WxMaterialAlterApply();
        alterApply.setProjectCode(projectCode);
        alterApply.setItem(item);
        return getDataTable(alterApplyService.selectWxMaterialAlterApplyList(alterApply));
    }

    @ApiOperation(value = "材料审批详情")
    @GetMapping("/getMaterialsAuditList")
    public AjaxResult getMaterialsAuditList(@RequestParam("applyId") Long applyId)
    {
        return AjaxResult.success(alterAuditService.getAlterDetail(applyId));
    }

    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "客户材料审批")
    @PostMapping("/addMaterialsAudit")
    public AjaxResult addMaterialsAudit(@RequestBody WxMaterialAlterAudit alterAudit)
    {
        alterAudit.setType("0");
        return toAjax(alterAuditService.insertWxMaterialAlterAudit(alterAudit));
    }

    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "新增问题反馈")
    @PostMapping("/addProblem")
    public AjaxResult addProblem(@RequestBody BizBuildProblemFeedback bizBuildProblemFeedback)
    {
        return toAjax(bizBuildProblemFeedbackService.insertBizBuildProblemFeedback(bizBuildProblemFeedback));
    }

    /**
     * 问题反馈
     */
    @ApiOperation(value = "问题反馈列表")
    @GetMapping("/getProblemList")
    public TableDataInfo getProblemList(BizBuildProblemFeedback bizBuildProblemFeedback)
    {
        startPage();
        List<BizBuildProblemFeedback> bizBuildProblemFeedbackList = bizBuildProblemFeedbackService.selectBizBuildProblemFeedbackList(bizBuildProblemFeedback);
        return getDataTable(bizBuildProblemFeedbackList);
    }

    /**
     * 问题反馈详情
     */
    @ApiOperation(value = "问题反馈详情")
    @GetMapping("/getProblemDetailList/{questionId}")
    public AjaxResult getProblemDetailList(@PathVariable("questionId") Long questionId)
    {
        BizBuildProblemFeedbackAudit feedbackAudit = new BizBuildProblemFeedbackAudit();
        feedbackAudit.setQuestionId(questionId);
        List<BizBuildProblemFeedbackAudit> auditList = bizBuildProblemFeedbackAuditService.selectBizBuildProblemFeedbackAuditList(feedbackAudit);
        return AjaxResult.success(auditList);
    }

    /**
     * 问题审核
     */
    @ApiOperation(value = "客户_问题审核")
    @PostMapping("/addAudit")
    public AjaxResult addAudit(@RequestBody BizBuildProblemFeedbackAudit feedbackAudit)
    {
        if(feedbackAudit.getAuditStatus().equals("1")){
            feedbackAudit.setStatus("6");
        }else {
            feedbackAudit.setStatus("7");
        }
        return toAjax(bizBuildProblemFeedbackAuditService.insertBizBuildProblemFeedbackAudit(feedbackAudit));
    }


    /**
     * 施工评价
     */
    @ApiOperation(value = "施工评价记录")
    @GetMapping("/getEvaluateList")
    public TableDataInfo getProblemList(BizBuildEvaluateRecord bizBuildEvaluateRecord)
    {
        startPage();
        List<BizBuildEvaluateRecord> evaluateRecordList = bizBuildEvaluateRecordService.selectBizBuildEvaluateRecordList(bizBuildEvaluateRecord);
        return getDataTable(evaluateRecordList);
    }

    /**
     * 施工评价
     */
    @ApiOperation(value = "施工评价")
    @PostMapping("/addEvaluate")
    public AjaxResult addEvaluate(@RequestBody BizBuildEvaluateRecord bizBuildEvaluateRecord)
    {
        return toAjax(bizBuildEvaluateRecordService.insertBizBuildEvaluateRecord(bizBuildEvaluateRecord));
    }


    /**
     * 延期通知
     */
    @ApiOperation(value = "延期通知")
    @GetMapping("/getPostponeList")
    public TableDataInfo getPostponeList(BizBuildPostponeRecord bizBuildPostponeRecord)
    {
        startPage();
        List<BizBuildPostponeRecord> postponeRecordList = bizBuildPostponeRecordService.selectBizBuildPostponeRecordList(bizBuildPostponeRecord);
        return getDataTable(postponeRecordList);
    }


    /**
     * 验收申请
     */
    @ApiOperation(value = "验收申请")
    @GetMapping("/getCheckList")
    public AjaxResult getCheckList(@RequestParam("projectId") Long projectId,
                                      @RequestParam(value = "type",required = false) String type)
    {
        BizBuildCheckVO buildCheckVO = bizBuildCheckRecordService.getBuildCheckInfo(projectId, type);
        return AjaxResult.success(buildCheckVO);
    }

    /**
     * 验收详情
     */
    @ApiOperation(value = "验收详情")
    @GetMapping("/getCheckDetailList/{checkId}")
    public AjaxResult getCheckDetailList(@PathVariable("checkId") Long checkId)
    {
        BizBuildCheckRecord checkRecord = bizBuildCheckRecordService.selectBizBuildCheckRecordById(checkId);
        if(checkRecord != null){
            /**材料申报集合**/
            checkRecord.setMaterialList(alterRecordMapper.getMaterialList(checkId,"2"));
            /**验收审批集合**/
            checkRecord.setDetailList(bizBuildCheckRecordDetailService.getCheckRecordDetailList(checkId));
            /**申请附件集合**/
            checkRecord.setFileList(bizBuildCheckFileMapper.getCheckFileList(checkId));
            return AjaxResult.success(checkRecord);
        }
        return AjaxResult.error();
    }

    @ApiOperation(value = "确认验收")
    @PostMapping("/setCheck")
    public AjaxResult setCheck(@RequestBody BizBuildCheckRecordDetail checkRecordDetail)
    {
        checkRecordDetail.setType("0");
        return toAjax(bizBuildCheckRecordDetailService.insertBizBuildCheckRecordDetail(checkRecordDetail));
    }

    @ApiOperation(value = "我的任务（通用）")
    @GetMapping("/getMyTask")
    public TableDataInfo getMyTask(@RequestParam("userId") Long userId,
                                   @RequestParam("type") String type,
                                   @RequestParam("projectCode") String projectCode,
                                   @RequestParam(value = "item",required = false) String item)
    {
        startPage();
        List<BizProjectSchedule> scheduleList;
                BizProjectSchedule projectSchedule = new BizProjectSchedule();
        /**客户**/
        if(type.equals("0")){
            projectSchedule.setClientId(userId);
        }
        /**管家**/
        if(type.equals("1")){
            projectSchedule.setMajordomoId(userId);
        }
        /**团队负责人**/
        if(type.equals("2")){
            projectSchedule.setOvermanId(userId);
        }
        projectSchedule.setProjectCode(projectCode);
        projectSchedule.setItem(item);
        /**获取任务**/
        scheduleList = bizProjectScheduleService.getBizProjectScheduleList(projectSchedule);
        /**团队负责人第二种情况（未导入则看设置的任务）**/
        if(type.equals("2") && (StringUtils.isNull(scheduleList) || scheduleList.size() == 0)){
            scheduleList = bizProjectScheduleService.getBizProjectScheduleListByWork(projectCode, userId,item);
        }
        /**工人**/
        if(type.equals("3")){
            scheduleList = bizProjectScheduleService.getBizProjectScheduleListByWork(projectCode, userId,item);
        }

        return getDataTable(scheduleList);
    }

    @ApiOperation(value = "详细报价")
    @GetMapping("/getOfferList")
    public TableDataInfo getOfferList(@RequestParam("projectCode") String projectCode)
    {
        startPage();
        BizProjectOfferDetail bizProjectOfferDetail = new BizProjectOfferDetail();
        bizProjectOfferDetail.setProjectCode(projectCode);
        List<BizProjectOfferDetail> list = bizProjectOfferDetailService.selectBizProjectOfferDetailList(bizProjectOfferDetail);
        return getDataTable(list);
    }

    @ApiOperation(value = "服务人员、团队详情")
    @GetMapping("/getServiceDetail")
    public AjaxResult getServiceDetail(@RequestParam("userId") Long userId,
                                       @RequestParam(value = "clientId",required = false) Long clientId,
                                       @RequestParam("type") String type)
    {
        WxServiceInfoVO infoVO = null;
        /**管家、设计师**/
        if(type.equals("0") || type.equals("2")){
            infoVO = wxClientService.getServiceInfo(userId,clientId,type);
        }
        /**团队**/
        if(type.equals("1")){
            infoVO = wxClientService.getTeamInfo(userId,clientId,type);
        }
        return AjaxResult.success(infoVO);
    }

    @ApiOperation(value = "服务人员/团队_案例列表")
    @GetMapping("/getServiceCaseList")
    public AjaxResult getServiceCaseList(@RequestParam("userId") Long userId,
                                         @RequestParam("type") String type)
    {
        return AjaxResult.success(wxClientService.getServiceCaseList(userId,type));
    }

    @ApiOperation(value = "被收藏集合")
    @GetMapping("/getCollectByUserId")
    public AjaxResult getCollectByUserId(@RequestParam("userId") Long userId,
                                         @RequestParam("type") String type)
    {
        return AjaxResult.success(wxClientService.getUserAvatarList(userId, type));
    }

    /**
     * 质保清单
     */
    @ApiOperation(value = "质保清单")
    @GetMapping("/getGuaranteeList")
    public AjaxResult getGuaranteeList(@RequestParam("projectId") Long projectId)
    {
        return AjaxResult.success(bizWarrantyInfoService.getWarrantyInfo(projectId));
    }

    /**
     * 确认质保清单
     */
    @ApiOperation(value = "确认质保清单")
    @PostMapping("/editGuarantee")
    public AjaxResult editGuarantee(@RequestBody BizWarrantyInfo warrantyInfo)
    {
        warrantyInfo.setProjectId(warrantyInfo.getProjectId());
        warrantyInfo.setVerifyDate(new Date());
        warrantyInfo.setStatus("2");
        return AjaxResult.success(bizWarrantyInfoService.editWarranty(warrantyInfo));
    }


    /**
     * 手动发送消息至企业微信
     */
    @ApiOperation(value = "手动发送企业微信消息")
    @GetMapping("/sendMessage")
    public AjaxResult sendMessage(@RequestParam("phone") String phone,
                                  @RequestParam("content") String content) throws Exception {
        /**获取token**/
        String accessToken = sendMessageUtil.getAccessToken();
        /**根据手机号码获取userId**/
        String toUser = sendMessageUtil.getWeChatUserId(accessToken,phone);
        sendMessageUtil.sendWeChatMessage(toUser,content,accessToken);
        return AjaxResult.success("消息发送成功");
    }

    @ApiOperation(value = "消息提醒列表")
    @GetMapping("/getMessageList")
    public TableDataInfo getMessageList(@RequestParam("userId") Long userId,
                                        @RequestParam(value = "type",required = false) String type)
    {
        startPage();
        SysMessage message = new SysMessage();
        message.setReceiverId(userId);
        message.setType(type);
        List<SysMessage> messageList = messageService.selectSysMessageList(message);
        if(messageList.size() > 0){
            /**更新消息已读**/
            messageList.stream().forEach(m ->{
                if(m.getStatus().equals("0")){
                    m.setStatus("1");
                    messageService.updateSysMessage(m);
                }
            });
        }
        return getDataTable(messageList);
    }
}
