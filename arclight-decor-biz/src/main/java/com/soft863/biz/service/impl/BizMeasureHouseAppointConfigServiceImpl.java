package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizMeasureHouseAppointConfig;
import com.soft863.biz.domain.BizMeasureHouseCost;
import com.soft863.biz.mapper.BizMeasureHouseAppointConfigMapper;
import com.soft863.biz.mapper.BizMeasureHouseCostMapper;
import com.soft863.biz.service.IBizMeasureHouseAppointConfigService;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 量房预约配置Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-28
 */
@Service
public class BizMeasureHouseAppointConfigServiceImpl implements IBizMeasureHouseAppointConfigService {
    @Resource
    private BizMeasureHouseAppointConfigMapper bizMeasureHouseAppointConfigMapper;

    @Resource
    private BizMeasureHouseCostMapper bizMeasureHouseCostMapper;

    /**
     * 查询量房预约配置
     *
     * @param id 量房预约配置主键
     * @return 量房预约配置
     */
    @Override
    public BizMeasureHouseAppointConfig selectBizMeasureHouseAppointConfigById(Long id) {
        return bizMeasureHouseAppointConfigMapper.selectBizMeasureHouseAppointConfigById(id);
    }

    /**
     * 查询量房预约配置列表
     *
     * @param bizMeasureHouseAppointConfig 量房预约配置
     * @return 量房预约配置
     */
    @Override
    public List<BizMeasureHouseAppointConfig> selectBizMeasureHouseAppointConfigList(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        return bizMeasureHouseAppointConfigMapper.selectBizMeasureHouseAppointConfigList(bizMeasureHouseAppointConfig);
    }

    /**
     * 新增量房预约配置
     *
     * @param bizMeasureHouseAppointConfig 量房预约配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizMeasureHouseAppointConfig(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        //校验重复
        verifyRepeat(bizMeasureHouseAppointConfig);
        EntityUtils.setCreate(bizMeasureHouseAppointConfig);
        return bizMeasureHouseAppointConfigMapper.insertBizMeasureHouseAppointConfig(bizMeasureHouseAppointConfig);
    }

    /**
     * 校验重复
     * @param bizMeasureHouseAppointConfig
     */
    private void verifyRepeat(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig){
        List<BizMeasureHouseAppointConfig> bizMeasureHouseAppointConfigList = bizMeasureHouseAppointConfigMapper.selectBizMeasureHouseAppointConfigList(bizMeasureHouseAppointConfig);
        if (CollectionUtils.isEmpty(bizMeasureHouseAppointConfigList)) {
            return;
        }
        throw new ServiceException("上午/下午的预约设置已存在");
   }

    /**
     * 修改量房预约配置
     *
     * @param bizMeasureHouseAppointConfig 量房预约配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizMeasureHouseAppointConfig(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        //校验重复
        verifyRepeat(bizMeasureHouseAppointConfig);
        EntityUtils.setUpdate(bizMeasureHouseAppointConfig);
        return bizMeasureHouseAppointConfigMapper.updateBizMeasureHouseAppointConfig(bizMeasureHouseAppointConfig);
    }

    /**
     * 批量删除量房预约配置
     *
     * @param ids 需要删除的量房预约配置主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizMeasureHouseAppointConfigByIds(Long[] ids) {
        return bizMeasureHouseAppointConfigMapper.deleteBizMeasureHouseAppointConfigByIds(ids);
    }

    /**
     * 删除量房预约配置信息
     *
     * @param id 量房预约配置主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizMeasureHouseAppointConfigById(Long id) {
        return bizMeasureHouseAppointConfigMapper.deleteBizMeasureHouseAppointConfigById(id);
    }

    /**
     * 获取量房费用
     * @return
     */
    @Override
    public BizMeasureHouseCost getMeasureCost() {
        List<BizMeasureHouseCost> bizMeasureHouseCosts = bizMeasureHouseCostMapper.selectBizMeasureHouseCostList(new BizMeasureHouseCost());
        return CollectionUtils.isEmpty(bizMeasureHouseCosts)?new BizMeasureHouseCost():bizMeasureHouseCosts.get(0);
    }

    /**
     * 设置量房费用
     * @param bizMeasureHouseCost
     * @return
     */
    @Override
    public int updateMeasureCost(BizMeasureHouseCost bizMeasureHouseCost) {
        if (bizMeasureHouseCost.getId()==null){
            EntityUtils.setCreate(bizMeasureHouseCost);
            return bizMeasureHouseCostMapper.insertBizMeasureHouseCost(bizMeasureHouseCost);
        }else {
            EntityUtils.setUpdate(bizMeasureHouseCost);
            return bizMeasureHouseCostMapper.updateBizMeasureHouseCost(bizMeasureHouseCost);
        }
    }

    /**
     * 修改量房预约配置状态
     * @param bizMeasureHouseAppointConfig
     * @return
     */
    @Override
    public int updateStatus(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        return bizMeasureHouseAppointConfigMapper.updateBizMeasureHouseAppointConfig(bizMeasureHouseAppointConfig);
    }
}
