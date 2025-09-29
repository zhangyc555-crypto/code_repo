package com.soft863.biz.service;

import com.soft863.biz.domain.BizOfferRuleRoughDetail;

import java.util.List;

/**
 * 平台_智能报价-规则管理_粗报价详细设置Service接口
 * 
 * @author soft863
 * @date 2025-03-24
 */
public interface IBizOfferRuleRoughDetailService 
{
    /**
     * 查询平台_智能报价-规则管理_粗报价详细设置
     * 
     * @param id 平台_智能报价-规则管理_粗报价详细设置主键
     * @return 平台_智能报价-规则管理_粗报价详细设置
     */
    public BizOfferRuleRoughDetail selectBizOfferRuleRoughDetailById(Long id);

    /**
     * 查询平台_智能报价-规则管理_粗报价详细设置列表
     * 
     * @param bizOfferRuleRoughDetail 平台_智能报价-规则管理_粗报价详细设置
     * @return 平台_智能报价-规则管理_粗报价详细设置集合
     */
    public List<BizOfferRuleRoughDetail> selectBizOfferRuleRoughDetailList(BizOfferRuleRoughDetail bizOfferRuleRoughDetail);

    /**
     * 新增平台_智能报价-规则管理_粗报价详细设置
     * 
     * @param bizOfferRuleRoughDetail 平台_智能报价-规则管理_粗报价详细设置
     * @return 结果
     */
    public int insertBizOfferRuleRoughDetail(BizOfferRuleRoughDetail bizOfferRuleRoughDetail);

    /**
     * 修改平台_智能报价-规则管理_粗报价详细设置
     * 
     * @param bizOfferRuleRoughDetail 平台_智能报价-规则管理_粗报价详细设置
     * @return 结果
     */
    public int updateBizOfferRuleRoughDetail(BizOfferRuleRoughDetail bizOfferRuleRoughDetail);

    /**
     * 批量删除平台_智能报价-规则管理_粗报价详细设置
     * 
     * @param ids 需要删除的平台_智能报价-规则管理_粗报价详细设置主键集合
     * @return 结果
     */
    public int deleteBizOfferRuleRoughDetailByIds(Long[] ids);

    /**
     * 删除平台_智能报价-规则管理_粗报价详细设置信息
     * 
     * @param id 平台_智能报价-规则管理_粗报价详细设置主键
     * @return 结果
     */
    public int deleteBizOfferRuleRoughDetailById(Long id);
}
