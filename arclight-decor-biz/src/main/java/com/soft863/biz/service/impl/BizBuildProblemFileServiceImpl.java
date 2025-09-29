package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.project.BizBuildProblemFile;
import com.soft863.biz.mapper.BizBuildProblemFileMapper;
import com.soft863.biz.service.IBizBuildProblemFileService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 平台项目关联_问题反馈、管家确认文件Service业务层处理
 *
 * @author soft863
 * @date 2025-04-07
 */
@Service
public class BizBuildProblemFileServiceImpl implements IBizBuildProblemFileService
{
    @Autowired
    private BizBuildProblemFileMapper bizBuildProblemFileMapper;

    /**
     * 查询平台项目关联_问题反馈、管家确认文件
     *
     * @param id 平台项目关联_问题反馈、管家确认文件主键
     * @return 平台项目关联_问题反馈、管家确认文件
     */
    @Override
    public BizBuildProblemFile selectBizBuildProblemFileById(Long id)
    {
        return bizBuildProblemFileMapper.selectBizBuildProblemFileById(id);
    }

    /**
     * 查询平台项目关联_问题反馈、管家确认文件列表
     *
     * @param bizBuildProblemFile 平台项目关联_问题反馈、管家确认文件
     * @return 平台项目关联_问题反馈、管家确认文件
     */
    @Override
    public List<BizBuildProblemFile> selectBizBuildProblemFileList(BizBuildProblemFile bizBuildProblemFile)
    {
        return bizBuildProblemFileMapper.selectBizBuildProblemFileList(bizBuildProblemFile);
    }

    /**
     * 新增平台项目关联_问题反馈、管家确认文件
     *
     * @param bizBuildProblemFile 平台项目关联_问题反馈、管家确认文件
     * @return 结果
     */
    @Override
    public int insertBizBuildProblemFile(BizBuildProblemFile bizBuildProblemFile)
    {
        EntityUtils.setCreate(bizBuildProblemFile);
        return bizBuildProblemFileMapper.insertBizBuildProblemFile(bizBuildProblemFile);
    }

    /**
     * 修改平台项目关联_问题反馈、管家确认文件
     *
     * @param bizBuildProblemFile 平台项目关联_问题反馈、管家确认文件
     * @return 结果
     */
    @Override
    public int updateBizBuildProblemFile(BizBuildProblemFile bizBuildProblemFile)
    {
        EntityUtils.setUpdate(bizBuildProblemFile);
        return bizBuildProblemFileMapper.updateBizBuildProblemFile(bizBuildProblemFile);
    }

    /**
     * 批量删除平台项目关联_问题反馈、管家确认文件
     *
     * @param ids 需要删除的平台项目关联_问题反馈、管家确认文件主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildProblemFileByIds(Long[] ids)
    {
        return bizBuildProblemFileMapper.deleteBizBuildProblemFileByIds(ids);
    }

    /**
     * 删除平台项目关联_问题反馈、管家确认文件信息
     *
     * @param id 平台项目关联_问题反馈、管家确认文件主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildProblemFileById(Long id)
    {
        return bizBuildProblemFileMapper.deleteBizBuildProblemFileById(id);
    }
}
