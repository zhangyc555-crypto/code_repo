package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizOfferItemStandard;

import java.util.List;

/**
 * 平台_智能报价-类目信息标准Mapper接口
 * 
 * @author soft863
 * @date 2025-03-24
 */
public interface BizOfferItemStandardMapper 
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
     * 删除平台_智能报价-类目信息标准
     * 
     * @param id 平台_智能报价-类目信息标准主键
     * @return 结果
     */
    public int deleteBizOfferItemStandardById(Long id);

    /**
     * 批量删除平台_智能报价-类目信息标准
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizOfferItemStandardByIds(Long[] ids);
}
