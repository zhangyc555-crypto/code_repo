package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizBuildRecord;
import com.soft863.biz.domain.vo.BizBuildRecordDateVO;
import com.soft863.biz.domain.vo.BizBuildRecordVO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 平台_施工记录Mapper接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface BizBuildRecordMapper 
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
     * 删除平台_施工记录
     * 
     * @param id 平台_施工记录主键
     * @return 结果
     */
    public int deleteBizBuildRecordById(Long id);

    /**
     * 批量删除平台_施工记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBuildRecordByIds(Long[] ids);

    public BizBuildRecordVO getWorkBuildRecord(@Param("projectId") Long projectId, @Param("item") String item);

    public List<BizBuildRecordDateVO> getWorkBuildDate(@Param("projectId") Long projectId, @Param("type") String type);

    public List<BizBuildRecord> getWorkBuildRecordList(@Param("projectId") Long projectId, @Param("type") String type,@Param("createTime") Date createTime);

    /**获取施工人员**/
    public List<String> getWorker(@Param("projectId") Long projectId, @Param("item") String item);
}
