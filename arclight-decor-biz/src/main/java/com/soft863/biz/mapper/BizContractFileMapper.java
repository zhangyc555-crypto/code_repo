package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizContractFile;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 平台-合同附件Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-24
 */
public interface BizContractFileMapper
{
    /**
     * 查询平台-合同附件
     *
     * @param id 平台-合同附件主键
     * @return 平台-合同附件
     */
    public BizContractFile selectBizContractFileById(Long id);

    public List<BizContractFile> selectBizContractFileByContractIdList(@Param("contractIdList") List<Long> contractIdList);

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
     * 删除平台-合同附件
     *
     * @param id 平台-合同附件主键
     * @return 结果
     */
    public int deleteBizContractFileById(Long id);

    /**
     * 根据合同id删除
     * @param contractId
     * @return
     */
    public int deleteBizContractFileByContractId(@Param("contractId") Long contractId);


    public int deleteBizContractFileByContractIdList(@Param("contractIdList") Long[] contractIdList);

    /**
     * 批量删除平台-合同附件
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizContractFileByIds(Long[] ids);
}
