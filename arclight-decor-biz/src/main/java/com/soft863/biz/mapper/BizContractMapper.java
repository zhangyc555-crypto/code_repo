package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizContract;
import com.soft863.biz.domain.response.BizContractVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 平台-合同管理Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-24
 */
public interface BizContractMapper
{
    /**
     * 查询平台-合同管理
     *
     * @param id 平台-合同管理主键
     * @return 平台-合同管理
     */
    public BizContract selectBizContractById(Long id);

    public BizContractVO selectBizContractDetail(Long id);

    /**
     * 查询平台-合同管理列表
     *
     * @param bizContract 平台-合同管理
     * @return 平台-合同管理集合
     */
    public List<BizContractVO> selectBizContractList(BizContract bizContract);

    public List<BizContractVO> getListByClientId(BizContract bizContract);


    public List<BizContract> getBizContractList(BizContract bizContract);

    /**
     * 新增平台-合同管理
     *
     * @param bizContract 平台-合同管理
     * @return 结果
     */
    public int insertBizContract(BizContract bizContract);

    /**
     * 修改平台-合同管理
     *
     * @param bizContract 平台-合同管理
     * @return 结果
     */
    public int updateBizContract(BizContract bizContract);

    /**
     * 删除平台-合同管理
     *
     * @param id 平台-合同管理主键
     * @return 结果
     */
    public int deleteBizContractById(Long id);

    /**
     * 批量删除平台-合同管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizContractByIds(Long[] ids);

    int updateProjectId(@Param("projectId") Long projectId,@Param("idList") List<Long> idList);

    int deleteProjectId(@Param("projectIdList")List<Long> projectIdList);
}
