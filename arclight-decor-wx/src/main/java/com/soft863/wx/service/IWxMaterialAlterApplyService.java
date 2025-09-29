package com.soft863.wx.service;

import com.soft863.wx.domain.WxMaterialAlterApply;

import java.util.List;

/**
 * 项目管理_材料变更申请Service接口
 * 
 * @author soft863
 * @date 2025-04-03
 */
public interface IWxMaterialAlterApplyService 
{
    /**
     * 查询项目管理_材料变更申请
     * 
     * @param id 项目管理_材料变更申请主键
     * @return 项目管理_材料变更申请
     */
    public WxMaterialAlterApply selectWxMaterialAlterApplyById(Long id);

    /**
     * 查询项目管理_材料变更申请列表
     * 
     * @param wxMaterialAlterApply 项目管理_材料变更申请
     * @return 项目管理_材料变更申请集合
     */
    public List<WxMaterialAlterApply> selectWxMaterialAlterApplyList(WxMaterialAlterApply wxMaterialAlterApply);

    /**
     * 新增项目管理_材料变更申请
     * 
     * @param wxMaterialAlterApply 项目管理_材料变更申请
     * @return 结果
     */
    public int insertWxMaterialAlterApply(WxMaterialAlterApply wxMaterialAlterApply);

    /**
     * 修改项目管理_材料变更申请
     * 
     * @param wxMaterialAlterApply 项目管理_材料变更申请
     * @return 结果
     */
    public int updateWxMaterialAlterApply(WxMaterialAlterApply wxMaterialAlterApply);

    /**
     * 批量删除项目管理_材料变更申请
     * 
     * @param ids 需要删除的项目管理_材料变更申请主键集合
     * @return 结果
     */
    public int deleteWxMaterialAlterApplyByIds(Long[] ids);

    /**
     * 删除项目管理_材料变更申请信息
     * 
     * @param id 项目管理_材料变更申请主键
     * @return 结果
     */
    public int deleteWxMaterialAlterApplyById(Long id);
}
