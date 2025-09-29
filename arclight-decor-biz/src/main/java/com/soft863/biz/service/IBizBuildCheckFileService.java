package com.soft863.biz.service;

import com.soft863.biz.domain.BizBuildCheckFile;

import java.util.List;

/**
 * 项目管理_验收记录（附件）Service接口
 * 
 * @author soft863
 * @date 2025-04-07
 */
public interface IBizBuildCheckFileService 
{
    /**
     * 查询项目管理_验收记录（附件）
     * 
     * @param id 项目管理_验收记录（附件）主键
     * @return 项目管理_验收记录（附件）
     */
    public BizBuildCheckFile selectBizBuildCheckFileById(Long id);

    /**
     * 查询项目管理_验收记录（附件）列表
     * 
     * @param bizBuildCheckFile 项目管理_验收记录（附件）
     * @return 项目管理_验收记录（附件）集合
     */
    public List<BizBuildCheckFile> selectBizBuildCheckFileList(BizBuildCheckFile bizBuildCheckFile);

    /**
     * 新增项目管理_验收记录（附件）
     * 
     * @param bizBuildCheckFile 项目管理_验收记录（附件）
     * @return 结果
     */
    public int insertBizBuildCheckFile(BizBuildCheckFile bizBuildCheckFile);

    /**
     * 修改项目管理_验收记录（附件）
     * 
     * @param bizBuildCheckFile 项目管理_验收记录（附件）
     * @return 结果
     */
    public int updateBizBuildCheckFile(BizBuildCheckFile bizBuildCheckFile);

    /**
     * 批量删除项目管理_验收记录（附件）
     * 
     * @param ids 需要删除的项目管理_验收记录（附件）主键集合
     * @return 结果
     */
    public int deleteBizBuildCheckFileByIds(Long[] ids);

    /**
     * 删除项目管理_验收记录（附件）信息
     * 
     * @param id 项目管理_验收记录（附件）主键
     * @return 结果
     */
    public int deleteBizBuildCheckFileById(Long id);
}
