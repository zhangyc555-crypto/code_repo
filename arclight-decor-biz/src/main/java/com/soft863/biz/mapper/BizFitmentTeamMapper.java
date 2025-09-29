package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizFitmentTeam;
import com.soft863.biz.domain.response.BizFitmentTeamVO;
import com.soft863.biz.domain.vo.BizClientFitmentTeamVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 装修团队Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-25
 */
public interface BizFitmentTeamMapper
{
    /**
     * 查询装修团队
     *
     * @param id 装修团队主键
     * @return 装修团队
     */
    public BizFitmentTeam selectBizFitmentTeamById(Long id);


    public BizFitmentTeamVO selectBizFitmentTeamVO(BizFitmentTeam bizFitmentTeam);

    public BizFitmentTeamVO selectDetailById(@Param("id") Long id,@Param("clientId")Long clientId);

    /**
     * 查询装修团队列表
     *
     * @param bizFitmentTeam 装修团队
     * @return 装修团队集合
     */
    public List<BizFitmentTeam> selectBizFitmentTeamList(BizFitmentTeam bizFitmentTeam);

    public List<BizFitmentTeamVO> selectBizFitmentTeamVOList(BizFitmentTeam bizFitmentTeam);


    public List<BizFitmentTeam> getBizFitmentTeamList(BizFitmentTeam bizFitmentTeam);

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
     * 删除装修团队
     *
     * @param id 装修团队主键
     * @return 结果
     */
    public int deleteBizFitmentTeamById(Long id);

    /**
     * 批量删除装修团队
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizFitmentTeamByIds(Long[] ids);

    public List<BizClientFitmentTeamVO> getTeamList();

    public List<BizFitmentTeamVO> getFitmentTeamVOList(@Param("clientId") Long clientId);

    public BizFitmentTeamVO getFitmentTeamVOById(@Param("id") Long id, @Param("clientId") Long clientId);

    /**收藏的团队列表**/
    public List<BizFitmentTeamVO> getCollectTeamList(Long clientId);
}
