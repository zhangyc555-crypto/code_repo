package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxMaterialAlterAudit;
import com.soft863.wx.domain.vo.WxMaterialAlterApplyVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_材料变更审核Mapper接口
 * 
 * @author soft863
 * @date 2025-04-03
 */
public interface WxMaterialAlterAuditMapper 
{
    /**
     * 查询项目管理_材料变更审核
     * 
     * @param id 项目管理_材料变更审核主键
     * @return 项目管理_材料变更审核
     */
    public WxMaterialAlterAudit selectWxMaterialAlterAuditById(Long id);

    /**
     * 查询项目管理_材料变更审核列表
     * 
     * @param wxMaterialAlterAudit 项目管理_材料变更审核
     * @return 项目管理_材料变更审核集合
     */
    public List<WxMaterialAlterAudit> selectWxMaterialAlterAuditList(WxMaterialAlterAudit wxMaterialAlterAudit);

    /**
     * 新增项目管理_材料变更审核
     * 
     * @param wxMaterialAlterAudit 项目管理_材料变更审核
     * @return 结果
     */
    public int insertWxMaterialAlterAudit(WxMaterialAlterAudit wxMaterialAlterAudit);

    /**
     * 修改项目管理_材料变更审核
     * 
     * @param wxMaterialAlterAudit 项目管理_材料变更审核
     * @return 结果
     */
    public int updateWxMaterialAlterAudit(WxMaterialAlterAudit wxMaterialAlterAudit);

    /**
     * 删除项目管理_材料变更审核
     * 
     * @param id 项目管理_材料变更审核主键
     * @return 结果
     */
    public int deleteWxMaterialAlterAuditById(Long id);

    /**
     * 批量删除项目管理_材料变更审核
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxMaterialAlterAuditByIds(Long[] ids);

    /**材料申报审批详情**/
    public WxMaterialAlterApplyVO getAlterDetail(@Param("applyId") Long applyId);
}
