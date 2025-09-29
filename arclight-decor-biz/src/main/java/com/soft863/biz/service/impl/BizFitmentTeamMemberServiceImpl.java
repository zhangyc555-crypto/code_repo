package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizFitmentTeamMember;
import com.soft863.biz.mapper.BizFitmentTeamMemberMapper;
import com.soft863.biz.service.IBizFitmentTeamMemberService;
import com.soft863.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 装修团队成员Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@Service
public class BizFitmentTeamMemberServiceImpl implements IBizFitmentTeamMemberService
{
    @Autowired
    private BizFitmentTeamMemberMapper bizFitmentTeamMemberMapper;

    /**
     * 查询装修团队成员
     *
     * @param id 装修团队成员主键
     * @return 装修团队成员
     */
    @Override
    public BizFitmentTeamMember selectBizFitmentTeamMemberById(Long id)
    {
        return bizFitmentTeamMemberMapper.selectBizFitmentTeamMemberById(id);
    }

    /**
     * 查询装修团队成员列表
     *
     * @param bizFitmentTeamMember 装修团队成员
     * @return 装修团队成员
     */
    @Override
    public List<BizFitmentTeamMember> selectBizFitmentTeamMemberList(BizFitmentTeamMember bizFitmentTeamMember)
    {
        return bizFitmentTeamMemberMapper.selectBizFitmentTeamMemberList(bizFitmentTeamMember);
    }

    /**
     * 新增装修团队成员
     *
     * @param bizFitmentTeamMember 装修团队成员
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizFitmentTeamMember(BizFitmentTeamMember bizFitmentTeamMember)
    {
        bizFitmentTeamMember.setCreateTime(DateUtils.getNowDate());
        return bizFitmentTeamMemberMapper.insertBizFitmentTeamMember(bizFitmentTeamMember);
    }

    /**
     * 修改装修团队成员
     *
     * @param bizFitmentTeamMember 装修团队成员
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizFitmentTeamMember(BizFitmentTeamMember bizFitmentTeamMember)
    {
        bizFitmentTeamMember.setUpdateTime(DateUtils.getNowDate());
        return bizFitmentTeamMemberMapper.updateBizFitmentTeamMember(bizFitmentTeamMember);
    }

    /**
     * 批量删除装修团队成员
     *
     * @param ids 需要删除的装修团队成员主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizFitmentTeamMemberByIds(Long[] ids)
    {
        return bizFitmentTeamMemberMapper.deleteBizFitmentTeamMemberByIds(ids);
    }

    /**
     * 删除装修团队成员信息
     *
     * @param id 装修团队成员主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizFitmentTeamMemberById(Long id)
    {
        return bizFitmentTeamMemberMapper.deleteBizFitmentTeamMemberById(id);
    }
}
