package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizOrderOperationRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单操作记录Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-10
 */
public interface BizOrderOperationRecordMapper {
    /**
     * 查询订单操作记录
     *
     * @param id 订单操作记录主键
     * @return 订单操作记录
     */
    public BizOrderOperationRecord selectBizOrderOperationRecordById(Long id);

    /**
     * 查询订单操作记录列表
     *
     * @param bizOrderOperationRecord 订单操作记录
     * @return 订单操作记录集合
     */
    public List<BizOrderOperationRecord> selectBizOrderOperationRecordList(BizOrderOperationRecord bizOrderOperationRecord);

    public List<BizOrderOperationRecord> selectListByOrderNo(@Param("orderNo") String orderNo);

    /**
     * 新增订单操作记录
     *
     * @param bizOrderOperationRecord 订单操作记录
     * @return 结果
     */
    public int insertBizOrderOperationRecord(BizOrderOperationRecord bizOrderOperationRecord);

    /**
     * 修改订单操作记录
     *
     * @param bizOrderOperationRecord 订单操作记录
     * @return 结果
     */
    public int updateBizOrderOperationRecord(BizOrderOperationRecord bizOrderOperationRecord);

    /**
     * 删除订单操作记录
     *
     * @param id 订单操作记录主键
     * @return 结果
     */
    public int deleteBizOrderOperationRecordById(Long id);

    /**
     * 批量删除订单操作记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizOrderOperationRecordByIds(Long[] ids);
}
