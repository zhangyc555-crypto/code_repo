package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizBuildRecord;
import com.soft863.biz.domain.vo.BizBuildRecordVO;

import java.util.List;

/**
 * 平台_施工记录Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizBuildRecordService 
{
    /**
     * 查询平台_施工记录
     * 
     * @param id 平台_施工记录主键
     * @return 平台_施工记录
     */
    public BizBuildRecord selectBizBuildRecordById(Long id);

    /**
     * 查询平台_施工记录列表
     * 
     * @param bizBuildRecord 平台_施工记录
     * @return 平台_施工记录集合
     */
    public List<BizBuildRecord> selectBizBuildRecordList(BizBuildRecord bizBuildRecord);

    /**
     * 新增平台_施工记录
     * 
     * @param bizBuildRecord 平台_施工记录
     * @return 结果
     */
    public int insertBizBuildRecord(BizBuildRecord bizBuildRecord);

    /**
     * 修改平台_施工记录
     * 
     * @param bizBuildRecord 平台_施工记录
     * @return 结果
     */
    public int updateBizBuildRecord(BizBuildRecord bizBuildRecord);

    /**
     * 批量删除平台_施工记录
     * 
     * @param ids 需要删除的平台_施工记录主键集合
     * @return 结果
     */
    public int deleteBizBuildRecordByIds(Long[] ids);

    /**
     * 删除平台_施工记录信息
     * 
     * @param id 平台_施工记录主键
     * @return 结果
     */
    public int deleteBizBuildRecordById(Long id);

    public BizBuildRecordVO getWorkBuildRecord(Long projectId, String type);
}
