package com.soft863.biz.service;

import com.soft863.biz.domain.BizOfferItemStandard;

import java.util.List;

/**
 * 平台_智能报价-类目信息标准Service接口
 * 
 * @author soft863
 * @date 2025-03-24
 */
public interface IBizOfferItemStandardService 
{
    /**
     * 查询平台_智能报价-类目信息标准
     * 
     * @param id 平台_智能报价-类目信息标准主键
     * @return 平台_智能报价-类目信息标准
     */
    public BizOfferItemStandard selectBizOfferItemStandardById(Long id);

    /**
     * 查询平台_智能报价-类目信息标准列表
     * 
     * @param bizOfferItemStandard 平台_智能报价-类目信息标准
     * @return 平台_智能报价-类目信息标准集合
     */
    public List<BizOfferItemStandard> selectBizOfferItemStandardList(BizOfferItemStandard bizOfferItemStandard);

    /**
     * 新增平台_智能报价-类目信息标准
     * 
     * @param bizOfferItemStandard 平台_智能报价-类目信息标准
     * @return 结果
     */
    public int insertBizOfferItemStandard(BizOfferItemStandard bizOfferItemStandard);

    /**
     * 修改平台_智能报价-类目信息标准
     * 
     * @param bizOfferItemStandard 平台_智能报价-类目信息标准
     * @return 结果
     */
    public int updateBizOfferItemStandard(BizOfferItemStandard bizOfferItemStandard);

    /**
     * 批量删除平台_智能报价-类目信息标准
     * 
     * @param ids 需要删除的平台_智能报价-类目信息标准主键集合
     * @return 结果
     */
    public int deleteBizOfferItemStandardByIds(Long[] ids);

    /**
     * 删除平台_智能报价-类目信息标准信息
     * 
     * @param id 平台_智能报价-类目信息标准主键
     * @return 结果
     */
    public int deleteBizOfferItemStandardById(Long id);
}
