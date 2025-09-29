package com.soft863.wx.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.biz.domain.BizMeasureHouseAppoint;
import com.soft863.biz.domain.project.BizProjectInfo;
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
import com.soft863.wx.domain.WxMaterialAlterApply;
import com.soft863.wx.domain.WxMaterialAlterAudit;
import com.soft863.wx.mapper.WxMaterialAlterApplyMapper;
import com.soft863.wx.mapper.WxMaterialAlterAuditMapper;
import com.soft863.wx.mapper.WxMaterialAlterRecordMapper;
import com.soft863.wx.service.IWxMaterialAlterApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 项目管理_材料变更申请Service业务层处理
 *
 * @author soft863
 * @date 2025-04-03
 */
@Service
public class WxMaterialAlterApplyServiceImpl implements IWxMaterialAlterApplyService
{
    @Autowired
    private WxMaterialAlterApplyMapper wxMaterialAlterApplyMapper;
    @Autowired
    private WxMaterialAlterRecordMapper alterRecordMapper;
    @Autowired
    private WxMaterialAlterAuditMapper alterAuditMapper;
    @Autowired
    private BizProjectInfoMapper projectInfoMapper;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IPush push;

    /**
     * 查询项目管理_材料变更申请
     *
     * @param id 项目管理_材料变更申请主键
     * @return 项目管理_材料变更申请
     */
    @Override
    public WxMaterialAlterApply selectWxMaterialAlterApplyById(Long id)
    {
        return wxMaterialAlterApplyMapper.selectWxMaterialAlterApplyById(id);
    }

    /**
     * 查询项目管理_材料变更申请列表
     *
     * @param wxMaterialAlterApply 项目管理_材料变更申请
     * @return 项目管理_材料变更申请
     */
    @Override
    public List<WxMaterialAlterApply> selectWxMaterialAlterApplyList(WxMaterialAlterApply wxMaterialAlterApply)
    {
        List<WxMaterialAlterApply> applyList = wxMaterialAlterApplyMapper.selectWxMaterialAlterApplyList(wxMaterialAlterApply);
        if(applyList.size() > 0){
            applyList.stream().forEach(a ->{
                WxMaterialAlterAudit alterAudit = new WxMaterialAlterAudit();
                alterAudit.setApplyId(a.getId());
                a.setAuditList(alterAuditMapper.selectWxMaterialAlterAuditList(alterAudit));
            });
        }
        return applyList;
    }

    /**
     * 新增项目管理_材料变更申请
     *
     * @param wxMaterialAlterApply 项目管理_材料变更申请
     * @return 结果
     */
    @Override
    public int insertWxMaterialAlterApply(WxMaterialAlterApply wxMaterialAlterApply)
    {
        EntityUtils.setCreate(wxMaterialAlterApply);
        int res = wxMaterialAlterApplyMapper.insertWxMaterialAlterApply(wxMaterialAlterApply);
        if(res > 0){
            /**申报材料**/
            if(StringUtils.isNotNull(wxMaterialAlterApply.getMaterialList())){
                wxMaterialAlterApply.getMaterialList().stream().forEach(m ->{
                    EntityUtils.setCreate(m);
                    m.setAlterId(wxMaterialAlterApply.getId());
                    m.setType("1");
                    alterRecordMapper.insertWxMaterialAlterRecord(m);
                });
            }
            /**材料申请通知审批人**/
            BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectByCode(wxMaterialAlterApply.getProjectCode());
            /**通知管家**/
            if(projectInfo != null && StringUtils.isNotNull(projectInfo.getUserId())){
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("项目增材申请");
                message.setContent("您的项目有装修材料申请，请及时确认！项目名称："+projectInfo.getProjectName());
                message.setType("1");
                message.setProjectCode(projectInfo.getProjectCode());
                message.setReceiverId(projectInfo.getUserId());
                messageService.insertSysMessage(message);
                /**微信小程序通知**/
                push.push(getPushVo(projectInfo));
            }
        }
        return res;
    }

    /**
     * 修改项目管理_材料变更申请
     *
     * @param wxMaterialAlterApply 项目管理_材料变更申请
     * @return 结果
     */
    @Override
    public int updateWxMaterialAlterApply(WxMaterialAlterApply wxMaterialAlterApply)
    {
        EntityUtils.setUpdate(wxMaterialAlterApply);
        return wxMaterialAlterApplyMapper.updateWxMaterialAlterApply(wxMaterialAlterApply);
    }

    /**
     * 批量删除项目管理_材料变更申请
     *
     * @param ids 需要删除的项目管理_材料变更申请主键
     * @return 结果
     */
    @Override
    public int deleteWxMaterialAlterApplyByIds(Long[] ids)
    {
        return wxMaterialAlterApplyMapper.deleteWxMaterialAlterApplyByIds(ids);
    }

    /**
     * 删除项目管理_材料变更申请信息
     *
     * @param id 项目管理_材料变更申请主键
     * @return 结果
     */
    @Override
    public int deleteWxMaterialAlterApplyById(Long id)
    {
        return wxMaterialAlterApplyMapper.deleteWxMaterialAlterApplyById(id);
    }

    /**
     * 消息_增材申请（通知管家审批）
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
                , new WxMaSubscribeMessage.MsgData("phrase4", "增材申请")
                , new WxMaSubscribeMessage.MsgData("thing3", "团队负责人申请增材，待管家审批")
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
