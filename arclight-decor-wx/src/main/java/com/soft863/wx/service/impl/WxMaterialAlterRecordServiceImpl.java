package com.soft863.wx.service.impl;

import java.util.List;

import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.common.core.domain.entity.WxMaterialAlterRecord;
import com.soft863.wx.mapper.WxMaterialAlterRecordMapper;
import com.soft863.wx.service.IWxMaterialAlterRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 项目管理_材料变更记录Service业务层处理
 *
 * @author soft863
 * @date 2025-04-03
 */
@Service
public class WxMaterialAlterRecordServiceImpl implements IWxMaterialAlterRecordService
{
    @Autowired
    private WxMaterialAlterRecordMapper wxMaterialAlterRecordMapper;

    /**
     * 查询项目管理_材料变更记录
     *
     * @param id 项目管理_材料变更记录主键
     * @return 项目管理_材料变更记录
     */
    @Override
    public WxMaterialAlterRecord selectWxMaterialAlterRecordById(Long id)
    {
        return wxMaterialAlterRecordMapper.selectWxMaterialAlterRecordById(id);
    }

    /**
     * 查询项目管理_材料变更记录列表
     *
     * @param wxMaterialAlterRecord 项目管理_材料变更记录
     * @return 项目管理_材料变更记录
     */
    @Override
    public List<WxMaterialAlterRecord> selectWxMaterialAlterRecordList(WxMaterialAlterRecord wxMaterialAlterRecord)
    {
        return wxMaterialAlterRecordMapper.selectWxMaterialAlterRecordList(wxMaterialAlterRecord);
    }

    /**
     * 新增项目管理_材料变更记录
     *
     * @param wxMaterialAlterRecord 项目管理_材料变更记录
     * @return 结果
     */
    @Override
    public int insertWxMaterialAlterRecord(WxMaterialAlterRecord wxMaterialAlterRecord)
    {
        EntityUtils.setCreate(wxMaterialAlterRecord);
        return wxMaterialAlterRecordMapper.insertWxMaterialAlterRecord(wxMaterialAlterRecord);
    }

    /**
     * 修改项目管理_材料变更记录
     *
     * @param wxMaterialAlterRecord 项目管理_材料变更记录
     * @return 结果
     */
    @Override
    public int updateWxMaterialAlterRecord(WxMaterialAlterRecord wxMaterialAlterRecord)
    {
        EntityUtils.setUpdate(wxMaterialAlterRecord);
        return wxMaterialAlterRecordMapper.updateWxMaterialAlterRecord(wxMaterialAlterRecord);
    }

    /**
     * 批量删除项目管理_材料变更记录
     *
     * @param ids 需要删除的项目管理_材料变更记录主键
     * @return 结果
     */
    @Override
    public int deleteWxMaterialAlterRecordByIds(Long[] ids)
    {
        return wxMaterialAlterRecordMapper.deleteWxMaterialAlterRecordByIds(ids);
    }

    /**
     * 删除项目管理_材料变更记录信息
     *
     * @param id 项目管理_材料变更记录主键
     * @return 结果
     */
    @Override
    public int deleteWxMaterialAlterRecordById(Long id)
    {
        return wxMaterialAlterRecordMapper.deleteWxMaterialAlterRecordById(id);
    }
}
