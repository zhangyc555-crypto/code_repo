package com.soft863.biz.service;

import com.soft863.biz.domain.BizOfferHouseSet;

import java.util.List;

/**
 * 平台_智能报价-房屋信息Service接口
 * 
 * @author soft863
 * @date 2025-03-22
 */
public interface IBizOfferHouseSetService 
{
    /**
     * 查询平台_智能报价-房屋信息
     * 
     * @param id 平台_智能报价-房屋信息主键
     * @return 平台_智能报价-房屋信息
     */
    public BizOfferHouseSet selectBizOfferHouseSetById(Long id);

    /**
     * 查询平台_智能报价-房屋信息列表
     * 
     * @param bizOfferHouseSet 平台_智能报价-房屋信息
     * @return 平台_智能报价-房屋信息集合
     */
    public List<BizOfferHouseSet> selectBizOfferHouseSetList(BizOfferHouseSet bizOfferHouseSet);

    /**
     * 新增平台_智能报价-房屋信息
     * 
     * @param bizOfferHouseSet 平台_智能报价-房屋信息
     * @return 结果
     */
    public int insertBizOfferHouseSet(BizOfferHouseSet bizOfferHouseSet);

    /**
     * 修改平台_智能报价-房屋信息
     * 
     * @param bizOfferHouseSet 平台_智能报价-房屋信息
     * @return 结果
     */
    public int updateBizOfferHouseSet(BizOfferHouseSet bizOfferHouseSet);

    /**
     * 批量删除平台_智能报价-房屋信息
     * 
     * @param ids 需要删除的平台_智能报价-房屋信息主键集合
     * @return 结果
     */
    public int deleteBizOfferHouseSetByIds(Long[] ids);

    /**
     * 删除平台_智能报价-房屋信息信息
     * 
     * @param id 平台_智能报价-房屋信息主键
     * @return 结果
     */
    public int deleteBizOfferHouseSetById(Long id);
}
