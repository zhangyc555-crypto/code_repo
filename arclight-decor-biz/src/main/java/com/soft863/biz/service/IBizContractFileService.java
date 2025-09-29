package com.soft863.biz.service;

import java.util.List;
import com.soft863.biz.domain.BizContractFile;

/**
 * 平台-合同附件Service接口
 *
 * @author tianyakun
 * @date 2025-03-24
 */
public interface IBizContractFileService
{
    /**
     * 查询平台-合同附件
     *
     * @param id 平台-合同附件主键
     * @return 平台-合同附件
     */
    public BizContractFile selectBizContractFileById(Long id);

    /**
     * 查询平台-合同附件列表
     *
     * @param bizContractFile 平台-合同附件
     * @return 平台-合同附件集合
     */
    public List<BizContractFile> selectBizContractFileList(BizContractFile bizContractFile);

    /**
     * 新增平台-合同附件
     *
     * @param bizContractFile 平台-合同附件
     * @return 结果
     */
    public int insertBizContractFile(BizContractFile bizContractFile);

    /**
     * 修改平台-合同附件
     *
     * @param bizContractFile 平台-合同附件
     * @return 结果
     */
    public int updateBizContractFile(BizContractFile bizContractFile);

    /**
     * 批量删除平台-合同附件
     *
     * @param ids 需要删除的平台-合同附件主键集合
     * @return 结果
     */
    public int deleteBizContractFileByIds(Long[] ids);

    /**
     * 删除平台-合同附件信息
     *
     * @param id 平台-合同附件主键
     * @return 结果
     */
    public int deleteBizContractFileById(Long id);
}
