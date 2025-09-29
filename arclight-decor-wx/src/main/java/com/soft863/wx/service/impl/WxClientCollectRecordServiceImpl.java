package com.soft863.wx.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxClientCollectRecord;
import com.soft863.wx.mapper.WxClientCollectRecordMapper;
import com.soft863.wx.service.IWxClientCollectRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 客户信息_我的收藏Service业务层处理
 *
 * @author soft863
 * @date 2025-04-01
 */
@Service
public class WxClientCollectRecordServiceImpl implements IWxClientCollectRecordService
{
    @Autowired
    private WxClientCollectRecordMapper wxClientCollectRecordMapper;

    /**
     * 查询客户信息_我的收藏
     *
     * @param id 客户信息_我的收藏主键
     * @return 客户信息_我的收藏
     */
    @Override
    public WxClientCollectRecord selectWxClientCollectRecordById(Long id)
    {
        return wxClientCollectRecordMapper.selectWxClientCollectRecordById(id);
    }

    /**
     * 查询客户信息_我的收藏列表
     *
     * @param wxClientCollectRecord 客户信息_我的收藏
     * @return 客户信息_我的收藏
     */
    @Override
    public List<WxClientCollectRecord> selectWxClientCollectRecordList(WxClientCollectRecord wxClientCollectRecord)
    {
        return wxClientCollectRecordMapper.selectWxClientCollectRecordList(wxClientCollectRecord);
    }

    /**
     * 新增客户信息_我的收藏
     *
     * @param wxClientCollectRecord 客户信息_我的收藏
     * @return 结果
     */
    @Override
    public int insertWxClientCollectRecord(WxClientCollectRecord wxClientCollectRecord)
    {
        EntityUtils.setCreate(wxClientCollectRecord);
        return wxClientCollectRecordMapper.insertWxClientCollectRecord(wxClientCollectRecord);
    }

    /**
     * 修改客户信息_我的收藏
     *
     * @param wxClientCollectRecord 客户信息_我的收藏
     * @return 结果
     */
    @Override
    public int updateWxClientCollectRecord(WxClientCollectRecord wxClientCollectRecord)
    {
        EntityUtils.setUpdate(wxClientCollectRecord);
        return wxClientCollectRecordMapper.updateWxClientCollectRecord(wxClientCollectRecord);
    }

    /**
     * 批量删除客户信息_我的收藏
     *
     * @param ids 需要删除的客户信息_我的收藏主键
     * @return 结果
     */
    @Override
    public int deleteWxClientCollectRecordByIds(Long[] ids)
    {
        return wxClientCollectRecordMapper.deleteWxClientCollectRecordByIds(ids);
    }

    /**
     * 删除客户信息_我的收藏信息
     *
     * @param id 客户信息_我的收藏主键
     * @return 结果
     */
    @Override
    public int deleteWxClientCollectRecordById(Long id)
    {
        return wxClientCollectRecordMapper.deleteWxClientCollectRecordById(id);
    }

    /**取消收藏**/
    @Override
    public int CancelCollect(WxClientCollectRecord wxClientCollectRecord){
        EntityUtils.setUpdate(wxClientCollectRecord);
        return wxClientCollectRecordMapper.CancelCollect(wxClientCollectRecord);
    }
}
