package com.soft863.biz.service.impl;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.biz.domain.project.*;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.IBizBuildCheckRecordDetailService;
import com.soft863.biz.service.IBizMajordomoCaseService;
import com.soft863.biz.service.IBizTeamCaseService;
import com.soft863.common.core.domain.entity.SysUser;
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
import com.soft863.system.mapper.SysUserMapper;
import com.soft863.system.service.IPush;
import com.soft863.system.service.ISysDictDataService;
import com.soft863.system.service.ISysMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 项目管理_验收记录详情Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildCheckRecordDetailServiceImpl implements IBizBuildCheckRecordDetailService
{
    @Autowired
    private BizBuildCheckRecordDetailMapper bizBuildCheckRecordDetailMapper;
    @Autowired
    private BizBuildCheckFileMapper bizBuildCheckFileMapper;
    @Autowired
    private BizBuildCheckRecordMapper bizBuildCheckRecordMapper;
    @Autowired
    private BizProjectScheduleMapper bizProjectScheduleMapper;
    @Autowired
    private BizProjectInfoMapper projectInfoMapper;
    @Autowired
    private IBizMajordomoCaseService bizMajordomoCaseService;
    @Autowired
    private IBizTeamCaseService bizTeamCaseService;
    @Autowired
    private BizFitmentTeamMemberMapper bizFitmentTeamMemberMapper;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private ISysDictDataService dictDataService;
    @Autowired
    private IPush push;

    /**
     * 查询项目管理_验收记录详情
     *
     * @param id 项目管理_验收记录详情主键
     * @return 项目管理_验收记录详情
     */
    @Override
    public BizBuildCheckRecordDetail selectBizBuildCheckRecordDetailById(Long id)
    {
        return bizBuildCheckRecordDetailMapper.selectBizBuildCheckRecordDetailById(id);
    }

    /**
     * 查询项目管理_验收记录详情列表
     *
     * @param bizBuildCheckRecordDetail 项目管理_验收记录详情
     * @return 项目管理_验收记录详情
     */
    @Override
    public List<BizBuildCheckRecordDetail> selectBizBuildCheckRecordDetailList(BizBuildCheckRecordDetail bizBuildCheckRecordDetail)
    {
        return bizBuildCheckRecordDetailMapper.selectBizBuildCheckRecordDetailList(bizBuildCheckRecordDetail);
    }

    /**
     * 新增项目管理_验收记录详情
     *
     * @param bizBuildCheckRecordDetail 项目管理_验收记录详情
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizBuildCheckRecordDetail(BizBuildCheckRecordDetail bizBuildCheckRecordDetail)
    {
        EntityUtils.setCreate(bizBuildCheckRecordDetail);
        int res = bizBuildCheckRecordDetailMapper.insertBizBuildCheckRecordDetail(bizBuildCheckRecordDetail);
        if(res > 0){
            /**审批时提交的文件**/
            if(StringUtils.isNotNull(bizBuildCheckRecordDetail.getFileList())){
                bizBuildCheckRecordDetail.getFileList().stream().forEach(f ->{
                    f.setCheckId(bizBuildCheckRecordDetail.getId());
                    EntityUtils.setCreate(bizBuildCheckRecordDetail);
                    bizBuildCheckFileMapper.insertBizBuildCheckFile(f);
                });
            }
            /**获取验收申请**/
            BizBuildCheckRecord checkRecord = bizBuildCheckRecordMapper.selectBizBuildCheckRecordById(bizBuildCheckRecordDetail.getCheckId());
            if(checkRecord != null){
                EntityUtils.setUpdate(checkRecord);
                if(bizBuildCheckRecordDetail.getType().equals("1")){
                    /**管家审批**/
                    if(bizBuildCheckRecordDetail.getAuditStatus().equals("1")){
                        /**验收通过**/
                        if(checkRecord != null){
                            checkRecord.setStatus("1");
                            bizBuildCheckRecordMapper.updateBizBuildCheckRecord(checkRecord);
                            /**通知客户验收**/
                            sendClient(checkRecord,"1");
                        }
                    }else {
                        if(checkRecord != null){
                            checkRecord.setStatus("2");
                            bizBuildCheckRecordMapper.updateBizBuildCheckRecord(checkRecord);
                            /**通知团队负责人验收未通过**/
                            sendLeader(checkRecord,"0");
                        }
                    }
                }else {
                    /**客户审批**/
                    if(bizBuildCheckRecordDetail.getAuditStatus().equals("1")){
                        /**验收通过**/
                        if(checkRecord != null){
                            checkRecord.setStatus("4");
                            bizBuildCheckRecordMapper.updateBizBuildCheckRecord(checkRecord);
                            /**最终验收、变更项目状态为“已完成”，进度为100%**/
                            BizProjectSchedule projectSchedule = bizProjectScheduleMapper.getFinallySchedule(checkRecord.getProjectId());
                            if(projectSchedule != null){
                                if(projectSchedule.getItem().equals(checkRecord.getType())){
                                    BizProjectInfo projectInfo = new BizProjectInfo();
                                    projectInfo.setId(checkRecord.getProjectId());
                                    projectInfo.setScheduleValue(1D);
                                    projectInfo.setStatus("3");
                                    projectInfoMapper.updateBizProjectInfo(projectInfo);
                                    //创建管家案例,团队案例
                                    BizProjectInfo bizProjectInfo = projectInfoMapper.selectBizProjectById(checkRecord.getProjectId());
                                    createCase(bizProjectInfo);
                                    //修改团队负责人和工人的项目数量
                                    updateWorkerProjectCount(bizProjectInfo.getTeamId());
                                }
                            }
                            /**验收通过，通知管家和团队负责人**/
                            sendMajor(checkRecord,"1");
                            sendLeader(checkRecord,"1");
                        }
                    }else {
                        if(checkRecord != null){
                            checkRecord.setStatus("3");
                            bizBuildCheckRecordMapper.updateBizBuildCheckRecord(checkRecord);
                        }
                        /**验收不通过通知管家和团队负责人**/
                        sendMajor(checkRecord,"2");
                        sendLeader(checkRecord,"2");
                    }
                }
            }
        }
        return res;
    }

    /**
     * 修改团队负责人和工人的项目数量
     * @param teamId
     */
    private void updateWorkerProjectCount(Long teamId) {
        List<Long> userIdList = bizFitmentTeamMemberMapper.selectUserIdListByTeamId(teamId);
        sysUserMapper.incrementProjectCount(userIdList);
    }

    /**
     * 创建管家案例,团队案例
     * @param bizProjectInfo
     */
    private void createCase(BizProjectInfo bizProjectInfo) {
        bizTeamCaseService.createTeamCase(bizProjectInfo);
        bizMajordomoCaseService.createMajordomoCase(bizProjectInfo);
    }


    /**
     * 修改项目管理_验收记录详情
     *
     * @param bizBuildCheckRecordDetail 项目管理_验收记录详情
     * @return 结果
     */
    @Override
    public int updateBizBuildCheckRecordDetail(BizBuildCheckRecordDetail bizBuildCheckRecordDetail)
    {
        EntityUtils.setUpdate(bizBuildCheckRecordDetail);
        return bizBuildCheckRecordDetailMapper.updateBizBuildCheckRecordDetail(bizBuildCheckRecordDetail);
    }

    /**
     * 批量删除项目管理_验收记录详情
     *
     * @param ids 需要删除的项目管理_验收记录详情主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildCheckRecordDetailByIds(Long[] ids)
    {
        return bizBuildCheckRecordDetailMapper.deleteBizBuildCheckRecordDetailByIds(ids);
    }

    /**
     * 删除项目管理_验收记录详情信息
     *
     * @param id 项目管理_验收记录详情主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildCheckRecordDetailById(Long id)
    {
        return bizBuildCheckRecordDetailMapper.deleteBizBuildCheckRecordDetailById(id);
    }

    @Override
    public List<BizBuildCheckRecordDetail> getCheckRecordDetailList(Long checkId){
        List<BizBuildCheckRecordDetail> detailList = bizBuildCheckRecordDetailMapper.getCheckRecordDetailList(checkId);
        if(detailList.size() > 0){
            detailList.stream().forEach(d ->{
                d.setFileList(bizBuildCheckFileMapper.getCheckFileList(d.getId()));
            });
        }
        return detailList;
    }

    /***
     * 通知客户
     * @param checkRecord
     * @param type
     */
    private void sendClient(BizBuildCheckRecord checkRecord, String type){
        BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(checkRecord.getProjectId());
        /**通知客户**/
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getClientId())){
            if(StringUtils.isNotNull(projectInfo.getStage())){
                String stage = dictDataService.selectDictLabel("schedule_type",projectInfo.getStage());
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("验收审批通知");
                if(type.equals("1")){
                    message.setContent("您的项目"+stage+"阶段已结束并已提出验收申请，请及时确认！项目名称："+projectInfo.getProjectName());
                }
                message.setType("0");
                message.setProjectCode(projectInfo.getProjectCode());
                message.setReceiverId(projectInfo.getClientId());
                messageService.insertSysMessage(message);
                /**微信小程序通知**/
                push.push(getPushVo(projectInfo,stage));
            }
        }
    }

    /***
     * 通知团队负责人
     * @param checkRecord
     * @param type
     */
    private void sendLeader(BizBuildCheckRecord checkRecord,String type){
        BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(checkRecord.getId());
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getLeaderId())){
            if(StringUtils.isNotNull(projectInfo.getStage())) {
                String stage = dictDataService.selectDictLabel("schedule_type", projectInfo.getStage());
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("验收审批通知");
                if(type.equals("0")){
                    message.setContent("您的项目"+stage+"阶段验收申请，管家未审批通过！项目名称："+projectInfo.getProjectName());
                }if(type.equals("1")) {
                    message.setContent("您的项目"+stage+"阶段验收申请，审批通过！项目名称："+projectInfo.getProjectName());
                }if(type.equals("2")) {
                    message.setContent("您的项目"+stage+"阶段验收申请，客户审批未通过！项目名称："+projectInfo.getProjectName());
                }
                message.setType("2");
                message.setProjectCode(projectInfo.getProjectCode());
                message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
                messageService.insertSysMessage(message);
                /**微信小程序通知**/
                push.push(getPushTeamResult(projectInfo,stage,type));
            }
        }
    }

    /***
     * 通知管家
     * @param checkRecord
     * @param type
     */
    private void sendMajor(BizBuildCheckRecord checkRecord,String type){
        BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(checkRecord.getId());
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getUserId())){
            if(StringUtils.isNotNull(projectInfo.getStage())) {
                String stage = dictDataService.selectDictLabel("schedule_type", projectInfo.getStage());
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("验收审批通知");
                if(type.equals("1")) {
                    message.setContent("您的项目"+stage+"阶段验收申请，审批通过！项目名称："+projectInfo.getProjectName());
                }else {
                    message.setContent("您的项目"+stage+"阶段验收申请，客户审批未通过！项目名称："+projectInfo.getProjectName());
                }
                message.setType("2");
                message.setProjectCode(projectInfo.getProjectCode());
                message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
                messageService.insertSysMessage(message);
                /**微信小程序通知**/
                push.push(getPushMajorResult(projectInfo,stage,type));
            }
        }
    }

    /**
     * 消息_项目验收申请
     * @param projectInfo
     * @return
     */
    private PushVo getPushVo(BizProjectInfo projectInfo,String stage) {
        SysUser user = sysUserMapper.getClientInfo(projectInfo.getClientId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_TO_AUDIT).senderId(user.getUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing10", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("phrase4", "验收通知")
                , new WxMaSubscribeMessage.MsgData("thing3", "您的项目"+stage+"阶段已结束并已提出验收申请，请及时确认")
                , new WxMaSubscribeMessage.MsgData("thing8", SecurityUtils.getNickName())
                , new WxMaSubscribeMessage.MsgData("time9", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 消息_项目验收结果（通知团队负责人）
     * @param projectInfo
     * @return
     */
    private PushVo getPushTeamResult(BizProjectInfo projectInfo,String stage,String type) {
        SysUser user = null;
        if(StringUtils.isNotNull(projectInfo.getLeaderId())){
            user = sysUserMapper.selectUserById(Long.parseLong(projectInfo.getLeaderId()));
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_AUDIT_RESULT_Service).senderId(user.getUserId())
                .build();
        String thing3 = null;
        if(type.equals("0")){
            thing3 = "您的项目"+stage+"阶段验收申请，管家未审批通过！";
        }if(type.equals("1")){
            thing3 = "您的项目"+stage+"阶段验收申请，审批通过！";
        }if(type.equals("2")){
            thing3 = "您的项目"+stage+"阶段验收申请，客户审批未通过！";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing11", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing2", "验收审批结果")
                , new WxMaSubscribeMessage.MsgData("thing3", thing3)
                , new WxMaSubscribeMessage.MsgData("date5", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.FOREMAN, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 消息_项目验收结果（通知管家）
     * @param projectInfo
     * @return
     */
    private PushVo getPushMajorResult(BizProjectInfo projectInfo,String stage,String type) {
        SysUser user = sysUserMapper.selectUserById(projectInfo.getUserId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_AUDIT_RESULT_Service).senderId(user.getUserId())
                .build();
        String thing3 = null;
        if(type.equals("1")){
            thing3 = "您的项目"+stage+"阶段验收申请，审批通过！";
        }else {
            thing3 = "您的项目"+stage+"阶段验收申请，客户审批未通过！";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing11", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing2", "验收审批结果")
                , new WxMaSubscribeMessage.MsgData("thing3", thing3)
                , new WxMaSubscribeMessage.MsgData("date5", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.MAJORDOMO, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }
}
