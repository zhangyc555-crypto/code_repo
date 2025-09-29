package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizOfferHouseSet;
import com.soft863.biz.domain.BizOfferItemSet;
import com.soft863.biz.mapper.BizOfferHouseSetMapper;
import com.soft863.biz.mapper.BizOfferItemSetMapper;
import com.soft863.biz.service.IBizOfferHouseSetService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 平台_智能报价-房屋信息Service业务层处理
 *
 * @author soft863
 * @date 2025-03-22
 */
@Service
public class BizOfferHouseSetServiceImpl implements IBizOfferHouseSetService
{
    @Autowired
    private BizOfferHouseSetMapper bizOfferHouseSetMapper;

    @Autowired
    private BizOfferItemSetMapper bizOfferItemSetMapper;

    /**
     * 查询平台_智能报价-房屋信息
     *
     * @param id 平台_智能报价-房屋信息主键
     * @return 平台_智能报价-房屋信息
     */
    @Override
    public BizOfferHouseSet selectBizOfferHouseSetById(Long id)
    {
        return bizOfferHouseSetMapper.selectBizOfferHouseSetById(id);
    }

    /**
     * 查询平台_智能报价-房屋信息列表
     *
     * @param bizOfferHouseSet 平台_智能报价-房屋信息
     * @return 平台_智能报价-房屋信息
     */
    @Override
    public List<BizOfferHouseSet> selectBizOfferHouseSetList(BizOfferHouseSet bizOfferHouseSet)
    {
        return bizOfferHouseSetMapper.selectBizOfferHouseSetList(bizOfferHouseSet);
    }

    /**
     * 新增平台_智能报价-房屋信息
     *
     * @param bizOfferHouseSet 平台_智能报价-房屋信息
     * @return 结果
     */
    @Override
    public int insertBizOfferHouseSet(BizOfferHouseSet bizOfferHouseSet)
    {
        /**判断统一类型下的同一平方数是否已经存在**/
        List<BizOfferHouseSet> houseSetList = bizOfferHouseSetMapper.selectBizOfferHouseSetList(bizOfferHouseSet);
        if(houseSetList.size() > 0){
            return -1;
        }
        EntityUtils.setCreate(bizOfferHouseSet);
        int res = bizOfferHouseSetMapper.insertBizOfferHouseSet(bizOfferHouseSet);
        if(res > 0){
            /**批量新增类目**/
            if(StringUtils.isNotNull(bizOfferHouseSet.getItemSetList())){
                List<BizOfferItemSet> list = bizOfferHouseSet.getItemSetList();
                list.stream().forEach(set->{
                    set.setHouseId(bizOfferHouseSet.getId());
                    EntityUtils.setCreate(set);
                });
                bizOfferItemSetMapper.batchAdd(list);
            }
        }
        return res;
    }

    /**
     * 修改平台_智能报价-房屋信息
     *
     * @param bizOfferHouseSet 平台_智能报价-房屋信息
     * @return 结果
     */
    @Override
    public int updateBizOfferHouseSet(BizOfferHouseSet bizOfferHouseSet)
    {
        /**判断统一类型下的同一平方数是否已经存在**/
        BizOfferHouseSet houseSet = new BizOfferHouseSet();
        houseSet.setType(bizOfferHouseSet.getType());
        houseSet.setSetName(bizOfferHouseSet.getSetName());
        List<BizOfferHouseSet> houseSetList = bizOfferHouseSetMapper.selectBizOfferHouseSetList(houseSet);
        if(houseSetList.size() > 0 && !bizOfferHouseSet.getId().equals(houseSetList.get(0).getId())){
            return -1;
        }
        EntityUtils.setUpdate(bizOfferHouseSet);
        int res = bizOfferHouseSetMapper.updateBizOfferHouseSet(bizOfferHouseSet);
        if(res > 0){
            /**批量新增类目**/
            if(StringUtils.isNotNull(bizOfferHouseSet.getItemSetList())){
                List<BizOfferItemSet> list = bizOfferHouseSet.getItemSetList();
                list.stream().forEach(set->{
                    if(StringUtils.isNotNull(set.getId())){
                        EntityUtils.setUpdate(set);
                        bizOfferItemSetMapper.updateBizOfferItemSet(set);
                    }else {
                        EntityUtils.setCreate(set);
                        set.setHouseId(bizOfferHouseSet.getId());
                        bizOfferItemSetMapper.insertBizOfferItemSet(set);
                    }
                });
            }
        }
        return res;
    }

    /**
     * 批量删除平台_智能报价-房屋信息
     *
     * @param ids 需要删除的平台_智能报价-房屋信息主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferHouseSetByIds(Long[] ids)
    {
        return bizOfferHouseSetMapper.deleteBizOfferHouseSetByIds(ids);
    }

    /**
     * 删除平台_智能报价-房屋信息信息
     *
     * @param id 平台_智能报价-房屋信息主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferHouseSetById(Long id)
    {
        return bizOfferHouseSetMapper.deleteBizOfferHouseSetById(id);
    }
}
