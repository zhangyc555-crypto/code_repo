package com.soft863.wx.service.impl;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.alibaba.fastjson2.JSON;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.project.BizProjectOfferDetail;
import com.soft863.biz.mapper.BizProjectInfoMapper;
import com.soft863.biz.service.IBizProjectInfoService;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.common.core.domain.entity.WxMaterialAlterRecord;
import com.soft863.common.enums.*;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.bean.BeanUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.service.IPush;
import com.soft863.system.service.ISysMessageService;
import com.soft863.system.service.ISysUserService;
import com.soft863.wx.domain.WxMaterialAlterApply;
import com.soft863.wx.domain.WxMaterialAlterAudit;
import com.soft863.wx.domain.vo.WxMaterialAlterApplyVO;
import com.soft863.wx.mapper.WxMaterialAlterApplyMapper;
import com.soft863.wx.mapper.WxMaterialAlterAuditMapper;
import com.soft863.wx.mapper.WxMaterialAlterRecordMapper;
import com.soft863.wx.service.IWxClientService;
import com.soft863.wx.service.IWxMaterialAlterAuditService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 项目管理_材料变更审核Service业务层处理
 *
 * @author soft863
 * @date 2025-04-03
 */
@Service
public class WxMaterialAlterAuditServiceImpl implements IWxMaterialAlterAuditService
{
    public static final Logger logger = LoggerFactory.getLogger(WxMaterialAlterAuditServiceImpl.class);
    @Autowired
    private WxMaterialAlterAuditMapper wxMaterialAlterAuditMapper;
    @Autowired
    private WxMaterialAlterRecordMapper alterRecordMapper;
    @Autowired
    private WxMaterialAlterApplyMapper alterApplyMapper;
    @Resource
    private BizProjectInfoMapper bizProjectInfoMapper;
    @Autowired
    private IBizProjectInfoService bizProjectInfoService;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWxClientService clientService;
    @Autowired
    private IPush push;

    /**
     * 查询项目管理_材料变更审核
     *
     * @param id 项目管理_材料变更审核主键
     * @return 项目管理_材料变更审核
     */
    @Override
    public WxMaterialAlterAudit selectWxMaterialAlterAuditById(Long id)
    {
        return wxMaterialAlterAuditMapper.selectWxMaterialAlterAuditById(id);
    }

    /**
     * 查询项目管理_材料变更审核列表
     *
     * @param wxMaterialAlterAudit 项目管理_材料变更审核
     * @return 项目管理_材料变更审核
     */
    @Override
    public List<WxMaterialAlterAudit> selectWxMaterialAlterAuditList(WxMaterialAlterAudit wxMaterialAlterAudit)
    {
        return wxMaterialAlterAuditMapper.selectWxMaterialAlterAuditList(wxMaterialAlterAudit);
    }

    /**
     * 新增项目管理_材料变更审核
     *
     * @param wxMaterialAlterAudit 项目管理_材料变更审核
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertWxMaterialAlterAudit(WxMaterialAlterAudit wxMaterialAlterAudit)
    {
        EntityUtils.setCreate(wxMaterialAlterAudit);
        WxMaterialAlterApply alterApply = null;
        /**业主审核通过创建订单**/
        if(wxMaterialAlterAudit.getType().equals("0") && wxMaterialAlterAudit.getStatus().equals("1")){
            alterApply = alterApplyMapper.selectWxMaterialAlterApplyById(wxMaterialAlterAudit.getApplyId());
            createOrder(alterApply);
        }
        int res = wxMaterialAlterAuditMapper.insertWxMaterialAlterAudit(wxMaterialAlterAudit);
        if(res > 0){
            EntityUtils.setUpdate(alterApply);
            /**根据状态，审批人等信息修改主数据状态**/
            if(wxMaterialAlterAudit.getType().equals("1")){
                /**管家审核**/
                if(wxMaterialAlterAudit.getStatus().equals("1")){
                    /**审批通过**/
                    alterApply.setStatus("2");
                    alterApplyMapper.updateWxMaterialAlterApply(alterApply);
                    /**审批通过通知客户**/
                    sendClient(alterApply,"1");
                }else {
                    /**审批不通过**/
                    alterApply.setStatus("1");
                    alterApplyMapper.updateWxMaterialAlterApply(alterApply);
                    /**审批未通过通知团队负责人**/
                    sendLeader(alterApply,"0");
                }
            }else {
                if(wxMaterialAlterAudit.getStatus().equals("1")){
                    /**审批通过**/
                    alterApply.setStatus("4");
                    alterApplyMapper.updateWxMaterialAlterApply(alterApply);
                    /**增材客户审批通过，通知管家和团队负责人**/
                    sendMajor(alterApply,"1");
                    sendLeader(alterApply,"1");
                }else {
                    /**审批不通过**/
                    alterApply.setStatus("3");
                    alterApplyMapper.updateWxMaterialAlterApply(alterApply);
                    /**增材客户审批不通过，通知管家和团队负责人**/
                    sendMajor(alterApply,"0");
                    sendLeader(alterApply,"2");
                }
            }
        }
        return res;
    }

    /**
     * 增材申请业主审核通过,创建订单
     * 根据施工排期每个类目的第一条开始日期(为客户期望到货日期),
     * 然后根据材料名称,属性,供应商名称查询对应的商品/辅材,根据项目阶段形成订单进行下单(为平台下单,同一个阶段按照商品分别生成订单)
     */
    private void createOrder(WxMaterialAlterApply alterApply){
        if (String.valueOf(Constants.NUM_TWO).equals(alterApply.getType())){
            return;
        }
        BizProjectInfo projectInfo = bizProjectInfoMapper.selectBizProjectByCode(alterApply.getProjectCode());
        //从材料变更记录中获取材料信息
        WxMaterialAlterRecord wxMaterialAlterRecord=new WxMaterialAlterRecord();
        wxMaterialAlterRecord.setAlterId(alterApply.getId());
        wxMaterialAlterRecord.setIsMainList(Arrays.asList(MaterialAttributeEnum.AUXILIARY_MATERIAL.getCode(),MaterialAttributeEnum.PRINCIPAL_MATERIAL.getCode()));
        wxMaterialAlterRecord.setType("1");
        List<WxMaterialAlterRecord> materialAlterRecordList = alterRecordMapper.selectWxMaterialAlterRecordList(wxMaterialAlterRecord).stream().filter(p->p.getNum()!=null&&p.getNum()>0).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(materialAlterRecordList)){
            return;
        }
        if (materialAlterRecordList.stream().anyMatch(p->p.getSupplierId()==null)){
            logger.error("提交项目时创建订单失败,材料找不到对应供应商\n项目编码:{}\n材料信息:{}",projectInfo.getProjectCode(), JSON.toJSON(materialAlterRecordList.stream().filter(p->p.getSupplierId()==null).collect(Collectors.toList())));
            throw new ServiceException("材料找不到对应供应商");
        }
        //材料信息
        List<BizProjectOfferDetail> offerDetails = materialAlterRecordList.stream().map(p -> {
            BizProjectOfferDetail offerDetail = new BizProjectOfferDetail();
            BeanUtils.copyBeanProp(offerDetail, p);
            offerDetail.setMaterialPrediction(p.getNum());
            return offerDetail;
        }).collect(Collectors.toList());
        bizProjectInfoService.createOrder(projectInfo, offerDetails);
    }

    /**
     * 修改项目管理_材料变更审核
     *
     * @param wxMaterialAlterAudit 项目管理_材料变更审核
     * @return 结果
     */
    @Override
    public int updateWxMaterialAlterAudit(WxMaterialAlterAudit wxMaterialAlterAudit)
    {
        EntityUtils.setUpdate(wxMaterialAlterAudit);
        return wxMaterialAlterAuditMapper.updateWxMaterialAlterAudit(wxMaterialAlterAudit);
    }

    /**
     * 批量删除项目管理_材料变更审核
     *
     * @param ids 需要删除的项目管理_材料变更审核主键
     * @return 结果
     */
    @Override
    public int deleteWxMaterialAlterAuditByIds(Long[] ids)
    {
        return wxMaterialAlterAuditMapper.deleteWxMaterialAlterAuditByIds(ids);
    }

    /**
     * 删除项目管理_材料变更审核信息
     *
     * @param id 项目管理_材料变更审核主键
     * @return 结果
     */
    @Override
    public int deleteWxMaterialAlterAuditById(Long id)
    {
        return wxMaterialAlterAuditMapper.deleteWxMaterialAlterAuditById(id);
    }

    @Override
    /**材料申报审批详情**/
    public WxMaterialAlterApplyVO getAlterDetail(Long applyId){
        WxMaterialAlterApplyVO applyVO = wxMaterialAlterAuditMapper.getAlterDetail(applyId);
        if(applyVO != null){
            /**审批详情**/
            WxMaterialAlterAudit alterAudit = new WxMaterialAlterAudit();
            alterAudit.setApplyId(applyId);
            applyVO.setAuditList(wxMaterialAlterAuditMapper.selectWxMaterialAlterAuditList(alterAudit));
            /**材料清单**/
            applyVO.setMaterialList(alterRecordMapper.getMaterialList(applyId,"1"));
        }
        return applyVO;
    }

    /***
     * 通知客户
     * @param alterApply
     * @param type
     */
    private void sendClient(WxMaterialAlterApply alterApply,String type){
        if(type.equals("1")){
            BizProjectInfo projectInfo = bizProjectInfoMapper.selectBizProjectByCode(alterApply.getProjectCode());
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
     * @param alterApply
     * @param type
     */
    private void sendMajor(WxMaterialAlterApply alterApply,String type){
        BizProjectInfo projectInfo = bizProjectInfoMapper.selectBizProjectByCode(alterApply.getProjectCode());
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getUserId())){
            SysMessage message = new SysMessage();
            message.setSender(0L);
            message.setTitle("项目增材申请");
            if(type.equals("0")){
                message.setContent("您的项目装修材料申请，客户审批未通过！项目名称："+projectInfo.getProjectName());
            }else {
                message.setContent("您的项目装修材料申请，审批已通过！项目名称："+projectInfo.getProjectName());
            }
            message.setType("1");
            message.setProjectCode(projectInfo.getProjectCode());
            message.setReceiverId(projectInfo.getUserId());
            messageService.insertSysMessage(message);
            /**微信小程序通知**/
            push.push(getPushMajorResult(projectInfo,type));
        }
    }

    /***
     * 通知团队负责人
     * @param alterApply
     * @param type
     */
    private void sendLeader(WxMaterialAlterApply alterApply,String type){
        BizProjectInfo projectInfo = bizProjectInfoMapper.selectBizProjectByCode(alterApply.getProjectCode());
        if(projectInfo != null && StringUtils.isNotNull(projectInfo.getLeaderId())){
            SysMessage message = new SysMessage();
            message.setSender(0L);
            message.setTitle("项目增材申请");
            if(type.equals("0")){
                message.setContent("您的项目装修材料申请，管家审批未通过！项目名称："+projectInfo.getProjectName());
            }if(type.equals("1")){
                message.setContent("您的项目装修材料申请，审批已通过！项目名称："+projectInfo.getProjectName());
            }else {
                message.setContent("您的项目装修材料申请，客户审批未通过！项目名称："+projectInfo.getProjectName());
            }
            message.setType("2");
            message.setProjectCode(projectInfo.getProjectCode());
            message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
            messageService.insertSysMessage(message);
            /**微信小程序通知**/
            push.push(getPushTeamResult(projectInfo,type));
        }
    }

    private PushVo getPushVo(BizProjectInfo projectInfo) {
        WxClient client = clientService.selectWxClientById(projectInfo.getClientId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_TO_AUDIT).senderId(client.getId())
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
                new PushVo.TargetUserInfo(client.getOpenId(), client.getId(), client.getPhone(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    private PushVo getPushMajorResult(BizProjectInfo projectInfo,String type) {
        SysUser user = userService.selectUserById(projectInfo.getUserId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_AUDIT_RESULT_Service).senderId(user.getUserId())
                .build();
        String thing3;
        if(type.equals("0")){
            thing3 = "您的项目装修材料申请，客户审批未通过！";
        }else {
            thing3 = "您的项目装修材料申请，审批已通过！";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing11", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing2", "项目增材申请")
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

    private PushVo getPushTeamResult(BizProjectInfo projectInfo,String type) {
        SysUser user = null;
        if(StringUtils.isNotNull(projectInfo.getLeaderId())){
            user = userService.selectUserById(Long.parseLong(projectInfo.getLeaderId()));
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_AUDIT_RESULT_Service).senderId(user.getUserId())
                .build();
        String thing3;
        if(type.equals("0")){
            thing3 = "您的项目装修材料申请，管家审批未通过！";
        }if(type.equals("1")){
            thing3 = "您的项目装修材料申请，审批已通过！";
        }else {
            thing3 = "您的项目装修材料申请，客户审批未通过！";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing11", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing2", "项目增材申请")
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
}
