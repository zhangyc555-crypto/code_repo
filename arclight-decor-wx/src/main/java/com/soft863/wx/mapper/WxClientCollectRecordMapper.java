package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxClientCollectRecord;

import java.util.List;

/**
 * 客户信息_我的收藏Mapper接口
 * 
 * @author soft863
 * @date 2025-04-01
 */
public interface WxClientCollectRecordMapper 
{
    /**
     * 查询客户信息_我的收藏
     * 
     * @param id 客户信息_我的收藏主键
     * @return 客户信息_我的收藏
     */
    public WxClientCollectRecord selectWxClientCollectRecordById(Long id);

    /**
     * 查询客户信息_我的收藏列表
     * 
     * @param wxClientCollectRecord 客户信息_我的收藏
     * @return 客户信息_我的收藏集合
     */
    public List<WxClientCollectRecord> selectWxClientCollectRecordList(WxClientCollectRecord wxClientCollectRecord);

    /**
     * 新增客户信息_我的收藏
     * 
     * @param wxClientCollectRecord 客户信息_我的收藏
     * @return 结果
     */
    public int insertWxClientCollectRecord(WxClientCollectRecord wxClientCollectRecord);

    /**
     * 修改客户信息_我的收藏
     * 
     * @param wxClientCollectRecord 客户信息_我的收藏
     * @return 结果
     */
    public int updateWxClientCollectRecord(WxClientCollectRecord wxClientCollectRecord);

    /**
     * 删除客户信息_我的收藏
     * 
     * @param id 客户信息_我的收藏主键
     * @return 结果
     */
    public int deleteWxClientCollectRecordById(Long id);

    /**
     * 批量删除客户信息_我的收藏
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxClientCollectRecordByIds(Long[] ids);

    /**取消收藏**/
    public int CancelCollect(WxClientCollectRecord wxClientCollectRecord);
}
