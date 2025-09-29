package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizOfferRuleRate;
import com.soft863.biz.domain.BizOfferRuleRough;
import com.soft863.biz.domain.BizOfferRuleRoughDetail;
import com.soft863.biz.mapper.BizOfferRuleRateMapper;
import com.soft863.biz.mapper.BizOfferRuleRoughDetailMapper;
import com.soft863.biz.mapper.BizOfferRuleRoughMapper;
import com.soft863.biz.service.IBizOfferRuleRateService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 平台_智能报价-规则管理Service业务层处理
 *
 * @author soft863
 * @date 2025-03-24
 */
@Service
public class BizOfferRuleRateServiceImpl implements IBizOfferRuleRateService
{
    @Autowired
    private BizOfferRuleRateMapper bizOfferRuleRateMapper;
    @Autowired
    private BizOfferRuleRoughMapper bizOfferRuleRoughMapper;
    @Autowired
    private BizOfferRuleRoughDetailMapper ruleRoughDetailMapper;

    /**
     * 查询平台_智能报价-规则管理
     *
     * @param id 平台_智能报价-规则管理主键
     * @return 平台_智能报价-规则管理
     */
    @Override
    public BizOfferRuleRate selectBizOfferRuleRateById(Long id)
    {
        return bizOfferRuleRateMapper.selectBizOfferRuleRateById(id);
    }

    /**
     * 查询平台_智能报价-规则管理列表
     *
     * @param bizOfferRuleRate 平台_智能报价-规则管理
     * @return 平台_智能报价-规则管理
     */
    @Override
    public BizOfferRuleRate selectBizOfferRuleRateList(BizOfferRuleRate bizOfferRuleRate)
    {
        /**获取得房率**/
        BizOfferRuleRate ruleRate = bizOfferRuleRateMapper.selectBizOfferRuleRateList(bizOfferRuleRate);
        if(ruleRate != null){
            /**获取粗报价设置信息**/
            List<BizOfferRuleRough> roughList = bizOfferRuleRoughMapper.selectBizOfferRuleRoughList(new BizOfferRuleRough());
            if(roughList.size() > 0){
                roughList.stream().forEach(rough ->{
                    /**获取粗报价房屋明细**/
                    List<BizOfferRuleRoughDetail> bedroomList = ruleRoughDetailMapper.getRoughDetail("1",rough.getId());
                    List<BizOfferRuleRoughDetail> restList = ruleRoughDetailMapper.getRoughDetail("2",rough.getId());
                    List<BizOfferRuleRoughDetail> balconyList = ruleRoughDetailMapper.getRoughDetail("3",rough.getId());
                    /**阳台列表**/
                    rough.setBalconyList(balconyList);
                    /**卧室列表**/
                    rough.setBedroomList(bedroomList);
                    /**卫生间列表**/
                    rough.setRestList(restList);
                });
                ruleRate.setRoughList(roughList);
            }
        }
        return ruleRate;
    }

    /**
     * 新增平台_智能报价-规则管理
     *
     * @param bizOfferRuleRate 平台_智能报价-规则管理
     * @return 结果
     */
    @Override
    public int insertBizOfferRuleRate(BizOfferRuleRate bizOfferRuleRate)
    {
        EntityUtils.setCreate(bizOfferRuleRate);
        int res = bizOfferRuleRateMapper.insertBizOfferRuleRate(bizOfferRuleRate);
        if(res > 0){
            /**新增规则管理_粗报价设置**/
            if(StringUtils.isNotNull(bizOfferRuleRate.getRoughList()) && bizOfferRuleRate.getRoughList().size() > 0){
                List<BizOfferRuleRough> roughList = bizOfferRuleRate.getRoughList();
                roughList.stream().forEach(rough ->{
                    EntityUtils.setCreate(rough);
                    int dataRough = bizOfferRuleRoughMapper.insertBizOfferRuleRough(rough);
                    if(dataRough > 0){
                        Long roughId = rough.getId();
                            /**粗报价明细**/
                            if(StringUtils.isNotNull(rough.getBedroomList())){
                                rough.getBedroomList().stream().forEach(detail ->{
                                    EntityUtils.setCreate(detail);
                                    detail.setRoughId(roughId);
                                    detail.setHouseType("1");
                                    ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                                });
                            }
                        if(StringUtils.isNotNull(rough.getRestList())){
                            rough.getRestList().stream().forEach(detail ->{
                                EntityUtils.setCreate(detail);
                                detail.setRoughId(roughId);
                                detail.setHouseType("2");
                                ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                            });
                        }
                        if(StringUtils.isNotNull(rough.getBalconyList())){
                            rough.getBalconyList().stream().forEach(detail ->{
                                EntityUtils.setCreate(detail);
                                detail.setRoughId(roughId);
                                detail.setHouseType("3");
                                ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                            });
                        }
                    }
                });
            }
        }
        return res;
    }

    /**
     * 修改平台_智能报价-规则管理
     *
     * @param bizOfferRuleRate 平台_智能报价-规则管理
     * @return 结果
     */
    @Override
    public int updateBizOfferRuleRate(BizOfferRuleRate bizOfferRuleRate)
    {
        EntityUtils.setUpdate(bizOfferRuleRate);
        int res = bizOfferRuleRateMapper.updateBizOfferRuleRate(bizOfferRuleRate);
        if(res > 0){
            /**新增规则管理_粗报价设置**/
            if(StringUtils.isNotNull(bizOfferRuleRate.getRoughList()) && bizOfferRuleRate.getRoughList().size() > 0){
                List<BizOfferRuleRough> roughList = bizOfferRuleRate.getRoughList();
                roughList.stream().forEach(rough ->{
                    int dataRough = 0;
                    /**修改数据**/
                    if(StringUtils.isNotNull(rough.getId())){
                        EntityUtils.setCreate(rough);
                        dataRough = bizOfferRuleRoughMapper.updateBizOfferRuleRough(rough);
                    }else {
                        EntityUtils.setUpdate(rough);
                        dataRough = bizOfferRuleRoughMapper.insertBizOfferRuleRough(rough);
                    }
                    if(dataRough > 0){
                        /**粗报价明细**/
                        if(StringUtils.isNotNull(rough.getBedroomList())){
                            ruleRoughDetailMapper.deleteRoughDetail(rough.getId(),"1");
                            rough.getBedroomList().stream().forEach(detail ->{
                                EntityUtils.setCreate(detail);
                                detail.setHouseType("1");
                                detail.setRoughId(rough.getId());
                                ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                            });
                        }
                        if(StringUtils.isNotNull(rough.getRestList())){
                            ruleRoughDetailMapper.deleteRoughDetail(rough.getId(),"2");
                            rough.getRestList().stream().forEach(detail ->{
                                EntityUtils.setCreate(detail);
                                detail.setHouseType("2");
                                detail.setRoughId(rough.getId());
                                ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                            });
                        }
                        if(StringUtils.isNotNull(rough.getBalconyList())){
                            ruleRoughDetailMapper.deleteRoughDetail(rough.getId(),"3");
                            rough.getBalconyList().stream().forEach(detail ->{
                                EntityUtils.setCreate(detail);
                                detail.setHouseType("3");
                                detail.setRoughId(rough.getId());
                                ruleRoughDetailMapper.insertBizOfferRuleRoughDetail(detail);
                            });
                        }
                    }
                });
            }
        }
        return res;
    }

    /**
     * 批量删除平台_智能报价-规则管理
     *
     * @param ids 需要删除的平台_智能报价-规则管理主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferRuleRateByIds(Long[] ids)
    {
        return bizOfferRuleRateMapper.deleteBizOfferRuleRateByIds(ids);
    }

    /**
     * 删除平台_智能报价-规则管理信息
     *
     * @param id 平台_智能报价-规则管理主键
     * @return 结果
     */
    @Override
    public int deleteBizOfferRuleRateById(Long id)
    {
        return bizOfferRuleRateMapper.deleteBizOfferRuleRateById(id);
    }
}
