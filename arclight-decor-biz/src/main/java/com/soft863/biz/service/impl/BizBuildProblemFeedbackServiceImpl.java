package com.soft863.biz.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.biz.domain.project.BizBuildProblemFile;
import com.soft863.biz.domain.project.BizProjectInfo;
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
import com.soft863.biz.mapper.BizBuildProblemFeedbackMapper;
import com.soft863.biz.domain.project.BizBuildProblemFeedback;
import com.soft863.biz.service.IBizBuildProblemFeedbackService;

/**
 * 平台项目关联_问题反馈Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildProblemFeedbackServiceImpl implements IBizBuildProblemFeedbackService
{
    @Autowired
    private BizBuildProblemFeedbackMapper bizBuildProblemFeedbackMapper;
    @Autowired
    private BizBuildProblemFileMapper bizBuildProblemFileMapper;
    @Autowired
    private BizProjectInfoMapper projectInfoMapper;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IPush push;

    /**
     * 查询平台项目关联_问题反馈
     *
     * @param id 平台项目关联_问题反馈主键
     * @return 平台项目关联_问题反馈
     */
    @Override
    public BizBuildProblemFeedback selectBizBuildProblemFeedbackById(Long id)
    {
        return bizBuildProblemFeedbackMapper.selectBizBuildProblemFeedbackById(id);
    }

    /**
     * 查询平台项目关联_问题反馈列表
     *
     * @param bizBuildProblemFeedback 平台项目关联_问题反馈
     * @return 平台项目关联_问题反馈
     */
    @Override
    public List<BizBuildProblemFeedback> selectBizBuildProblemFeedbackList(BizBuildProblemFeedback bizBuildProblemFeedback)
    {
        List<BizBuildProblemFeedback> feedbackList = bizBuildProblemFeedbackMapper.selectBizBuildProblemFeedbackList(bizBuildProblemFeedback);
        if(feedbackList.size() > 0){
            feedbackList.stream().forEach(f ->{
                BizBuildProblemFile file = new BizBuildProblemFile();
                file.setType("0");
                file.setProblemId(f.getId());
                file.setAuditId(f.getUserId());
                f.setFileList(bizBuildProblemFileMapper.selectBizBuildProblemFileList(file));
            });
        }
        return feedbackList;
    }

    /**
     * 新增平台项目关联_问题反馈
     *
     * @param bizBuildProblemFeedback 平台项目关联_问题反馈
     * @return 结果
     */
    @Override
    public int insertBizBuildProblemFeedback(BizBuildProblemFeedback bizBuildProblemFeedback)
    {
        EntityUtils.setCreate(bizBuildProblemFeedback);
        int res = bizBuildProblemFeedbackMapper.insertBizBuildProblemFeedback(bizBuildProblemFeedback);
        if(res > 0){
            /**文件上传**/
            if(StringUtils.isNotNull(bizBuildProblemFeedback.getFileList())){
                bizBuildProblemFeedback.getFileList().stream().forEach(f ->{
                    EntityUtils.setCreate(f);
                    f.setProblemId(bizBuildProblemFeedback.getId());
                    f.setType("0");
                    bizBuildProblemFileMapper.insertBizBuildProblemFile(f);
                });
            }
            /**管家提出问题，通知团队负责人回复**/
            if("1".equals(bizBuildProblemFeedback.getStatus())){
                sendLeader(bizBuildProblemFeedback,"1");
            }else {
                /**客户提出问题，通知管家确认**/
                sendMajor(bizBuildProblemFeedback,"1");
            }
        }
        return res;
    }

    /**
     * 修改平台项目关联_问题反馈
     *
     * @param bizBuildProblemFeedback 平台项目关联_问题反馈
     * @return 结果
     */
    @Override
    public int updateBizBuildProblemFeedback(BizBuildProblemFeedback bizBuildProblemFeedback)
    {
        EntityUtils.setUpdate(bizBuildProblemFeedback);
        return bizBuildProblemFeedbackMapper.updateBizBuildProblemFeedback(bizBuildProblemFeedback);
    }

    /**
     * 批量删除平台项目关联_问题反馈
     *
     * @param ids 需要删除的平台项目关联_问题反馈主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildProblemFeedbackByIds(Long[] ids)
    {
        return bizBuildProblemFeedbackMapper.deleteBizBuildProblemFeedbackByIds(ids);
    }

    /**
     * 删除平台项目关联_问题反馈信息
     *
     * @param id 平台项目关联_问题反馈主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildProblemFeedbackById(Long id)
    {
        return bizBuildProblemFeedbackMapper.deleteBizBuildProblemFeedbackById(id);
    }

    /***
     * 通知客户
     * @param bizBuildProblemFeedback
     * @param type
     */
    private void sendClient(BizBuildProblemFeedback bizBuildProblemFeedback,String type){
        if(type.equals("1")){
            BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(bizBuildProblemFeedback.getProjectId());
            /**通知客户**/
            if(projectInfo != null && StringUtils.isNotNull(projectInfo.getClientId())){
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("项目增材申请");
                message.setContent("您的项目有装修材料申请，请及时确认！项目名称："+projectInfo.getProjectName());
                message.setType("0");
                message.setProjectCode(projectInfo.getProjectCode());
                message.setReceiverId(projectInfo.getClientId());
                messageService.insertSysMessage(message);
                /**微信小程序通知**/
                push.push(getPushVo(projectInfo));
            }
        }
    }

    /***
     * 通知管家
     * @param bizBuildProblemFeedback
     * @param type
     */
    private void sendMajor(BizBuildProblemFeedback bizBuildProblemFeedback,String type){
        BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(bizBuildProblemFeedback.getProjectId());
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getUserId())){
            SysMessage message = new SysMessage();
            message.setSender(0L);
            message.setTitle("问题反馈");
            if(type.equals("1")) {
                message.setContent("您的项目有施工问题提出，请及时回复！项目名称："+projectInfo.getProjectName());
            }
            message.setType("1");
            message.setProjectCode(projectInfo.getProjectCode());
            message.setReceiverId(projectInfo.getUserId());
            messageService.insertSysMessage(message);
            /**微信小程序通知**/
            push.push(getPushResult(projectInfo,"0"));
        }
    }

    /***
     * 通知团队负责人
     * @param bizBuildProblemFeedback
     * @param type
     */
    private void sendLeader(BizBuildProblemFeedback bizBuildProblemFeedback,String type){
        BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(bizBuildProblemFeedback.getProjectId());
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getLeaderId())){
            SysMessage message = new SysMessage();
            message.setSender(0L);
            message.setTitle("问题反馈");
            if(type.equals("1")) {
                message.setContent("您的项目有施工问题提出，请及时回复！项目名称："+projectInfo.getProjectName());
            }
            message.setType("2");
            message.setProjectCode(projectInfo.getProjectCode());
            message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
            messageService.insertSysMessage(message);
            /**微信小程序通知**/
            push.push(getPushResult(projectInfo,"1"));
        }
    }

    private PushVo getPushVo(BizProjectInfo projectInfo) {
        SysUser user = userService.getClientInfo(projectInfo.getClientId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_TO_AUDIT).senderId(user.getUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing10", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("phrase4", "增材申请")
                , new WxMaSubscribeMessage.MsgData("thing3", "您的项目有装修材料申请，请及时确认")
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
     * 消息_问题反馈受理通知
     * @param projectInfo
     * @return
     */
    private PushVo getPushResult(BizProjectInfo projectInfo, String type) {
        SysUser user = null;
        String nickName = null;
        if(type.equals("0")){
            user = userService.selectUserById(projectInfo.getUserId());
            nickName = user.getNickName();
        }else {
            if(StringUtils.isNotNull(projectInfo.getLeaderId())){
                user = userService.selectUserById(Long.parseLong(projectInfo.getLeaderId()));
            }
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.FEEDBACK_DISPOSE_Service).senderId(user.getUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = null;
        if(type.equals("0")){
            SysUser client = userService.getClientInfo(projectInfo.getClientId());
            dataList = Arrays.asList(
                    new WxMaSubscribeMessage.MsgData("thing4", projectInfo.getProjectName())
                    , new WxMaSubscribeMessage.MsgData("thing5", "问题反馈")
                    , new WxMaSubscribeMessage.MsgData("phrase6", "待回复")
                    , new WxMaSubscribeMessage.MsgData("thing7", client.getUserName())
                    , new WxMaSubscribeMessage.MsgData("time8", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
            );
        }else {
            dataList = Arrays.asList(
                    new WxMaSubscribeMessage.MsgData("thing4", projectInfo.getProjectName())
                    , new WxMaSubscribeMessage.MsgData("thing5", "问题反馈")
                    , new WxMaSubscribeMessage.MsgData("phrase6", "待整改")
                    , new WxMaSubscribeMessage.MsgData("thing7", nickName)
                    , new WxMaSubscribeMessage.MsgData("time8", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
            );
        }
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = null;
        if(type.equals("0")){
            targetUserInfoList = Collections.singletonList(
                    new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.MAJORDOMO, Arrays.asList(MessageType.MINI_APP_MESSAGE))
            );
        }else {
            targetUserInfoList = Collections.singletonList(
                    new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.FOREMAN, Arrays.asList(MessageType.MINI_APP_MESSAGE))
            );
        }
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

}
