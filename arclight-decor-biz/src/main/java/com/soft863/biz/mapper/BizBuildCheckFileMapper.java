package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizBuildCheckFile;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_验收记录（附件）Mapper接口
 * 
 * @author soft863
 * @date 2025-04-07
 */
public interface BizBuildCheckFileMapper 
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
     * 删除项目管理_验收记录（附件）
     * 
     * @param id 项目管理_验收记录（附件）主键
     * @return 结果
     */
    public int deleteBizBuildCheckFileById(Long id);

    /**
     * 批量删除项目管理_验收记录（附件）
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBuildCheckFileByIds(Long[] ids);

    public List<BizBuildCheckFile> getCheckFileList(@Param("checkId") Long checkId);
}
