package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizOfferRuleRoughDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 平台_智能报价-规则管理_粗报价详细设置Mapper接口
 * 
 * @author soft863
 * @date 2025-03-24
 */
public interface BizOfferRuleRoughDetailMapper 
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
     * 删除平台_智能报价-规则管理_粗报价详细设置
     * 
     * @param id 平台_智能报价-规则管理_粗报价详细设置主键
     * @return 结果
     */
    public int deleteBizOfferRuleRoughDetailById(Long id);

    public int deleteRoughDetail(@Param("roughId") Long roughId,@Param("houseType") String houseType);

    /**
     * 批量删除平台_智能报价-规则管理_粗报价详细设置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizOfferRuleRoughDetailByIds(Long[] ids);

    public List<BizOfferRuleRoughDetail> getRoughDetail(@Param("houseType") String houseType,@Param("roughId") Long roughId);
}
