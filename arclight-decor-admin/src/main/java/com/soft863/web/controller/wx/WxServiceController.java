package com.soft863.web.controller.wx;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.biz.domain.BizWarrantyInfo;
import com.soft863.biz.domain.project.*;
import com.soft863.biz.domain.vo.BizBuildAchievementVO;
import com.soft863.biz.domain.vo.BizBuildCheckVO;
import com.soft863.biz.mapper.BizBuildCheckFileMapper;
import com.soft863.biz.service.*;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.MessageTargetUserType;
import com.soft863.common.enums.MessageTemplateEnum;
import com.soft863.common.enums.MessageType;
import com.soft863.common.enums.WeiXinMpType;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.service.IPush;
import com.soft863.system.service.ISysDictDataService;
import com.soft863.system.service.ISysMessageService;
import com.soft863.system.service.ISysUserService;
import com.soft863.wx.service.IWxClientService;
import com.soft863.wx.domain.WxBuildClockIn;
import com.soft863.wx.domain.WxMaterialAlterApply;
import com.soft863.wx.domain.WxMaterialAlterAudit;
import com.soft863.wx.domain.WxMaterialEntranceWarn;
import com.soft863.wx.domain.vo.WxClockRecordVO;
import com.soft863.wx.domain.vo.WxServiceMineVO;
import com.soft863.wx.mapper.WxMaterialAlterRecordMapper;
import com.soft863.wx.service.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * 微信小程序_服务人员信息Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "wx_小程序端（服务人员）")
@RequestMapping("/wx/service")
public class WxServiceController extends BaseController
{
    @Autowired
    private IWxClientService wxClientService;
    @Autowired
    private IBizProjectInfoService bizProjectInfoService;
    @Autowired
    private IBizProjectScheduleService bizProjectScheduleService;
    @Autowired
    private IBizBuildRecordService bizBuildRecordService;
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
    private IBizBuildCheckFileService checkFileService;
    @Autowired
    private IBizBuildCheckRecordDetailService bizBuildCheckRecordDetailService;
    @Autowired
    private IBizBuildEffectRecordService bizBuildEffectRecordService;
    @Autowired
    private IBizProjectInfoService projectInfoService;
    @Autowired
    private IWxBuildClockInService clockInService;
    @Autowired
    private IBizProjectBuildHandbookService bizProjectBuildHandbookService;
    @Autowired
    private IWxMaterialAlterApplyService alterApplyService;
    @Autowired
    private IWxMaterialAlterRecordService alterRecordService;
    @Autowired
    private IWxMaterialAlterAuditService alterAuditService;
    @Autowired
    private IWxMaterialEntranceWarnService entranceWarnService;
    @Autowired
    private IBizWarrantyInfoService bizWarrantyInfoService;
    @Autowired
    private IBizBuildEffectDetailRecordService bizBuildEffectDetailRecordService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IBizProjectOfferDetailService projectOfferDetailService;
    @Autowired
    private BizBuildCheckFileMapper bizBuildCheckFileMapper;
    @Autowired
    private WxMaterialAlterRecordMapper alterRecordMapper;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private ISysDictDataService dictDataService;
    @Autowired
    private IPush push;

    @ApiOperation(value = "管家_项目列表")
    @GetMapping("/getProjectList")
    public AjaxResult getMajordomoList(BizProjectInfo projectInfo)
    {
        return AjaxResult.success(bizProjectInfoService.getMajordomoProjectInfoList(projectInfo));
    }

    @ApiOperation(value = "装修团队_项目列表")
    @GetMapping("/getFitmentProjectList")
    public AjaxResult getFitmentProjectList(BizProjectInfo projectInfo)
    {
        return AjaxResult.success(projectInfoService.getFitmentProjectInfoList(projectInfo));
    }

    @ApiOperation("打卡")
    @PostMapping("addClockIn")
    public AjaxResult AddClockIn(@RequestBody WxBuildClockIn clockIn){
        return toAjax(clockInService.insertWxBuildClockIn(clockIn));
    }

    @ApiOperation("打卡记录")
    @GetMapping("getClockInList")
    public TableDataInfo getClockInList(WxBuildClockIn clockIn){
        startPage();
        return getDataTable(clockInService.selectWxBuildClockInList(clockIn));
    }

    @ApiOperation(value = "我的")
    @GetMapping("/getClientFitment")
    public AjaxResult getClientFitment(@RequestParam("openId") String openId)
    {
        WxServiceMineVO serviceMineVO = wxClientService.getServiceMineInfo(openId);
        return AjaxResult.success(serviceMineVO);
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

    @ApiOperation(value = "新增_施工成果")
    @PostMapping("/addAchievement")
    public AjaxResult addAchievement(@RequestBody BizBuildEffectRecord effectRecord)
    {
        return toAjax(bizBuildEffectRecordService.insertBizBuildEffectRecord(effectRecord));
    }

    @ApiOperation(value = "编辑_施工成果")
    @PostMapping("/editAchievement")
    public AjaxResult editAchievement(@RequestBody BizBuildEffectRecord effectRecord)
    {
        return toAjax(bizBuildEffectRecordService.updateBizBuildEffectRecord(effectRecord));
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
     * 施工手册
     */
    @ApiOperation(value = "施工手册")
    @GetMapping("/getHandbookList/{projectCode}")
    public AjaxResult getHandbookList(@PathVariable("projectCode") String projectCode)
    {
        BizProjectBuildHandbook handbook = new BizProjectBuildHandbook();
        handbook.setProjectCode(projectCode);
        List<BizProjectBuildHandbook> handbookList = bizProjectBuildHandbookService.selectBizProjectBuildHandbookList(handbook);
        return AjaxResult.success(handbookList);
    }

    /**
     * 施工种类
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

    @ApiOperation(value = "施工记录_管家打卡记录")
    @GetMapping("/buildList")
    public TableDataInfo buildList(WxBuildClockIn wxBuildClockIn)
    {
        startPage();
        wxBuildClockIn.setRoleKey("majordomo");
        List<WxBuildClockIn> list = clockInService.selectWxBuildClockInList(wxBuildClockIn);
        return getDataTable(list);
    }

    @ApiOperation(value = "工人_查看施工记录")
    @GetMapping("/getWorkBuildListByWork")
    public TableDataInfo getWorkBuildListByWork(@RequestParam("userId") Long userId,
                                             @RequestParam("projectId") Long projectId)
    {
        startPage();
        WxBuildClockIn buildClockIn = new WxBuildClockIn();
        buildClockIn.setUserId(userId);
        buildClockIn.setProjectId(projectId);
        return getDataTable(clockInService.selectWxBuildClockInList(buildClockIn));
    }

    @ApiOperation(value = "获取当前阶段的材料")
    @GetMapping("/getItemMaterialsList")
    public TableDataInfo getItemMaterialsList(@RequestParam("projectCode") String projectCode,
                                              @RequestParam(value = "item",required = false) String item,
                                              @RequestParam(value = "maFlag",required = false) String maFlag)
    {
        startPage();
        BizProjectOfferDetail offerDetail = new BizProjectOfferDetail();
        offerDetail.setProjectCode(projectCode);
        offerDetail.setItem(item);
        offerDetail.setIsMain("4");
        offerDetail.setMaFlag(maFlag);
        return getDataTable(projectOfferDetailService.selectBizProjectOfferDetailList(offerDetail));
    }

    @ApiOperation(value = "材料申报")
    @PostMapping("/addMaterialsApply")
    public AjaxResult addMaterialsApply(@RequestBody WxMaterialAlterApply alterApply)
    {
        return toAjax(alterApplyService.insertWxMaterialAlterApply(alterApply));
    }

    @ApiOperation(value = "增材列表")
    @GetMapping("/getMaterialsList")
    public TableDataInfo getMaterialsList(@RequestParam("projectCode") String projectCode,
                                          @RequestParam(value = "item",required = false) String item)
    {
        startPage();
        WxMaterialAlterApply alterApply = new WxMaterialAlterApply();
        alterApply.setProjectCode(projectCode);
        alterApply.setItem(item);
        alterApply.setType("1");
        return getDataTable(alterApplyService.selectWxMaterialAlterApplyList(alterApply));
    }

    @ApiOperation(value = "材料审批详情")
    @GetMapping("/getMaterialsAuditList")
    public AjaxResult getMaterialsAuditList(@RequestParam("applyId") Long applyId)
    {
        return AjaxResult.success(alterAuditService.getAlterDetail(applyId));
    }

    @ApiOperation(value = "管家材料审批")
    @PostMapping("/addMaterialsAudit")
    public AjaxResult addMaterialsAudit(@RequestBody WxMaterialAlterAudit alterAudit)
    {
        alterAudit.setType("1");
        return toAjax(alterAuditService.insertWxMaterialAlterAudit(alterAudit));
    }

    @ApiOperation(value = "管家_新增问题反馈")
    @PostMapping("/addProblem")
    public AjaxResult addProblem(@RequestBody BizBuildProblemFeedback bizBuildProblemFeedback)
    {
        /**管家提出问题无需确认。直接到工头问题回复**/
        bizBuildProblemFeedback.setStatus("1");
        return toAjax(bizBuildProblemFeedbackService.insertBizBuildProblemFeedback(bizBuildProblemFeedback));
    }

    @ApiOperation(value = "管家_问题确认")
    @PostMapping("/editProblem")
    public AjaxResult editProblem(@RequestBody BizBuildProblemFeedbackAudit feedbackAudit)
    {
        if(feedbackAudit.getAuditStatus().equals("1")){
            feedbackAudit.setStatus("1");
        }else {
            feedbackAudit.setStatus("2");
        }
        return toAjax(bizBuildProblemFeedbackAuditService.insertBizBuildProblemFeedbackAudit(feedbackAudit));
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
    @ApiOperation(value = "管家_问题审核")
    @PostMapping("/addAudit")
    public AjaxResult addAudit(@RequestBody BizBuildProblemFeedbackAudit feedbackAudit)
    {
        if(feedbackAudit.getAuditStatus().equals("1")){
            feedbackAudit.setStatus("4");
        }else {
            feedbackAudit.setStatus("5");
        }
        return toAjax(bizBuildProblemFeedbackAuditService.insertBizBuildProblemFeedbackAudit(feedbackAudit));
    }

    /**
     * 问题回复
     */
    @ApiOperation(value = "问题回复")
    @PostMapping("/addRecover")
    public AjaxResult addRecover(@RequestBody BizBuildProblemFeedbackAudit feedbackAudit)
    {
        if(feedbackAudit.getAuditStatus().equals("1")){
            feedbackAudit.setStatus("3");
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
     * 延期申请
     */
    @ApiOperation(value = "延期申请")
    @PostMapping("/addPostpone")
    public AjaxResult addPostpone(@RequestBody BizBuildPostponeRecord bizBuildPostponeRecord)
    {
        int res = bizBuildPostponeRecordService.insertBizBuildPostponeRecord(bizBuildPostponeRecord);
        if(res == -1){
            return AjaxResult.error("尚有申请未审批，请完成后再申请！");
        }
        return toAjax(res);
    }

    @ApiOperation(value = "获取延期内容")
    @GetMapping("/getPostponeInfo")
    public AjaxResult getPostponeInfo(@RequestParam("projectId") Long projectId)
    {
        return AjaxResult.success(bizProjectScheduleService.getScheduleContentList(projectId));
    }

    @ApiOperation(value = "管家_延期审批")
    @PostMapping("/addPostAudit")
    public AjaxResult addPostAudit(@RequestBody BizBuildPostponeRecord bizBuildPostponeRecord)
    {
        return toAjax(bizBuildPostponeRecordService.updateBizBuildPostponeRecord(bizBuildPostponeRecord));
    }

    /**
     * 延期申请
     */
    @ApiOperation(value = "延期申请列表")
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
    @ApiOperation(value = "新增_验收申请")
    @PostMapping("/addCheckApply")
    public AjaxResult addCheckApply(@RequestBody BizBuildCheckRecord bizBuildCheckRecord)
    {
        int res = bizBuildCheckRecordService.insertBizBuildCheckRecord(bizBuildCheckRecord);
        if(res > 0){
            /**添加附件**/
            if(StringUtils.isNotNull(bizBuildCheckRecord.getFileList())){
                bizBuildCheckRecord.getFileList().stream().forEach(d ->{
                    d.setCheckId(bizBuildCheckRecord.getId());
                    EntityUtils.setCreate(d);
                    checkFileService.insertBizBuildCheckFile(d);
                });
            }
            /**添加减材数据**/
            if(StringUtils.isNotNull(bizBuildCheckRecord.getMaterialList())){
                bizBuildCheckRecord.getMaterialList().stream().forEach(d ->{
                    d.setAlterId(bizBuildCheckRecord.getId());
                    d.setType("2");
                    EntityUtils.setCreate(d);
                    alterRecordService.insertWxMaterialAlterRecord(d);
                });
            }
            /**通知管家审批**/
            BizProjectInfo projectInfo = projectInfoService.selectBizProjectInfoById(bizBuildCheckRecord.getProjectId());
            if(projectInfo != null){
                if(StringUtils.isNotNull(projectInfo.getUserId())){
                    String stage = dictDataService.selectDictLabel("schedule_type",bizBuildCheckRecord.getType());
                    if(stage != null){
                        SysMessage message = new SysMessage();
                        message.setSender(0L);
                        message.setTitle("项目验收申请");
                        message.setContent("您的项目"+stage+"阶段已结束并已提出验收申请，请及时确认！项目名称："+projectInfo.getProjectName());
                        message.setType("1");
                        message.setProjectCode(projectInfo.getProjectCode());
                        message.setReceiverId(projectInfo.getUserId());
                        messageService.insertSysMessage(message);
                        /**微信小程序通知**/
                        push.push(getPushVo(projectInfo));
                    }
                }
            }
        }
        return toAjax(res);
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
            /**附件集合**/
            checkRecord.setFileList(bizBuildCheckFileMapper.getCheckFileList(checkId));
            return AjaxResult.success(checkRecord);
        }
        return AjaxResult.error();
    }

    @ApiOperation(value = "管家_验收审批")
    @PostMapping("/addCheckAudit")
    public AjaxResult addCheckAudit(@RequestBody BizBuildCheckRecordDetail checkRecordDetail)
    {
        checkRecordDetail.setType("1");
        return toAjax(bizBuildCheckRecordDetailService.insertBizBuildCheckRecordDetail(checkRecordDetail));
    }

    @ApiOperation(value = "材料设置进场提醒")
    @PostMapping("/addEntranceWarn")
    public AjaxResult addEntranceWarn(@RequestBody WxMaterialEntranceWarn entranceWarn)
    {
        return toAjax(entranceWarnService.insertWxMaterialEntranceWarn(entranceWarn));
    }

    @ApiOperation(value = "编辑_材料设置进场提醒")
    @PostMapping("/editEntranceWarn")
    public AjaxResult editEntranceWarn(@RequestBody WxMaterialEntranceWarn entranceWarn)
    {
        return toAjax(entranceWarnService.updateWxMaterialEntranceWarn(entranceWarn));
    }

    @ApiOperation(value = "管家_材料设置进场提醒详情")
    @GetMapping("/getEntranceWarnList")
    public AjaxResult getEntranceWarnList(@RequestParam("projectCode") String projectCode,
                                          @RequestParam(value = "item",required = false) String item)
    {
        return AjaxResult.success(entranceWarnService.getEntranceWarn(projectCode,item));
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

    @ApiOperation(value = "质保清单详情")
    @GetMapping("/getGuaranteeInfo")
    public AjaxResult getGuaranteeInfo(@RequestParam("id") Long id)
    {
        return AjaxResult.success(bizWarrantyInfoService.selectBizWarrantyInfoById(id));
    }

    @ApiOperation(value = "管家_新增质保清单")
    @PostMapping("/addGuarantee")
    public AjaxResult addGuarantee(@RequestBody List<BizWarrantyInfo> infoList)
    {
        if(infoList.size() > 0){
            infoList.stream().forEach(w ->{
                bizWarrantyInfoService.insertBizWarrantyInfo(w);
            });
        }
        return AjaxResult.success();
    }

    @ApiOperation(value = "管家_编辑质保清单")
    @PostMapping("/editGuarantee")
    public AjaxResult editGuarantee(@RequestBody List<BizWarrantyInfo> infoList)
    {
        if(infoList.size() > 0){
            /**删除质保清单**/
            bizWarrantyInfoService.deleteWarrantyByProjectId(infoList.get(0).getProjectId());
            infoList.stream().forEach(w ->{
                bizWarrantyInfoService.insertBizWarrantyInfo(w);
            });
        }
        return AjaxResult.success();
    }

    @ApiOperation(value = "编辑_个人信息")
    @PostMapping("/editUserInfo")
    public AjaxResult editUserInfo(@RequestBody SysUser user)
    {
        return AjaxResult.success(userService.updateUserProfile(user));
    }

    @ApiOperation(value = "获取系统当前时间")
    @GetMapping("/getDateInfo")
    public AjaxResult getDateInfo()
    {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return AjaxResult.success(sdf.format(new Date()));
    }

    /**
     * 消息_项目验收申请（通知管家审批）
     * @param projectInfo
     * @return
     */
    private PushVo getPushVo(BizProjectInfo projectInfo) {
        SysUser user = userService.selectUserById(projectInfo.getUserId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_TO_AUDIT_Service).senderId(user.getUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing10", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("phrase4", "验收申请")
                , new WxMaSubscribeMessage.MsgData("thing3", "团队负责人申请项目验收，待管家审批")
                , new WxMaSubscribeMessage.MsgData("thing8", SecurityUtils.getNickName())
                , new WxMaSubscribeMessage.MsgData("time9", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.MAJORDOMO, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }
}
