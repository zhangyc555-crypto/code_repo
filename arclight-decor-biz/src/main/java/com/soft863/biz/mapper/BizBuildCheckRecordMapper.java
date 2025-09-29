package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizBuildCheckRecord;
import com.soft863.biz.domain.vo.BizBuildCheckVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_验收记录Mapper接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface BizBuildCheckRecordMapper 
{
    /**
     * 查询项目管理_验收记录
     * 
     * @param id 项目管理_验收记录主键
     * @return 项目管理_验收记录
     */
    public BizBuildCheckRecord selectBizBuildCheckRecordById(Long id);

    /**
     * 查询项目管理_验收记录列表
     * 
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 项目管理_验收记录集合
     */
    public List<BizBuildCheckRecord> selectBizBuildCheckRecordList(BizBuildCheckRecord bizBuildCheckRecord);

    /**
     * 新增项目管理_验收记录
     * 
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 结果
     */
    public int insertBizBuildCheckRecord(BizBuildCheckRecord bizBuildCheckRecord);

    /**
     * 修改项目管理_验收记录
     * 
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 结果
     */
    public int updateBizBuildCheckRecord(BizBuildCheckRecord bizBuildCheckRecord);

    /**
     * 删除项目管理_验收记录
     * 
     * @param id 项目管理_验收记录主键
     * @return 结果
     */
    public int deleteBizBuildCheckRecordById(Long id);

    /**
     * 批量删除项目管理_验收记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBuildCheckRecordByIds(Long[] ids);

    /**工期**/
    public BizBuildCheckVO getBuildCheckInfo(@Param("projectId") Long projectId, @Param("item") String item);

    public List<BizBuildCheckRecord> getBuildCheckRecordList(@Param("projectId") Long projectId, @Param("type") String type);

    public List<BizBuildCheckRecord> getCheckInfoStatus(@Param("projectId") Long projectId,@Param("type") String type);
}
