package com.soft863.wx.mapper;

import com.soft863.common.core.domain.entity.WxMaterialAlterRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_材料变更记录Mapper接口
 * 
 * @author soft863
 * @date 2025-04-03
 */
public interface WxMaterialAlterRecordMapper 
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
     * 删除项目管理_材料变更记录
     * 
     * @param id 项目管理_材料变更记录主键
     * @return 结果
     */
    public int deleteWxMaterialAlterRecordById(Long id);

    /**
     * 批量删除项目管理_材料变更记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxMaterialAlterRecordByIds(Long[] ids);

    public List<WxMaterialAlterRecord> getMaterialList(@Param("alterId") Long alterId,@Param("type") String type);

}
