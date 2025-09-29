package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizOfferItemSet;
import com.soft863.biz.mapper.BizOfferItemSetMapper;
import com.soft863.biz.service.IBizOfferItemSetService;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 平台_智能报价-类目信息Service业务层处理
 *
 * @author soft863
 * @date 2025-03-22
 */
@Service
public class BizOfferItemSetServiceImpl implements IBizOfferItemSetService
{
    @Autowired
    private BizOfferItemSetMapper bizOfferItemSetMapper;

    /**
     * 查询平台_智能报价-类目信息
     *
     * @param id 平台_智能报价-类目信息主键
     * @return 平台_智能报价-类目信息
     */
    @Override
    public BizOfferItemSet selectBizOfferItemSetById(Long id)
    {
        return bizOfferItemSetMapper.selectBizOfferItemSetById(id);
    }

    /**
     * 查询平台_智能报价-类目信息列表
     *
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 平台_智能报价-类目信息
     */
    @Override
    public List<BizOfferItemSet> selectBizOfferItemSetList(BizOfferItemSet bizOfferItemSet)
    {
        return bizOfferItemSetMapper.selectBizOfferItemSetList(bizOfferItemSet);
    }

    /**
     * 新增平台_智能报价-类目信息
     *
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 结果
     */
    @Override
    public int insertBizOfferItemSet(BizOfferItemSet bizOfferItemSet)
    {
        EntityUtils.setCreate(bizOfferItemSet);
        return bizOfferItemSetMapper.insertBizOfferItemSet(bizOfferItemSet);
    }

    /**
     * 修改平台_智能报价-类目信息
     *
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 结果
     */
    @Override
    public int updateBizOfferItemSet(BizOfferItemSet bizOfferItemSet)
    {
        EntityUtils.setUpdate(bizOfferItemSet);
        return bizOfferItemSetMapper.updateBizOfferItemSet(bizOfferItemSet);
    }

    /**
     * 批量删除平台_智能报价-类目信息
     *
     * @param ids 需要删除的平台_智能报价-类目信息主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferItemSetByIds(Long[] ids)
    {
        return bizOfferItemSetMapper.deleteBizOfferItemSetByIds(ids);
    }

    /**
     * 删除平台_智能报价-类目信息信息
     *
     * @param id 平台_智能报价-类目信息主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferItemSetById(Long id)
    {
        return bizOfferItemSetMapper.deleteBizOfferItemSetById(id);
    }

    @Override
    public List<BizOfferItemSet> getItemSetListByHouseId(Long houseId){
        return bizOfferItemSetMapper.getItemSetListByHouseId(houseId);
    }

    @Override
    public int batchAdd(List<BizOfferItemSet> list){
        if(list==null||list.size()==0){
            throw new ServiceException("至少提交一条数据！");
        }
        list.stream().forEach(set->{
            EntityUtils.setCreate(set);
        });
        return bizOfferItemSetMapper.batchAdd(list);
    }

    @Override
    public int batchUpdate(List<BizOfferItemSet> list){
        if(list==null||list.size()==0){
            throw new ServiceException("至少提交一条数据！");
        }
        list.stream().forEach(set->{
            EntityUtils.setUpdate(set);
            bizOfferItemSetMapper.updateBizOfferItemSet(set);
        });
        return 1;
    }
}
