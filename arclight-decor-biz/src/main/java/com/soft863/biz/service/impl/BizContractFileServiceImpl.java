package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizContractFile;
import com.soft863.biz.mapper.BizContractFileMapper;
import com.soft863.biz.service.IBizContractFileService;
import com.soft863.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 平台-合同附件Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-24
 */
@Service
public class BizContractFileServiceImpl implements IBizContractFileService
{
    @Autowired
    private BizContractFileMapper bizContractFileMapper;

    /**
     * 查询平台-合同附件
     *
     * @param id 平台-合同附件主键
     * @return 平台-合同附件
     */
    @Override
    public BizContractFile selectBizContractFileById(Long id)
    {
        return bizContractFileMapper.selectBizContractFileById(id);
    }

    /**
     * 查询平台-合同附件列表
     *
     * @param bizContractFile 平台-合同附件
     * @return 平台-合同附件
     */
    @Override
    public List<BizContractFile> selectBizContractFileList(BizContractFile bizContractFile)
    {
        return bizContractFileMapper.selectBizContractFileList(bizContractFile);
    }

    /**
     * 新增平台-合同附件
     *
     * @param bizContractFile 平台-合同附件
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizContractFile(BizContractFile bizContractFile)
    {
        bizContractFile.setCreateTime(DateUtils.getNowDate());
        return bizContractFileMapper.insertBizContractFile(bizContractFile);
    }

    /**
     * 修改平台-合同附件
     *
     * @param bizContractFile 平台-合同附件
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizContractFile(BizContractFile bizContractFile)
    {
        bizContractFile.setUpdateTime(DateUtils.getNowDate());
        return bizContractFileMapper.updateBizContractFile(bizContractFile);
    }

    /**
     * 批量删除平台-合同附件
     *
     * @param ids 需要删除的平台-合同附件主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizContractFileByIds(Long[] ids)
    {
        return bizContractFileMapper.deleteBizContractFileByIds(ids);
    }

    /**
     * 删除平台-合同附件信息
     *
     * @param id 平台-合同附件主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizContractFileById(Long id)
    {
        return bizContractFileMapper.deleteBizContractFileById(id);
    }
}
