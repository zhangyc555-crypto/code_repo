package com.soft863.biz.service;

import com.soft863.biz.domain.BizOfferItemSet;

import java.util.List;

/**
 * 平台_智能报价-类目信息Service接口
 * 
 * @author soft863
 * @date 2025-03-22
 */
public interface IBizOfferItemSetService 
{
    /**
     * 查询平台_智能报价-类目信息
     * 
     * @param id 平台_智能报价-类目信息主键
     * @return 平台_智能报价-类目信息
     */
    public BizOfferItemSet selectBizOfferItemSetById(Long id);

    /**
     * 查询平台_智能报价-类目信息列表
     * 
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 平台_智能报价-类目信息集合
     */
    public List<BizOfferItemSet> selectBizOfferItemSetList(BizOfferItemSet bizOfferItemSet);

    /**
     * 新增平台_智能报价-类目信息
     * 
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 结果
     */
    public int insertBizOfferItemSet(BizOfferItemSet bizOfferItemSet);

    /**
     * 修改平台_智能报价-类目信息
     * 
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 结果
     */
    public int updateBizOfferItemSet(BizOfferItemSet bizOfferItemSet);

    /**
     * 批量删除平台_智能报价-类目信息
     * 
     * @param ids 需要删除的平台_智能报价-类目信息主键集合
     * @return 结果
     */
    public int deleteBizOfferItemSetByIds(Long[] ids);

    /**
     * 删除平台_智能报价-类目信息信息
     * 
     * @param id 平台_智能报价-类目信息主键
     * @return 结果
     */
    public int deleteBizOfferItemSetById(Long id);

    public List<BizOfferItemSet> getItemSetListByHouseId(Long houseId);

    /**批量新增**/
    public int batchAdd(List<BizOfferItemSet> list);

    /**批量修改**/
    public int batchUpdate(List<BizOfferItemSet> list);
}
