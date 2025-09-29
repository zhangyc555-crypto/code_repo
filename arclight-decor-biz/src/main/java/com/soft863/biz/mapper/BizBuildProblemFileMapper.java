package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizBuildProblemFile;

import java.util.List;

/**
 * 平台项目关联_问题反馈、管家确认文件Mapper接口
 * 
 * @author soft863
 * @date 2025-04-07
 */
public interface BizBuildProblemFileMapper 
{
    /**
     * 查询平台项目关联_问题反馈、管家确认文件
     * 
     * @param id 平台项目关联_问题反馈、管家确认文件主键
     * @return 平台项目关联_问题反馈、管家确认文件
     */
    public BizBuildProblemFile selectBizBuildProblemFileById(Long id);

    /**
     * 查询平台项目关联_问题反馈、管家确认文件列表
     * 
     * @param bizBuildProblemFile 平台项目关联_问题反馈、管家确认文件
     * @return 平台项目关联_问题反馈、管家确认文件集合
     */
    public List<BizBuildProblemFile> selectBizBuildProblemFileList(BizBuildProblemFile bizBuildProblemFile);

    /**
     * 新增平台项目关联_问题反馈、管家确认文件
     * 
     * @param bizBuildProblemFile 平台项目关联_问题反馈、管家确认文件
     * @return 结果
     */
    public int insertBizBuildProblemFile(BizBuildProblemFile bizBuildProblemFile);

    /**
     * 修改平台项目关联_问题反馈、管家确认文件
     * 
     * @param bizBuildProblemFile 平台项目关联_问题反馈、管家确认文件
     * @return 结果
     */
    public int updateBizBuildProblemFile(BizBuildProblemFile bizBuildProblemFile);

    /**
     * 删除平台项目关联_问题反馈、管家确认文件
     * 
     * @param id 平台项目关联_问题反馈、管家确认文件主键
     * @return 结果
     */
    public int deleteBizBuildProblemFileById(Long id);

    /**
     * 批量删除平台项目关联_问题反馈、管家确认文件
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBuildProblemFileByIds(Long[] ids);
}
