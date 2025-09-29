package com.soft863.biz.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft863.biz.mapper.BizBuildEvaluateFileMapper;
import com.soft863.biz.domain.project.BizBuildEvaluateFile;
import com.soft863.biz.service.IBizBuildEvaluateFileService;

/**
 * 项目管理_施工评价记录详情Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildEvaluateFileServiceImpl implements IBizBuildEvaluateFileService
{
    @Autowired
    private BizBuildEvaluateFileMapper bizBuildEvaluateFileMapper;

    /**
     * 查询项目管理_施工评价记录详情
     *
     * @param id 项目管理_施工评价记录详情主键
     * @return 项目管理_施工评价记录详情
     */
    @Override
    public BizBuildEvaluateFile selectBizBuildEvaluateFileById(Long id)
    {
        return bizBuildEvaluateFileMapper.selectBizBuildEvaluateFileById(id);
    }

    /**
     * 查询项目管理_施工评价记录详情列表
     *
     * @param bizBuildEvaluateFile 项目管理_施工评价记录详情
     * @return 项目管理_施工评价记录详情
     */
    @Override
    public List<BizBuildEvaluateFile> selectBizBuildEvaluateFileList(BizBuildEvaluateFile bizBuildEvaluateFile)
    {
        return bizBuildEvaluateFileMapper.selectBizBuildEvaluateFileList(bizBuildEvaluateFile);
    }

    /**
     * 新增项目管理_施工评价记录详情
     *
     * @param bizBuildEvaluateFile 项目管理_施工评价记录详情
     * @return 结果
     */
    @Override
    public int insertBizBuildEvaluateFile(BizBuildEvaluateFile bizBuildEvaluateFile)
    {
        EntityUtils.setCreate(bizBuildEvaluateFile);
        return bizBuildEvaluateFileMapper.insertBizBuildEvaluateFile(bizBuildEvaluateFile);
    }

    /**
     * 修改项目管理_施工评价记录详情
     *
     * @param bizBuildEvaluateFile 项目管理_施工评价记录详情
     * @return 结果
     */
    @Override
    public int updateBizBuildEvaluateFile(BizBuildEvaluateFile bizBuildEvaluateFile)
    {
        EntityUtils.setUpdate(bizBuildEvaluateFile);
        return bizBuildEvaluateFileMapper.updateBizBuildEvaluateFile(bizBuildEvaluateFile);
    }

    /**
     * 批量删除项目管理_施工评价记录详情
     *
     * @param ids 需要删除的项目管理_施工评价记录详情主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildEvaluateFileByIds(Long[] ids)
    {
        return bizBuildEvaluateFileMapper.deleteBizBuildEvaluateFileByIds(ids);
    }

    /**
     * 删除项目管理_施工评价记录详情信息
     *
     * @param id 项目管理_施工评价记录详情主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildEvaluateFileById(Long id)
    {
        return bizBuildEvaluateFileMapper.deleteBizBuildEvaluateFileById(id);
    }
}
