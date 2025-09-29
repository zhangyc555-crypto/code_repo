package com.soft863.biz.service;

import com.soft863.biz.domain.BizOfferRuleRate;

import java.util.List;

/**
 * 平台_智能报价-规则管理Service接口
 * 
 * @author soft863
 * @date 2025-03-24
 */
public interface IBizOfferRuleRateService 
{
    /**
     * 查询平台_智能报价-规则管理
     * 
     * @param id 平台_智能报价-规则管理主键
     * @return 平台_智能报价-规则管理
     */
    public BizOfferRuleRate selectBizOfferRuleRateById(Long id);

    /**
     * 查询平台_智能报价-规则管理列表
     * 
     * @param bizOfferRuleRate 平台_智能报价-规则管理
     * @return 平台_智能报价-规则管理集合
     */
    public BizOfferRuleRate selectBizOfferRuleRateList(BizOfferRuleRate bizOfferRuleRate);

    /**
     * 新增平台_智能报价-规则管理
     * 
     * @param bizOfferRuleRate 平台_智能报价-规则管理
     * @return 结果
     */
    public int insertBizOfferRuleRate(BizOfferRuleRate bizOfferRuleRate);

    /**
     * 修改平台_智能报价-规则管理
     * 
     * @param bizOfferRuleRate 平台_智能报价-规则管理
     * @return 结果
     */
    public int updateBizOfferRuleRate(BizOfferRuleRate bizOfferRuleRate);

    /**
     * 批量删除平台_智能报价-规则管理
     * 
     * @param ids 需要删除的平台_智能报价-规则管理主键集合
     * @return 结果
     */
    public int deleteBizOfferRuleRateByIds(Long[] ids);

    /**
     * 删除平台_智能报价-规则管理信息
     * 
     * @param id 平台_智能报价-规则管理主键
     * @return 结果
     */
    public int deleteBizOfferRuleRateById(Long id);
}
