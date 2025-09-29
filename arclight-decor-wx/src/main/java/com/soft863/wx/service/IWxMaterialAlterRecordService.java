package com.soft863.wx.service;

import com.soft863.common.core.domain.entity.WxMaterialAlterRecord;

import java.util.List;

/**
 * 项目管理_材料变更记录Service接口
 * 
 * @author soft863
 * @date 2025-04-03
 */
public interface IWxMaterialAlterRecordService 
{
    /**
     * 查询项目管理_材料变更记录
     * 
     * @param id 项目管理_材料变更记录主键
     * @return 项目管理_材料变更记录
     */
    public WxMaterialAlterRecord selectWxMaterialAlterRecordById(Long id);

    /**
     * 查询项目管理_材料变更记录列表
     * 
     * @param wxMaterialAlterRecord 项目管理_材料变更记录
     * @return 项目管理_材料变更记录集合
     */
    public List<WxMaterialAlterRecord> selectWxMaterialAlterRecordList(WxMaterialAlterRecord wxMaterialAlterRecord);

    /**
     * 新增项目管理_材料变更记录
     * 
     * @param wxMaterialAlterRecord 项目管理_材料变更记录
     * @return 结果
     */
    public int insertWxMaterialAlterRecord(WxMaterialAlterRecord wxMaterialAlterRecord);

    /**
     * 修改项目管理_材料变更记录
     * 
     * @param wxMaterialAlterRecord 项目管理_材料变更记录
     * @return 结果
     */
    public int updateWxMaterialAlterRecord(WxMaterialAlterRecord wxMaterialAlterRecord);

    /**
     * 批量删除项目管理_材料变更记录
     * 
     * @param ids 需要删除的项目管理_材料变更记录主键集合
     * @return 结果
     */
    public int deleteWxMaterialAlterRecordByIds(Long[] ids);

    /**
     * 删除项目管理_材料变更记录信息
     * 
     * @param id 项目管理_材料变更记录主键
     * @return 结果
     */
    public int deleteWxMaterialAlterRecordById(Long id);
}
