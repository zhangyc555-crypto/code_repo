package com.soft863.biz.service;

import java.util.List;
import com.soft863.biz.domain.BizFitmentTeamMember;

/**
 * 装修团队成员Service接口
 *
 * @author tianyakun
 * @date 2025-03-25
 */
public interface IBizFitmentTeamMemberService
{
    /**
     * 查询装修团队成员
     *
     * @param id 装修团队成员主键
     * @return 装修团队成员
     */
    public BizFitmentTeamMember selectBizFitmentTeamMemberById(Long id);

    /**
     * 查询装修团队成员列表
     *
     * @param bizFitmentTeamMember 装修团队成员
     * @return 装修团队成员集合
     */
    public List<BizFitmentTeamMember> selectBizFitmentTeamMemberList(BizFitmentTeamMember bizFitmentTeamMember);

    /**
     * 新增装修团队成员
     *
     * @param bizFitmentTeamMember 装修团队成员
     * @return 结果
     */
    public int insertBizFitmentTeamMember(BizFitmentTeamMember bizFitmentTeamMember);

    /**
     * 修改装修团队成员
     *
     * @param bizFitmentTeamMember 装修团队成员
     * @return 结果
     */
    public int updateBizFitmentTeamMember(BizFitmentTeamMember bizFitmentTeamMember);

    /**
     * 批量删除装修团队成员
     *
     * @param ids 需要删除的装修团队成员主键集合
     * @return 结果
     */
    public int deleteBizFitmentTeamMemberByIds(Long[] ids);

    /**
     * 删除装修团队成员信息
     *
     * @param id 装修团队成员主键
     * @return 结果
     */
    public int deleteBizFitmentTeamMemberById(Long id);
}
