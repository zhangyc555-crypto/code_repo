package com.soft863.biz.service;

import com.soft863.biz.domain.BizFitmentTeam;
import com.soft863.biz.domain.response.BizFitmentTeamVO;
import com.soft863.biz.domain.vo.BizClientFitmentTeamVO;

import java.util.List;

/**
 * 装修团队Service接口
 *
 * @author tianyakun
 * @date 2025-03-25
 */
public interface IBizFitmentTeamService
{
    /**
     * 查询装修团队
     *
     * @param id 装修团队主键
     * @return 装修团队
     */
    public BizFitmentTeam selectBizFitmentTeamById(Long id);


    public BizFitmentTeamVO selectBizFitmentTeamVOById(Long id);

    public BizFitmentTeamVO selectBizFitmentTeamVO(BizFitmentTeam bizFitmentTeam);

    /**
     * 查询装修团队列表
     *
     * @param bizFitmentTeam 装修团队
     * @return 装修团队集合
     */
    public List<BizFitmentTeamVO> selectBizFitmentTeamList(BizFitmentTeam bizFitmentTeam);

    /**
     * 新增装修团队
     *
     * @param bizFitmentTeam 装修团队
     * @return 结果
     */
    public int insertBizFitmentTeam(BizFitmentTeam bizFitmentTeam);

    /**
     * 修改装修团队
     *
     * @param bizFitmentTeam 装修团队
     * @return 结果
     */
    public int updateBizFitmentTeam(BizFitmentTeam bizFitmentTeam);

    /**
     * 修改装修团队状态
     * @param bizFitmentTeam
     * @return
     */
    public int updateStatus(BizFitmentTeam bizFitmentTeam);

    /**
     * 批量删除装修团队
     *
     * @param ids 需要删除的装修团队主键集合
     * @return 结果
     */
    public int deleteBizFitmentTeamByIds(Long[] ids);

    /**
     * 删除装修团队信息
     *
     * @param id 装修团队主键
     * @return 结果
     */
    public int deleteBizFitmentTeamById(Long id);

    public List<BizClientFitmentTeamVO> getTeamList();

    public List<BizFitmentTeamVO> getFitmentTeamList(Long clientId);

    public BizFitmentTeamVO getFitmentTeamVOById(Long id,Long clientId);

    /**收藏的团队列表**/
    public List<BizFitmentTeamVO> getCollectTeamList(Long clientId);
}
