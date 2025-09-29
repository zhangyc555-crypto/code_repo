package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizBuildEvaluateFile;

import java.util.List;

/**
 * 项目管理_施工评价记录详情Mapper接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface BizBuildEvaluateFileMapper 
{
    /**
     * 查询项目管理_施工评价记录详情
     * 
     * @param id 项目管理_施工评价记录详情主键
     * @return 项目管理_施工评价记录详情
     */
    public BizBuildEvaluateFile selectBizBuildEvaluateFileById(Long id);

    /**
     * 查询项目管理_施工评价记录详情列表
     * 
     * @param bizBuildEvaluateFile 项目管理_施工评价记录详情
     * @return 项目管理_施工评价记录详情集合
     */
    public List<BizBuildEvaluateFile> selectBizBuildEvaluateFileList(BizBuildEvaluateFile bizBuildEvaluateFile);

    /**
     * 新增项目管理_施工评价记录详情
     * 
     * @param bizBuildEvaluateFile 项目管理_施工评价记录详情
     * @return 结果
     */
    public int insertBizBuildEvaluateFile(BizBuildEvaluateFile bizBuildEvaluateFile);

    /**
     * 修改项目管理_施工评价记录详情
     * 
     * @param bizBuildEvaluateFile 项目管理_施工评价记录详情
     * @return 结果
     */
    public int updateBizBuildEvaluateFile(BizBuildEvaluateFile bizBuildEvaluateFile);

    /**
     * 删除项目管理_施工评价记录详情
     * 
     * @param id 项目管理_施工评价记录详情主键
     * @return 结果
     */
    public int deleteBizBuildEvaluateFileById(Long id);

    /**
     * 批量删除项目管理_施工评价记录详情
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBuildEvaluateFileByIds(Long[] ids);
}
