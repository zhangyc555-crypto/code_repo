package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizFitmentTeamMember;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 装修团队成员Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-25
 */
public interface BizFitmentTeamMemberMapper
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

    public List<BizFitmentTeamMember> selectListByTeamId(@Param("teamId") Long teamId);
    public List<BizFitmentTeamMember> selectByTeamId(@Param("teamId") Long teamId);

    public List<Long> selectUserIdListByTeamId(@Param("teamId") Long teamId);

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
     * 删除装修团队成员
     *
     * @param id 装修团队成员主键
     * @return 结果
     */
    public int deleteBizFitmentTeamMemberById(Long id);


    public int deleteBizFitmentTeamMemberByTeamId(@Param("teamId") Long teamId);

    /**
     * 批量删除装修团队成员
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizFitmentTeamMemberByIds(Long[] ids);

    Integer existByTeamIdAndUserIdList(@Param("teamId") Long teamId,@Param("userIdList") List<Long> userIdList);

    void batchInsert(@Param("teamMemberList") List<BizFitmentTeamMember> teamMemberList);
}
