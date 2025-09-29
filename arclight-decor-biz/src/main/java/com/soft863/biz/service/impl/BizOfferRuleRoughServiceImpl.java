package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizOfferRuleRough;
import com.soft863.biz.domain.BizOfferRuleRoughDetail;
import com.soft863.biz.mapper.BizOfferRuleRoughDetailMapper;
import com.soft863.biz.mapper.BizOfferRuleRoughMapper;
import com.soft863.biz.service.IBizOfferRuleRoughService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 平台_智能报价-规则管理_粗报价设置Service业务层处理
 *
 * @author soft863
 * @date 2025-03-24
 */
@Service
public class BizOfferRuleRoughServiceImpl implements IBizOfferRuleRoughService
{
    @Autowired
    private BizOfferRuleRoughMapper bizOfferRuleRoughMapper;
    @Autowired
    private BizOfferRuleRoughDetailMapper ruleRoughDetailMapper;

    /**
     * 查询平台_智能报价-规则管理_粗报价设置
     *
     * @param id 平台_智能报价-规则管理_粗报价设置主键
     * @return 平台_智能报价-规则管理_粗报价设置
     */
    @Override
    public BizOfferRuleRough selectBizOfferRuleRoughById(Long id)
    {
        return bizOfferRuleRoughMapper.selectBizOfferRuleRoughById(id);
    }

    /**
     * 查询平台_智能报价-规则管理_粗报价设置列表
     *
     * @param bizOfferRuleRough 平台_智能报价-规则管理_粗报价设置
     * @return 平台_智能报价-规则管理_粗报价设置
     */
    @Override
    public List<BizOfferRuleRough> selectBizOfferRuleRoughList(BizOfferRuleRough bizOfferRuleRough)
    {
        List<BizOfferRuleRough> roughList = bizOfferRuleRoughMapper.selectBizOfferRuleRoughList(bizOfferRuleRough);
        if(roughList.size() > 0){
            roughList.stream().forEach(r ->{
                if(StringUtils.isNotNull(r.getRestNum())){
                    r.setRestList(ruleRoughDetailMapper.getRoughDetail("2",r.getId()));
                }if(StringUtils.isNotNull(r.getBedroomNum())){
                    r.setBedroomList(ruleRoughDetailMapper.getRoughDetail("1",r.getId()));
                }if(StringUtils.isNotNull(r.getBalconyNum())){
                    r.setBalconyList(ruleRoughDetailMapper.getRoughDetail("3",r.getId()));
                }
            });
        }
        return roughList;
    }

    /**
     * 新增平台_智能报价-规则管理_粗报价设置
     *
     * @param bizOfferRuleRough 平台_智能报价-规则管理_粗报价设置
     * @return 结果
     */
    @Override
    public int insertBizOfferRuleRough(BizOfferRuleRough bizOfferRuleRough)
    {
        setBizOfferRuleRough(bizOfferRuleRough);
        EntityUtils.setCreate(bizOfferRuleRough);
        int res = bizOfferRuleRoughMapper.insertBizOfferRuleRough(bizOfferRuleRough);
        if(res > 0){
            Long roughId = bizOfferRuleRough.getId();
            /**粗报价明细**/
            bizOfferRuleRough.getBedroomList().stream().forEach(detail ->{
                EntityUtils.setCreate(detail);
                detail.setRoughId(roughId);
                detail.setHouseType("1");
                ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
            });
            bizOfferRuleRough.getRestList().stream().forEach(detail ->{
                EntityUtils.setCreate(detail);
                detail.setRoughId(roughId);
                detail.setHouseType("2");
                ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
            });
            bizOfferRuleRough.getBalconyList().stream().forEach(detail ->{
                EntityUtils.setCreate(detail);
                detail.setRoughId(roughId);
                detail.setHouseType("3");
                ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
            });
        }
        return res;
    }

    /**
     * 修改平台_智能报价-规则管理_粗报价设置
     *
     * @param bizOfferRuleRough 平台_智能报价-规则管理_粗报价设置
     * @return 结果
     */
    @Override
    public int updateBizOfferRuleRough(BizOfferRuleRough bizOfferRuleRough)
    {
        setBizOfferRuleRough(bizOfferRuleRough);
        EntityUtils.setUpdate(bizOfferRuleRough);
        int res = bizOfferRuleRoughMapper.updateBizOfferRuleRough(bizOfferRuleRough);
        if(res > 0){
            /**粗报价明细**/
            if(StringUtils.isNotNull(bizOfferRuleRough.getBedroomList())){
                ruleRoughDetailMapper.deleteRoughDetail(bizOfferRuleRough.getId(),"1");
                bizOfferRuleRough.getBedroomList().stream().forEach(detail ->{
                    EntityUtils.setUpdate(detail);
                    detail.setRoughId(bizOfferRuleRough.getId());
                    detail.setHouseType("1");
                    ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                });
            }
            if(StringUtils.isNotNull(bizOfferRuleRough.getRestList())){
                ruleRoughDetailMapper.deleteRoughDetail(bizOfferRuleRough.getId(),"2");
                bizOfferRuleRough.getRestList().stream().forEach(detail ->{
                    EntityUtils.setUpdate(detail);
                    detail.setRoughId(bizOfferRuleRough.getId());
                    detail.setHouseType("2");
                    ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                });
            }
            if(StringUtils.isNotNull(bizOfferRuleRough.getBalconyList())){
                ruleRoughDetailMapper.deleteRoughDetail(bizOfferRuleRough.getId(),"3");
                bizOfferRuleRough.getBalconyList().stream().forEach(detail ->{
                    EntityUtils.setUpdate(detail);
                    detail.setRoughId(bizOfferRuleRough.getId());
                    detail.setHouseType("3");
                    ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                });
            }
        }
        return res;
    }

    /**
     * 批量删除平台_智能报价-规则管理_粗报价设置
     *
     * @param ids 需要删除的平台_智能报价-规则管理_粗报价设置主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferRuleRoughByIds(Long[] ids)
    {
        return bizOfferRuleRoughMapper.deleteBizOfferRuleRoughByIds(ids);
    }

    /**
     * 删除平台_智能报价-规则管理_粗报价设置信息
     *
     * @param id 平台_智能报价-规则管理_粗报价设置主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferRuleRoughById(Long id)
    {
        return bizOfferRuleRoughMapper.deleteBizOfferRuleRoughById(id);
    }

    /**
     * 设置房间数量
     * @param bizOfferRuleRough
     * @return
     */
    public BizOfferRuleRough setBizOfferRuleRough(BizOfferRuleRough bizOfferRuleRough){
        /**卧室列表**/
        List<BizOfferRuleRoughDetail> bedroomList = bizOfferRuleRough.getBedroomList();
        /**厨房列表**/
        List<BizOfferRuleRoughDetail> restList = bizOfferRuleRough.getRestList();
        /**阳台列表**/
        List<BizOfferRuleRoughDetail> balconyList = bizOfferRuleRough.getBalconyList();
        /**卧室个数**/
        if(StringUtils.isNotNull(bedroomList)){
            bizOfferRuleRough.setRestNum(bedroomList.size());
        }
        /**厨房个数**/
        if(StringUtils.isNotNull(restList)){
            bizOfferRuleRough.setRestNum(restList.size());
        }
        /**阳台个数**/
        if(StringUtils.isNotNull(balconyList)){
            bizOfferRuleRough.setBalconyNum(balconyList.size());
        }
        return bizOfferRuleRough;
    }
}
