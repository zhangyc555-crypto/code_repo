package com.soft863.web.controller.biz;

import com.soft863.biz.domain.project.*;
import com.soft863.biz.domain.vo.BizBuildCheckVO;
import com.soft863.biz.mapper.BizBuildCheckFileMapper;
import com.soft863.biz.service.*;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.wx.domain.WxBuildClockIn;
import com.soft863.wx.domain.WxMaterialAlterApply;
import com.soft863.wx.domain.vo.WxClockRecordVO;
import com.soft863.wx.mapper.WxMaterialAlterRecordMapper;
import com.soft863.wx.service.IWxBuildClockInService;
import com.soft863.wx.service.IWxMaterialAlterApplyService;
import com.soft863.wx.service.IWxMaterialAlterAuditService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目管理Controller
 *
 * @author soft863
 * @date 2025-03-28
 */
@RestController
@Api(tags = "PC端_项目施工信息")
@RequestMapping("/biz/buildProcess")
public class BizProjectBuildProcessController extends BaseController
{
    /**项目信息**/
    @Autowired
    private IBizProjectInfoService projectInfoService;
    /**施工记录**/
    @Autowired
    private IBizBuildRecordService bizBuildRecordService;
    /**施工排期**/
    @Autowired
    private IBizProjectScheduleService bizProjectScheduleService;
    @Autowired
    private IWxBuildClockInService clockInService;
    /**施工成果**/
    @Autowired
    private IBizBuildEffectRecordService bizBuildEffectRecordService;
    /**施工成果详情**/
    @Autowired
    private IBizBuildEffectDetailRecordService bizBuildEffectDetailRecordService;
    /**材料申请**/
    @Autowired
    private IWxMaterialAlterApplyService alterApplyService;
    /**材料申请审批**/
    @Autowired
    private IWxMaterialAlterAuditService alterAuditService;
    /**问题反馈**/
    @Autowired
    private IBizBuildProblemFeedbackService bizBuildProblemFeedbackService;
    /**问题反馈详情**/
    @Autowired
    private IBizBuildProblemFeedbackAuditService bizBuildProblemFeedbackAuditService;
    /**施工评价**/
    @Autowired
    private IBizBuildEvaluateRecordService bizBuildEvaluateRecordService;
    /**施工评价详情**/
    @Autowired
    private IBizBuildEvaluateFileService bizBuildEvaluateFileService;
    /**项目延期记录**/
    @Autowired
    private IBizBuildPostponeRecordService bizBuildPostponeRecordService;
    /**验收申请**/
    @Autowired
    private IBizBuildCheckRecordService bizBuildCheckRecordService;
    /**施工团队**/
    @Autowired
    private IBizFitmentTeamService teamService;
    /**施工手册**/
    @Autowired
    private IBizProjectBuildHandbookService bizProjectBuildHandbookService;
    /**质保清单**/
    @Autowired
    private IBizWarrantyInfoService bizWarrantyInfoService;
    @Autowired
    private BizBuildCheckFileMapper bizBuildCheckFileMapper;
    @Autowired
    private WxMaterialAlterRecordMapper alterRecordMapper;
    @Autowired
    private IBizBuildCheckRecordDetailService bizBuildCheckRecordDetailService;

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

    /**
     * 施工种类
     */
    @ApiOperation(value = "施工记录_施工种类")
    @GetMapping("/buildTypeList")
    public AjaxResult buildTypeList(@RequestParam("projectCode") String projectCode)
    {
        List<String> list = bizProjectScheduleService.getBuildItem(projectCode);
        return AjaxResult.success(list);
    }

    /**
     * 施工记录
     */
    @ApiOperation(value = "施工记录_工人施工")
    @GetMapping("/workBuildList")
    public AjaxResult workBuildList(@RequestParam(value = "item",required = false) String item,
                                    @RequestParam("projectId") Long projectId)
    {
        WxClockRecordVO recordVO = clockInService.getClockInfo(item,projectId);
        return AjaxResult.success(recordVO);
    }

    /**
     * 施工成果
     */
    @ApiOperation(value = "施工成果")
    @GetMapping("/achievementList")
    public AjaxResult achievementList(BizBuildEffectRecord bizBuildEffectRecord)
    {
        List<BizBuildEffectRecord> list = bizBuildEffectRecordService.selectBizBuildEffectRecordList(bizBuildEffectRecord);
        return AjaxResult.success(list);
    }


    /**
     * 施工成果详情
     */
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
     * 材料申请
     */
    @ApiOperation(value = "材料申请")
    @GetMapping("/getMaterialsList")
    public AjaxResult getMaterialsList(@RequestParam("projectCode") String projectCode,
                                       @RequestParam(value = "item",required = false) String item)
    {
        WxMaterialAlterApply alterApply = new WxMaterialAlterApply();
        alterApply.setProjectCode(projectCode);
        alterApply.setItem(item);
        return AjaxResult.success(alterApplyService.selectWxMaterialAlterApplyList(alterApply));
    }

    @ApiOperation(value = "材料审批详情")
    @GetMapping("/getMaterialsAuditList")
    public AjaxResult getMaterialsAuditList(@RequestParam("applyId") Long applyId)
    {
        return AjaxResult.success(alterAuditService.getAlterDetail(applyId));
    }

    /**
     * 问题反馈
     */
    @ApiOperation(value = "问题反馈")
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
     * 施工评价
     */
    @ApiOperation(value = "施工评价")
    @GetMapping("/getEvaluateList")
    public TableDataInfo getProblemList(BizBuildEvaluateRecord bizBuildEvaluateRecord)
    {
        startPage();
        List<BizBuildEvaluateRecord> evaluateRecordList = bizBuildEvaluateRecordService.selectBizBuildEvaluateRecordList(bizBuildEvaluateRecord);
        return getDataTable(evaluateRecordList);
    }

    /**
     * 施工评价详情
     */
    @ApiOperation(value = "施工评价详情")
    @GetMapping("/getEvaluateDetailList/{evaluateId}")
    public TableDataInfo getEvaluateDetailList(@PathVariable("evaluateId") Long evaluateId)
    {
        startPage();
        BizBuildEvaluateFile evaluateFile = new BizBuildEvaluateFile();
        evaluateFile.setEvaluateId(evaluateId);
        List<BizBuildEvaluateFile> evaluateFileList = bizBuildEvaluateFileService.selectBizBuildEvaluateFileList(evaluateFile);
        return getDataTable(evaluateFileList);
    }

    /**
     * 延期申请
     */
    @ApiOperation(value = "延期申请")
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

    /**
     * 施工团队
     */
    @ApiOperation(value = "施工团队")
    @GetMapping("/getTeamList/{projectId}")
    public AjaxResult getTeamList(@PathVariable("projectId") Long projectId)
    {
        BizProjectInfo projectInfo = projectInfoService.getProjectInfoById(projectId);
        if(projectInfo != null){
            if(projectInfo.getTeamId()!=null){
                return AjaxResult.success(teamService.selectBizFitmentTeamVOById(projectInfo.getTeamId()));
            }else {
                return AjaxResult.error("暂未绑定施工团队！！！");
            }
        }
        return AjaxResult.error("暂未绑定施工团队！！！");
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
     * 质保清单
     */
    @ApiOperation(value = "质保清单")
    @GetMapping("/getGuaranteeList")
    public AjaxResult getGuaranteeList(@RequestParam("projectId") Long projectId)
    {
        return AjaxResult.success(bizWarrantyInfoService.getWarrantyInfo(projectId));
    }
}
