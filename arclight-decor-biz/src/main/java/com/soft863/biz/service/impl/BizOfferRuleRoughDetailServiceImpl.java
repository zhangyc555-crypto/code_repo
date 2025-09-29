package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizOfferRuleRoughDetail;
import com.soft863.biz.mapper.BizOfferRuleRoughDetailMapper;
import com.soft863.biz.service.IBizOfferRuleRoughDetailService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 平台_智能报价-规则管理_粗报价详细设置Service业务层处理
 *
 * @author soft863
 * @date 2025-03-24
 */
@Service
public class BizOfferRuleRoughDetailServiceImpl implements IBizOfferRuleRoughDetailService
{
    @Autowired
    private BizOfferRuleRoughDetailMapper bizOfferRuleRoughDetailMapper;

    /**
     * 查询平台_智能报价-规则管理_粗报价详细设置
     *
     * @param id 平台_智能报价-规则管理_粗报价详细设置主键
     * @return 平台_智能报价-规则管理_粗报价详细设置
     */
    @Override
    public BizOfferRuleRoughDetail selectBizOfferRuleRoughDetailById(Long id)
    {
        return bizOfferRuleRoughDetailMapper.selectBizOfferRuleRoughDetailById(id);
    }

    /**
     * 查询平台_智能报价-规则管理_粗报价详细设置列表
     *
     * @param bizOfferRuleRoughDetail 平台_智能报价-规则管理_粗报价详细设置
     * @return 平台_智能报价-规则管理_粗报价详细设置
     */
    @Override
    public List<BizOfferRuleRoughDetail> selectBizOfferRuleRoughDetailList(BizOfferRuleRoughDetail bizOfferRuleRoughDetail)
    {
        return bizOfferRuleRoughDetailMapper.selectBizOfferRuleRoughDetailList(bizOfferRuleRoughDetail);
    }

    /**
     * 新增平台_智能报价-规则管理_粗报价详细设置
     *
     * @param bizOfferRuleRoughDetail 平台_智能报价-规则管理_粗报价详细设置
     * @return 结果
     */
    @Override
    public int insertBizOfferRuleRoughDetail(BizOfferRuleRoughDetail bizOfferRuleRoughDetail)
    {
        EntityUtils.setCreate(bizOfferRuleRoughDetail);
        return bizOfferRuleRoughDetailMapper.insertBizOfferRuleRoughDetail(bizOfferRuleRoughDetail);
    }

    /**
     * 修改平台_智能报价-规则管理_粗报价详细设置
     *
     * @param bizOfferRuleRoughDetail 平台_智能报价-规则管理_粗报价详细设置
     * @return 结果
     */
    @Override
    public int updateBizOfferRuleRoughDetail(BizOfferRuleRoughDetail bizOfferRuleRoughDetail)
    {
        EntityUtils.setUpdate(bizOfferRuleRoughDetail);
        return bizOfferRuleRoughDetailMapper.updateBizOfferRuleRoughDetail(bizOfferRuleRoughDetail);
    }

    /**
     * 批量删除平台_智能报价-规则管理_粗报价详细设置
     *
     * @param ids 需要删除的平台_智能报价-规则管理_粗报价详细设置主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferRuleRoughDetailByIds(Long[] ids)
    {
        return bizOfferRuleRoughDetailMapper.deleteBizOfferRuleRoughDetailByIds(ids);
    }

    /**
     * 删除平台_智能报价-规则管理_粗报价详细设置信息
     *
     * @param id 平台_智能报价-规则管理_粗报价详细设置主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferRuleRoughDetailById(Long id)
    {
        return bizOfferRuleRoughDetailMapper.deleteBizOfferRuleRoughDetailById(id);
    }
}
