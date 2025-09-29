package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizBuildCheckFile;
import com.soft863.biz.mapper.BizBuildCheckFileMapper;
import com.soft863.biz.service.IBizBuildCheckFileService;
import com.soft863.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 项目管理_验收记录（附件）Service业务层处理
 *
 * @author soft863
 * @date 2025-04-07
 */
@Service
public class BizBuildCheckFileServiceImpl implements IBizBuildCheckFileService
{
    @Autowired
    private BizBuildCheckFileMapper bizBuildCheckFileMapper;

    /**
     * 查询项目管理_验收记录（附件）
     *
     * @param id 项目管理_验收记录（附件）主键
     * @return 项目管理_验收记录（附件）
     */
    @Override
    public BizBuildCheckFile selectBizBuildCheckFileById(Long id)
    {
        return bizBuildCheckFileMapper.selectBizBuildCheckFileById(id);
    }

    /**
     * 查询项目管理_验收记录（附件）列表
     *
     * @param bizBuildCheckFile 项目管理_验收记录（附件）
     * @return 项目管理_验收记录（附件）
     */
    @Override
    public List<BizBuildCheckFile> selectBizBuildCheckFileList(BizBuildCheckFile bizBuildCheckFile)
    {
        return bizBuildCheckFileMapper.selectBizBuildCheckFileList(bizBuildCheckFile);
    }

    /**
     * 新增项目管理_验收记录（附件）
     *
     * @param bizBuildCheckFile 项目管理_验收记录（附件）
     * @return 结果
     */
    @Override
    public int insertBizBuildCheckFile(BizBuildCheckFile bizBuildCheckFile)
    {
        bizBuildCheckFile.setCreateTime(DateUtils.getNowDate());
        return bizBuildCheckFileMapper.insertBizBuildCheckFile(bizBuildCheckFile);
    }

    /**
     * 修改项目管理_验收记录（附件）
     *
     * @param bizBuildCheckFile 项目管理_验收记录（附件）
     * @return 结果
     */
    @Override
    public int updateBizBuildCheckFile(BizBuildCheckFile bizBuildCheckFile)
    {
        bizBuildCheckFile.setUpdateTime(DateUtils.getNowDate());
        return bizBuildCheckFileMapper.updateBizBuildCheckFile(bizBuildCheckFile);
    }

    /**
     * 批量删除项目管理_验收记录（附件）
     *
     * @param ids 需要删除的项目管理_验收记录（附件）主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildCheckFileByIds(Long[] ids)
    {
        return bizBuildCheckFileMapper.deleteBizBuildCheckFileByIds(ids);
    }

    /**
     * 删除项目管理_验收记录（附件）信息
     *
     * @param id 项目管理_验收记录（附件）主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildCheckFileById(Long id)
    {
        return bizBuildCheckFileMapper.deleteBizBuildCheckFileById(id);
    }
}
