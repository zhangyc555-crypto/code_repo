package com.soft863.biz.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.biz.domain.project.BizBuildProblemFeedback;
import com.soft863.biz.domain.project.BizBuildProblemFile;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.mapper.BizBuildProblemFeedbackMapper;
import com.soft863.biz.mapper.BizBuildProblemFileMapper;
import com.soft863.biz.mapper.BizProjectInfoMapper;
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
import com.soft863.system.service.IPush;
import com.soft863.system.service.ISysMessageService;
import com.soft863.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft863.biz.mapper.BizBuildProblemFeedbackAuditMapper;
import com.soft863.biz.domain.project.BizBuildProblemFeedbackAudit;
import com.soft863.biz.service.IBizBuildProblemFeedbackAuditService;

/**
 * 平台项目关联_问题反馈审核Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildProblemFeedbackAuditServiceImpl implements IBizBuildProblemFeedbackAuditService
{
    @Autowired
    private BizBuildProblemFeedbackAuditMapper bizBuildProblemFeedbackAuditMapper;
    @Autowired
    private BizBuildProblemFileMapper bizBuildProblemFileMapper;
    @Autowired
    private BizBuildProblemFeedbackMapper bizBuildProblemFeedbackMapper;
    @Autowired
    private BizProjectInfoMapper projectInfoMapper;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IPush push;

    /**
     * 查询平台项目关联_问题反馈审核
     *
     * @param id 平台项目关联_问题反馈审核主键
     * @return 平台项目关联_问题反馈审核
     */
    @Override
    public BizBuildProblemFeedbackAudit selectBizBuildProblemFeedbackAuditById(Long id)
    {
        return bizBuildProblemFeedbackAuditMapper.selectBizBuildProblemFeedbackAuditById(id);
    }

    /**
     * 查询平台项目关联_问题反馈审核列表
     *
     * @param bizBuildProblemFeedbackAudit 平台项目关联_问题反馈审核
     * @return 平台项目关联_问题反馈审核
     */
    @Override
    public List<BizBuildProblemFeedbackAudit> selectBizBuildProblemFeedbackAuditList(BizBuildProblemFeedbackAudit bizBuildProblemFeedbackAudit)
    {
        List<BizBuildProblemFeedbackAudit> auditList = bizBuildProblemFeedbackAuditMapper.selectBizBuildProblemFeedbackAuditList(bizBuildProblemFeedbackAudit);
        if(auditList.size() > 0){
            auditList.stream().forEach(a ->{
                BizBuildProblemFile file = new BizBuildProblemFile();
                file.setAuditId(a.getId());
                a.setFileList(bizBuildProblemFileMapper.selectBizBuildProblemFileList(file));
            });
        }
        return auditList;
    }

    /**
     * 新增平台项目关联_问题反馈审核
     *
     * @param bizBuildProblemFeedbackAudit 平台项目关联_问题反馈审核
     * @return 结果
     */
    @Override
    public int insertBizBuildProblemFeedbackAudit(BizBuildProblemFeedbackAudit bizBuildProblemFeedbackAudit)
    {
        EntityUtils.setCreate(bizBuildProblemFeedbackAudit);
        int res = bizBuildProblemFeedbackAuditMapper.insertBizBuildProblemFeedbackAudit(bizBuildProblemFeedbackAudit);
        if(res > 0){
            /**文件上传**/
            if(StringUtils.isNotNull(bizBuildProblemFeedbackAudit.getFileList())){
                bizBuildProblemFeedbackAudit.getFileList().stream().forEach(a ->{
                    EntityUtils.setCreate(a);
                    a.setAuditId(bizBuildProblemFeedbackAudit.getId());
                    a.setType("1");
                    bizBuildProblemFileMapper.insertBizBuildProblemFile(a);
                });
            }
            /**修改问题状态**/
            BizBuildProblemFeedback feedback = new BizBuildProblemFeedback();
            feedback.setId(bizBuildProblemFeedbackAudit.getQuestionId());
            feedback.setStatus(bizBuildProblemFeedbackAudit.getStatus());
            bizBuildProblemFeedbackMapper.updateBizBuildProblemFeedback(feedback);
            /**站内信**/
            BizBuildProblemFeedback problemFeedback = bizBuildProblemFeedbackMapper.selectBizBuildProblemFeedbackById(bizBuildProblemFeedbackAudit.getQuestionId());
            if(problemFeedback != null){
                if(bizBuildProblemFeedbackAudit.getStatus().equals("1")){
                    /**管家确认问题，通知团队负责人整改**/
                    sendLeader(problemFeedback,"1");
                }if(bizBuildProblemFeedbackAudit.getStatus().equals("2")){
                    /**管家未确认问题，通知客户问题不存在**/
                    sendClient(problemFeedback,"0");
                }if(bizBuildProblemFeedbackAudit.getStatus().equals("3")){
                    /**团队整改完成，通知管家审核**/
                    sendMajor(problemFeedback,"0");
                }if(bizBuildProblemFeedbackAudit.getStatus().equals("4")){
                    /**管家审核通过，通知客户审核**/
                    sendClient(problemFeedback,"1");
                }if(bizBuildProblemFeedbackAudit.getStatus().equals("5")){
                    /**管家审核不通过，通知团队负责人继续整改**/
                    sendLeader(problemFeedback,"0");
                }if(bizBuildProblemFeedbackAudit.getStatus().equals("6")){
                    /**业主审核通过，通知管家和团队负责人**/
                    sendMajor(problemFeedback,"1");
                    sendLeader(problemFeedback,"3");
                }if(bizBuildProblemFeedbackAudit.getStatus().equals("7")){
                    /**业主审核不通过，通知管家和团队负责人**/
                    sendMajor(problemFeedback,"2");
                    sendLeader(problemFeedback,"2");
                }
            }
        }
        return res;
    }

    /**
     * 修改平台项目关联_问题反馈审核
     *
     * @param bizBuildProblemFeedbackAudit 平台项目关联_问题反馈审核
     * @return 结果
     */
    @Override
    public int updateBizBuildProblemFeedbackAudit(BizBuildProblemFeedbackAudit bizBuildProblemFeedbackAudit)
    {
        EntityUtils.setUpdate(bizBuildProblemFeedbackAudit);
        return bizBuildProblemFeedbackAuditMapper.updateBizBuildProblemFeedbackAudit(bizBuildProblemFeedbackAudit);
    }

    /**
     * 批量删除平台项目关联_问题反馈审核
     *
     * @param ids 需要删除的平台项目关联_问题反馈审核主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildProblemFeedbackAuditByIds(Long[] ids)
    {
        return bizBuildProblemFeedbackAuditMapper.deleteBizBuildProblemFeedbackAuditByIds(ids);
    }

    /**
     * 删除平台项目关联_问题反馈审核信息
     *
     * @param id 平台项目关联_问题反馈审核主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildProblemFeedbackAuditById(Long id)
    {
        return bizBuildProblemFeedbackAuditMapper.deleteBizBuildProblemFeedbackAuditById(id);
    }

    /***
     * 通知客户
     * @param bizBuildProblemFeedback
     * @param type
     */
    private void sendClient(BizBuildProblemFeedback bizBuildProblemFeedback,String type){
        BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(bizBuildProblemFeedback.getProjectId());
        /**通知客户**/
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getClientId())){
            SysMessage message = new SysMessage();
            message.setSender(0L);
            message.setTitle("问题反馈受理通知");
            if(type.equals("0")){
                message.setContent("您提出的问题，管家验证未通过，请联系管家确认！项目名称："+projectInfo.getProjectName());
            }else {
                message.setContent("您提出的问题，已整改，请及时确认！项目名称："+projectInfo.getProjectName());
            }
            message.setType("0");
            message.setProjectCode(projectInfo.getProjectCode());
            message.setReceiverId(projectInfo.getClientId());
            messageService.insertSysMessage(message);
            /**微信小程序通知**/
            push.push(getPushVo(projectInfo,type));
        }
    }

    /***
     * 通知团队负责人
     * @param bizBuildProblemFeedback
     * @param type
     */
    private void sendLeader(BizBuildProblemFeedback bizBuildProblemFeedback,String type){
        BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(bizBuildProblemFeedback.getId());
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getLeaderId())){
            SysMessage message = new SysMessage();
            message.setSender(0L);
            message.setTitle("问题反馈");
            if(type.equals("0")){
                message.setContent("您的项目问题整改，管家审批未通过！项目名称："+projectInfo.getProjectName());
            }if(type.equals("1")) {
                message.setContent("您的项目有施工问题提出，请及时回复！项目名称："+projectInfo.getProjectName());
            }if(type.equals("2")) {
                message.setContent("您的项目问题整改，客户审批未通过！项目名称："+projectInfo.getProjectName());
            }else {
                message.setContent("您的项目问题整改，审批通过！项目名称："+projectInfo.getProjectName());
            }
            message.setType("2");
            message.setProjectCode(projectInfo.getProjectCode());
            message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
            messageService.insertSysMessage(message);
            /**微信小程序通知**/
            push.push(getPushTeamResult(projectInfo,type));
        }
    }

    /***
     * 通知管家
     * @param bizBuildProblemFeedback
     * @param type
     */
    private void sendMajor(BizBuildProblemFeedback bizBuildProblemFeedback,String type){
        BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(bizBuildProblemFeedback.getId());
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getUserId())){
            SysMessage message = new SysMessage();
            message.setSender(0L);
            message.setTitle("问题整改审核");
            if(type.equals("0")){
                message.setContent("您的项目问题已整改，请及时确认！项目名称："+projectInfo.getProjectName());
            }if(type.equals("1")) {
                message.setContent("您的项目问题，审批通过！项目名称："+projectInfo.getProjectName());
            }else {
                message.setContent("您的项目问题，客户审批未通过！项目名称："+projectInfo.getProjectName());
            }
            message.setType("2");
            message.setProjectCode(projectInfo.getProjectCode());
            message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
            messageService.insertSysMessage(message);
            /**微信小程序通知**/
            push.push(getPushMajorResult(projectInfo,type));
        }
    }

    /**
     * 消息_问题反馈受理通知
     * @param projectInfo
     * @return
     */
    private PushVo getPushTeamResult(BizProjectInfo projectInfo, String type) {
        SysUser user = null;
        if(StringUtils.isNotNull(projectInfo.getLeaderId())){
            user = userService.selectUserById(Long.parseLong(projectInfo.getLeaderId()));
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.FEEDBACK_DISPOSE_Service).senderId(user.getUserId())
                .build();
        String phrase6;
        String nickName = SecurityUtils.getNickName();
        String userName = SecurityUtils.getUsername();
        if(type.equals("0")){
            phrase6 = "管家未通过";
        }if(type.equals("1")){
            phrase6 = "待整改";
        }if(type.equals("2")){
            phrase6 = "客户未通过";
            nickName = userName;
        }else {
            phrase6 = "审批通过";
            nickName = userName;
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing4", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing5", "问题反馈")
                , new WxMaSubscribeMessage.MsgData("phrase6", phrase6)
                , new WxMaSubscribeMessage.MsgData("thing7", nickName)
                , new WxMaSubscribeMessage.MsgData("time8", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.FOREMAN, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }
    /**
     * 消息_问题反馈受理通知（客户）
     * @param projectInfo
     * @return
     */
    private PushVo getPushVo(BizProjectInfo projectInfo, String type) {
        SysUser user = userService.getClientInfo(projectInfo.getClientId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.FEEDBACK_DISPOSE).senderId(user.getUserId())
                .build();
        String phrase6;
        if(type.equals("0")){
            phrase6 = "管家未通过";
        }else {
            phrase6 = "问题已整改";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing4", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing5", "问题反馈受理通知")
                , new WxMaSubscribeMessage.MsgData("phrase6", phrase6)
                , new WxMaSubscribeMessage.MsgData("thing7", SecurityUtils.getNickName())
                , new WxMaSubscribeMessage.MsgData("time8", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 消息_问题反馈受理通知（管家）
     * @param projectInfo
     * @return
     */
    private PushVo getPushMajorResult(BizProjectInfo projectInfo, String type) {
        SysUser user = userService.selectUserById(projectInfo.getUserId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.FEEDBACK_DISPOSE_Service).senderId(user.getUserId())
                .build();
        String phrase6;
        String nickName = user.getNickName();
        if(type.equals("0")){
            phrase6 = "问题已整改";
        }if(type.equals("1")){
            SysUser client = userService.getClientInfo(user.getClientId());
            if(client != null){
                nickName = client.getUserName();
            }
            phrase6 = "审批已通过";
        }else {
            SysUser client = userService.getClientInfo(user.getClientId());
            if(client != null){
                nickName = client.getUserName();
            }
            phrase6 = "客户未通过";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing4", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing5", "问题整改审核")
                , new WxMaSubscribeMessage.MsgData("phrase6", phrase6)
                , new WxMaSubscribeMessage.MsgData("thing7", nickName)
                , new WxMaSubscribeMessage.MsgData("time8", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.MAJORDOMO, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

}
