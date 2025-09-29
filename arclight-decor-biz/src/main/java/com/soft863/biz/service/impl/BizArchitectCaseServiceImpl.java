package com.soft863.biz.service.impl;

import com.alibaba.fastjson2.JSON;
import com.soft863.biz.domain.BizArchitectCase;
import com.soft863.biz.domain.request.BizArchitectCaseListQueryVO;
import com.soft863.biz.domain.response.MyArchitectCaseStatistics;
import com.soft863.biz.mapper.BizArchitectCaseMapper;
import com.soft863.biz.service.IBizArchitectCaseService;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.enums.*;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.mapper.SysUserMapper;
import com.soft863.system.service.IPush;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 设计师案例Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-27
 */
@Service
public class BizArchitectCaseServiceImpl implements IBizArchitectCaseService {
    private final static Logger logger = LoggerFactory.getLogger(BizArchitectCaseServiceImpl.class);
    @Resource
    private BizArchitectCaseMapper bizArchitectCaseMapper;

    @Value("${role.operate:}")
    private String operate;

    @Resource
    private SysUserMapper sysUserMapper;
    @Value("${role.architect:}")
    private String architect;

    @Autowired
    private IPush push;
    /**
     * 查询设计师案例
     *
     * @param id 设计师案例主键
     * @return 设计师案例
     */
    @Override
    public BizArchitectCase selectBizArchitectCaseById(Long id) {
        return bizArchitectCaseMapper.selectBizArchitectCaseById(id);
    }

    /**
     * 查询设计师案例列表
     *
     * @param bizArchitectCase 设计师案例
     * @return 设计师案例
     */
    @Override
    public List<BizArchitectCase> selectBizArchitectCaseList(BizArchitectCase bizArchitectCase) {
        if (SecurityUtils.haveRole(architect)){
            //设计师只能看自己的
            bizArchitectCase.setArchitectUserId(SecurityUtils.getUserId());
        }else {
            //平台管理人员只能看待审核,审核通过和审核不通过的
            bizArchitectCase.setStatusList(Arrays.asList(ArchitectCaseStatusEnum.TO_AUDIT.getCode()
                    ,ArchitectCaseStatusEnum.AUDIT_PASS.getCode()
                    ,ArchitectCaseStatusEnum.AUDIT_REJECT.getCode()
            ));
        }
        return bizArchitectCaseMapper.selectBizArchitectCaseList(bizArchitectCase);
    }

    /**
     * 案例库设计师案例列表
     * @param bizArchitectCase 设计师案例
     * @return
     */
    @Override
    public List<BizArchitectCase> getBizArchitectCaseList(BizArchitectCase bizArchitectCase) {
        //平台管理人员只能看待审核,审核通过和审核不通过的
        bizArchitectCase.setStatusList(Arrays.asList(ArchitectCaseStatusEnum.TO_AUDIT.getCode()
            ,ArchitectCaseStatusEnum.AUDIT_PASS.getCode()
            ,ArchitectCaseStatusEnum.AUDIT_REJECT.getCode()
        ));
        return bizArchitectCaseMapper.getBizArchitectCaseList(bizArchitectCase);
    }

    /**
     * 新增设计师案例
     *
     * @param bizArchitectCase 设计师案例
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizArchitectCase(BizArchitectCase bizArchitectCase) {
        EntityUtils.setCreate(bizArchitectCase);
        bizArchitectCase.setTotalCost(bizArchitectCase.getMainMaterialCost().add(bizArchitectCase.getAuxiliaryMaterialCost()).add(bizArchitectCase.getLaborMaterialCost()));
        //获取案例号
        bizArchitectCase.setCaseNo(getCode());
        bizArchitectCase.setArchitectUserId(SecurityUtils.getUserId());
        int result = bizArchitectCaseMapper.insertBizArchitectCase(bizArchitectCase);
        if (result>0&&ArchitectCaseStatusEnum.TO_AUDIT.getCode().equals(bizArchitectCase.getStatus())){
            //发送消息
            architectCaseAuditPush(bizArchitectCase);
        }
        return result;
    }

    /**
     * 设计师案例审核提醒发送消息
     * @param bizArchitectCase
     */
    private void architectCaseAuditPush(BizArchitectCase bizArchitectCase) {
        try {
            List<SysUser> operateUserList = sysUserMapper.selectUserListByRoleName(operate,null);
            if (CollectionUtils.isEmpty(operateUserList)){
                return;
            }
            PushVo pushVo = PushVo.builder()
                    .templateEnum(MessageTemplateEnum.ARCHITECT_CASE_AUDIT).senderId(SecurityUtils.getUserId())
                    .extraContent(String.format("案例编号：%s",bizArchitectCase.getCaseNo()))
                    .build();
            List<PushVo.TargetUserInfo> targetUserInfoList = operateUserList.stream().map(p-> new PushVo.TargetUserInfo(p.getOpenId(),p.getUserId(),p.getPhonenumber(),null,MessageTargetUserType.OPERATE, Collections.singletonList(MessageType.NOTICE))).collect(Collectors.toList());
            pushVo.setTargetUserInfoList(targetUserInfoList);
            push.push(pushVo);
        } catch (Exception e) {
            logger.error("设计师案例审核提醒发送消息失败,设计师案例:{}", JSON.toJSONString(bizArchitectCase), e);
        }
    }

    /**
     * 生成案例号
     *
     * @return
     */
    private String getCode() {
        Long count=bizArchitectCaseMapper.selectCountByData(LocalDate.now(),LocalDate.now().plusDays(1));
        return String.format(CodeFormatEnum.ARCHITECT_CASE_NO.getCode(), LocalDate.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYYMMDD)), count+1);
    }

    /**
     * 修改设计师案例
     *
     * @param bizArchitectCase 设计师案例
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizArchitectCase(BizArchitectCase bizArchitectCase) {
        EntityUtils.setUpdate(bizArchitectCase);
        //是否展示改为否,是否是平台案例改为否,审核意见清空
        bizArchitectCase.setShowFlag(String.valueOf(Constants.NUM_ZERO));
        bizArchitectCase.setPlatformCaseFlag(String.valueOf(Constants.NUM_ZERO));
        bizArchitectCase.setTotalCost(bizArchitectCase.getMainMaterialCost().add(bizArchitectCase.getAuxiliaryMaterialCost()).add(bizArchitectCase.getLaborMaterialCost()));
        int result = bizArchitectCaseMapper.updateBizArchitectCase(bizArchitectCase);
        if (result>0&&ArchitectCaseStatusEnum.TO_AUDIT.getCode().equals(bizArchitectCase.getStatus())){
            //发送消息
            architectCaseAuditPush(bizArchitectCase);
        }
        return result;
    }

    /**
     * 审核
     *
     * @param bizArchitectCase 设计师案例
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int audit(BizArchitectCase bizArchitectCase) {
        EntityUtils.setUpdate(bizArchitectCase);
        bizArchitectCase.setAuditBy(SecurityUtils.getNickName());
        /**审核通过默认展示**/
        if(StringUtils.isNotNull(bizArchitectCase.getStatus()) && bizArchitectCase.getStatus().equals("2")){
            bizArchitectCase.setShowFlag("1");
        }
        return bizArchitectCaseMapper.updateBizArchitectCase(bizArchitectCase);
    }

    /**
     * 批量删除设计师案例
     *
     * @param ids 需要删除的设计师案例主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizArchitectCaseByIds(Long[] ids) {
        return bizArchitectCaseMapper.deleteBizArchitectCaseByIds(ids);
    }

    /**
     * 删除设计师案例信息
     *
     * @param id 设计师案例主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizArchitectCaseById(Long id) {
        return bizArchitectCaseMapper.deleteBizArchitectCaseById(id);
    }

    /**
     * 修改平台展示状态
     *
     * @param bizArchitectCase
     * @return
     */
    @Override
    public int updatePlatformCaseFlag(BizArchitectCase bizArchitectCase) {
        BizArchitectCase oldBizArchitectCase = bizArchitectCaseMapper.selectBizArchitectCaseById(bizArchitectCase.getId());
        //审核通过才能平台展示
        if (String.valueOf(Constants.NUM_ONE).equals(bizArchitectCase.getPlatformCaseFlag())
                && !(ArchitectCaseStatusEnum.AUDIT_PASS.getCode().equals(oldBizArchitectCase.getStatus()))) {
            throw new ServiceException("已提交,审核通过的案例才能添加平台展示");
        }
        EntityUtils.setUpdate(bizArchitectCase);
        return bizArchitectCaseMapper.updateBizArchitectCase(bizArchitectCase);
    }

    /**
     * 修改展示状态
     *
     * @param bizArchitectCase
     * @return
     */
    @Override
    public int updateShowFlag(BizArchitectCase bizArchitectCase) {
        BizArchitectCase oldBizArchitectCase = bizArchitectCaseMapper.selectBizArchitectCaseById(bizArchitectCase.getId());
        if (String.valueOf(Constants.NUM_ONE).equals(bizArchitectCase.getShowFlag())&&!ArchitectCaseStatusEnum.AUDIT_PASS.getCode().equals(oldBizArchitectCase.getStatus())) {
            //审核通过才能展示
            throw new ServiceException("已提交,审核通过的案例才能展示");
        }
        EntityUtils.setUpdate(bizArchitectCase);
        return bizArchitectCaseMapper.updateBizArchitectCase(bizArchitectCase);
    }

    /**
     * 设计师获取我的案例列表
     *
     * @return
     */
    @Override
    public List<BizArchitectCase> myCaseList(String showFlag) {
        BizArchitectCase bizArchitectCase = new BizArchitectCase();
        bizArchitectCase.setArchitectUserId(SecurityUtils.getUserId());
        bizArchitectCase.setShowFlag(showFlag);
        return bizArchitectCaseMapper.selectBizArchitectCaseList(bizArchitectCase);
    }

    /**
     * 设计师获取案例统计
     * @return
     */
    @Override
    public MyArchitectCaseStatistics myCaseStatistics() {
        return bizArchitectCaseMapper.myCaseStatistics(SecurityUtils.getUserId());
    }

    /**
     * 设计师获取案例详细信息
     * @param id
     * @return
     */
    @Override
    public BizArchitectCase myCaseDetail(Long id) {
        return bizArchitectCaseMapper.getBizArchitectCaseById(id,null);
    }

    /**
     * 用户获取设计师案例列表
     * @return
     */
    @Override
    public List<BizArchitectCase> caseList(Long architectUserId) {
        BizArchitectCase bizArchitectCase = new BizArchitectCase();
        bizArchitectCase.setArchitectUserId(architectUserId);
        bizArchitectCase.setStatus(ArchitectCaseStatusEnum.AUDIT_PASS.getCode());
        bizArchitectCase.setShowFlag(String.valueOf(Constants.NUM_ONE));
        return bizArchitectCaseMapper.selectBizArchitectCaseList(bizArchitectCase);
    }

    /**
     * 用户获取设计师案例详细信息
     * @param id
     * @return
     */
    @Override
    public BizArchitectCase caseDetail(Long id) {
        Long clientId=null;
        try {
            clientId = SecurityUtils.getLoginUser().getClientId();
        } catch (Exception ignored) {
        }
        BizArchitectCase architectCase = bizArchitectCaseMapper.getBizArchitectCaseById(id,clientId);
        if (architectCase==null){
            throw new ServiceException("案例不存在");
        }
        //浏览量+1
        bizArchitectCaseMapper.incrementViews(id);
        return architectCase;
    }

    /**
     * 装修案例列表
     * @param queryVO
     * @return
     */
    @Override
    public List<BizArchitectCase> fitmentCaseList(BizArchitectCaseListQueryVO queryVO) {
        if (StringUtils.isNotEmpty(queryVO.getAreaRange())){
            AreaRangeEnum areaRangeEnum = AreaRangeEnum.getByCode(queryVO.getAreaRange());
            if (areaRangeEnum!=null){
                queryVO.setAreaMin(areaRangeEnum.getMin());
                queryVO.setAreaMax(areaRangeEnum.getMax());
            }
        }
        if (StringUtils.isNotEmpty(queryVO.getBedroomsNumberType())){
            BedroomsNumberTypeEnum bedroomsNumberTypeEnum = BedroomsNumberTypeEnum.getByCode(queryVO.getBedroomsNumberType());
            if (bedroomsNumberTypeEnum!=null){
                if (bedroomsNumberTypeEnum.getNumber()>=Constants.NUM_FOUR){
                    queryVO.setBedroomsNumberMin(bedroomsNumberTypeEnum.getNumber());
                }else {
                    queryVO.setBedroomsNumber(bedroomsNumberTypeEnum.getNumber());
                }
            }
        }
        if (queryVO.getTotalCostMin()!=null){
            queryVO.setTotalCostMin(BigDecimal.valueOf(10000).multiply(queryVO.getTotalCostMin()));
        }
        if (queryVO.getTotalCostMax()!=null){
            queryVO.setTotalCostMax(BigDecimal.valueOf(10000).multiply(queryVO.getTotalCostMax()));
        }
        return bizArchitectCaseMapper.fitmentCaseList(queryVO);
    }
}
