package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizOfferItemStandard;
import com.soft863.biz.mapper.BizOfferItemStandardMapper;
import com.soft863.biz.service.IBizOfferItemStandardService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 平台_智能报价-类目信息标准Service业务层处理
 *
 * @author soft863
 * @date 2025-03-24
 */
@Service
public class BizOfferItemStandardServiceImpl implements IBizOfferItemStandardService
{
    @Autowired
    private BizOfferItemStandardMapper bizOfferItemStandardMapper;

    /**
     * 查询平台_智能报价-类目信息标准
     *
     * @param id 平台_智能报价-类目信息标准主键
     * @return 平台_智能报价-类目信息标准
     */
    @Override
    public BizOfferItemStandard selectBizOfferItemStandardById(Long id)
    {
        return bizOfferItemStandardMapper.selectBizOfferItemStandardById(id);
    }

    /**
     * 查询平台_智能报价-类目信息标准列表
     *
     * @param bizOfferItemStandard 平台_智能报价-类目信息标准
     * @return 平台_智能报价-类目信息标准
     */
    @Override
    public List<BizOfferItemStandard> selectBizOfferItemStandardList(BizOfferItemStandard bizOfferItemStandard)
    {
        return bizOfferItemStandardMapper.selectBizOfferItemStandardList(bizOfferItemStandard);
    }

    /**
     * 新增平台_智能报价-类目信息标准
     *
     * @param bizOfferItemStandard 平台_智能报价-类目信息标准
     * @return 结果
     */
    @Override
    public int insertBizOfferItemStandard(BizOfferItemStandard bizOfferItemStandard)
    {
        EntityUtils.setCreate(bizOfferItemStandard);
        return bizOfferItemStandardMapper.insertBizOfferItemStandard(bizOfferItemStandard);
    }

    /**
     * 修改平台_智能报价-类目信息标准
     *
     * @param bizOfferItemStandard 平台_智能报价-类目信息标准
     * @return 结果
     */
    @Override
    public int updateBizOfferItemStandard(BizOfferItemStandard bizOfferItemStandard)
    {
        EntityUtils.setUpdate(bizOfferItemStandard);
        return bizOfferItemStandardMapper.updateBizOfferItemStandard(bizOfferItemStandard);
    }

    /**
     * 批量删除平台_智能报价-类目信息标准
     *
     * @param ids 需要删除的平台_智能报价-类目信息标准主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferItemStandardByIds(Long[] ids)
    {
        return bizOfferItemStandardMapper.deleteBizOfferItemStandardByIds(ids);
    }

    /**
     * 删除平台_智能报价-类目信息标准信息
     *
     * @param id 平台_智能报价-类目信息标准主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferItemStandardById(Long id)
    {
        return bizOfferItemStandardMapper.deleteBizOfferItemStandardById(id);
    }
}
