package com.soft863.biz.service;

import com.soft863.biz.domain.BizOfferRuleRough;

import java.util.List;

/**
 * 平台_智能报价-规则管理_粗报价设置Service接口
 * 
 * @author soft863
 * @date 2025-03-24
 */
public interface IBizOfferRuleRoughService 
{
    /**
     * 查询平台_智能报价-规则管理_粗报价设置
     * 
     * @param id 平台_智能报价-规则管理_粗报价设置主键
     * @return 平台_智能报价-规则管理_粗报价设置
     */
    public BizOfferRuleRough selectBizOfferRuleRoughById(Long id);

    /**
     * 查询平台_智能报价-规则管理_粗报价设置列表
     * 
     * @param bizOfferRuleRough 平台_智能报价-规则管理_粗报价设置
     * @return 平台_智能报价-规则管理_粗报价设置集合
     */
    public List<BizOfferRuleRough> selectBizOfferRuleRoughList(BizOfferRuleRough bizOfferRuleRough);

    /**
     * 新增平台_智能报价-规则管理_粗报价设置
     * 
     * @param bizOfferRuleRough 平台_智能报价-规则管理_粗报价设置
     * @return 结果
     */
    public int insertBizOfferRuleRough(BizOfferRuleRough bizOfferRuleRough);

    /**
     * 修改平台_智能报价-规则管理_粗报价设置
     * 
     * @param bizOfferRuleRough 平台_智能报价-规则管理_粗报价设置
     * @return 结果
     */
    public int updateBizOfferRuleRough(BizOfferRuleRough bizOfferRuleRough);

    /**
     * 批量删除平台_智能报价-规则管理_粗报价设置
     * 
     * @param ids 需要删除的平台_智能报价-规则管理_粗报价设置主键集合
     * @return 结果
     */
    public int deleteBizOfferRuleRoughByIds(Long[] ids);

    /**
     * 删除平台_智能报价-规则管理_粗报价设置信息
     * 
     * @param id 平台_智能报价-规则管理_粗报价设置主键
     * @return 结果
     */
    public int deleteBizOfferRuleRoughById(Long id);
}
