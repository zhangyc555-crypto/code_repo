package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizBuildEffectRecord;
import com.soft863.biz.domain.vo.BizBuildAchievementVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 平台_施工成果记录Mapper接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface BizBuildEffectRecordMapper 
{
    /**
     * 查询平台_施工成果记录
     * 
     * @param id 平台_施工成果记录主键
     * @return 平台_施工成果记录
     */
    public BizBuildEffectRecord selectBizBuildEffectRecordById(Long id);

    /**
     * 查询平台_施工成果记录列表
     * 
     * @param bizBuildEffectRecord 平台_施工成果记录
     * @return 平台_施工成果记录集合
     */
    public List<BizBuildEffectRecord> selectBizBuildEffectRecordList(BizBuildEffectRecord bizBuildEffectRecord);

    /**
     * 新增平台_施工成果记录
     * 
     * @param bizBuildEffectRecord 平台_施工成果记录
     * @return 结果
     */
    public int insertBizBuildEffectRecord(BizBuildEffectRecord bizBuildEffectRecord);

    /**
     * 修改平台_施工成果记录
     * 
     * @param bizBuildEffectRecord 平台_施工成果记录
     * @return 结果
     */
    public int updateBizBuildEffectRecord(BizBuildEffectRecord bizBuildEffectRecord);

    /**
     * 删除平台_施工成果记录
     * 
     * @param id 平台_施工成果记录主键
     * @return 结果
     */
    public int deleteBizBuildEffectRecordById(Long id);

    /**
     * 批量删除平台_施工成果记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBuildEffectRecordByIds(Long[] ids);

    public BizBuildAchievementVO getBuildAchievement(@Param("item") String item, @Param("projectId") Long projectId);
}
