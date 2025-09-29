package com.soft863.biz.service;

import com.soft863.biz.domain.BizContract;
import com.soft863.biz.domain.response.BizContractVO;

import java.util.List;

/**
 * 平台-合同管理Service接口
 *
 * @author tianyakun
 * @date 2025-03-24
 */
public interface IBizContractService
{
    /**
     * 查询平台-合同管理
     *
     * @param id 平台-合同管理主键
     * @return 平台-合同管理
     */
    public BizContractVO selectBizContractById(Long id);

    /**
     * 查询平台-合同管理列表
     *
     * @param bizContract 平台-合同管理
     * @return 平台-合同管理集合
     */
    public List<BizContractVO> selectBizContractList(BizContract bizContract);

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
     * 批量删除平台-合同管理
     *
     * @param ids 需要删除的平台-合同管理主键集合
     * @return 结果
     */
    public int deleteBizContractByIds(Long[] ids);

    /**
     * 删除平台-合同管理信息
     *
     * @param id 平台-合同管理主键
     * @return 结果
     */
    public int deleteBizContractById(Long id);

    /**
     * 根据客户id获取合同列表
     * @return
     */
    List<BizContractVO> getListByClientId(BizContract bizContract);

    /**
     * 设置合同表的项目id
     * @param projectId
     * @param contractId
     */
    void updateProjectId(Long projectId, String contractId);

    /**
     * 删除合同表的项目id
     * @param projectIdList
     */
    void deleteProjectId(List<Long> projectIdList);
}
