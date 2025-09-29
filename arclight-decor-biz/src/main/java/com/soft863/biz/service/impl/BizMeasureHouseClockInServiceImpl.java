package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizMeasureHouseAppoint;
import com.soft863.biz.domain.BizMeasureHouseClockIn;
import com.soft863.biz.mapper.BizMeasureHouseAppointMapper;
import com.soft863.biz.mapper.BizMeasureHouseClockInMapper;
import com.soft863.biz.service.IBizMeasureHouseClockInService;
import com.soft863.common.enums.MeasureHouseAppointStatusEnum;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 量房打卡Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@Service
public class BizMeasureHouseClockInServiceImpl implements IBizMeasureHouseClockInService {
    @Resource
    private BizMeasureHouseClockInMapper bizMeasureHouseClockInMapper;
    @Resource
    private BizMeasureHouseAppointMapper bizMeasureHouseAppointMapper;

    /**
     * 查询量房打卡
     *
     * @param id 量房打卡主键
     * @return 量房打卡
     */
    @Override
    public BizMeasureHouseClockIn selectBizMeasureHouseClockInById(Long id) {
        return bizMeasureHouseClockInMapper.selectBizMeasureHouseClockInById(id);
    }

    /**
     * 查询量房打卡列表
     *
     * @param bizMeasureHouseClockIn 量房打卡
     * @return 量房打卡
     */
    @Override
    public List<BizMeasureHouseClockIn> selectBizMeasureHouseClockInList(BizMeasureHouseClockIn bizMeasureHouseClockIn) {
        return bizMeasureHouseClockInMapper.selectBizMeasureHouseClockInList(bizMeasureHouseClockIn);
    }

    /**
     * 新增量房打卡
     *
     * @param bizMeasureHouseClockIn 量房打卡
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizMeasureHouseClockIn(BizMeasureHouseClockIn bizMeasureHouseClockIn) {
        BizMeasureHouseAppoint bizMeasureHouseAppoint = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointById(bizMeasureHouseClockIn.getAppointId());
        if (bizMeasureHouseAppoint==null){
            throw new ServiceException("操作失败,数据不存在");
        }if (bizMeasureHouseAppoint.getStatus().equals(MeasureHouseAppointStatusEnum.HAS_CANCEL.getCode())){
            throw new ServiceException("操作失败,量房预约已取消");
        }
        EntityUtils.setCreate(bizMeasureHouseClockIn);
        bizMeasureHouseClockIn.setArchitectUserId(SecurityUtils.getUserId());
        int result = bizMeasureHouseClockInMapper.insertBizMeasureHouseClockIn(bizMeasureHouseClockIn);
        //打卡后量房预约状态变为进行中
        if (result<=0){
            return result;
        }
        if (MeasureHouseAppointStatusEnum.NOT_START.getCode().equals(bizMeasureHouseAppoint.getStatus())){
            bizMeasureHouseAppoint.setStatus(MeasureHouseAppointStatusEnum.UNDER_WAY.getCode());
            EntityUtils.setUpdate(bizMeasureHouseAppoint);
            bizMeasureHouseAppointMapper.updateBizMeasureHouseAppoint(bizMeasureHouseAppoint);
        }
        return result;
    }

    /**
     * 修改量房打卡
     *
     * @param bizMeasureHouseClockIn 量房打卡
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizMeasureHouseClockIn(BizMeasureHouseClockIn bizMeasureHouseClockIn) {
        bizMeasureHouseClockIn.setUpdateTime(DateUtils.getNowDate());
        return bizMeasureHouseClockInMapper.updateBizMeasureHouseClockIn(bizMeasureHouseClockIn);
    }

    /**
     * 批量删除量房打卡
     *
     * @param ids 需要删除的量房打卡主键
     * @return 结果
     */
    @Override
    public int deleteBizMeasureHouseClockInByIds(Long[] ids) {
        return bizMeasureHouseClockInMapper.deleteBizMeasureHouseClockInByIds(ids);
    }

    /**
     * 删除量房打卡信息
     *
     * @param id 量房打卡主键
     * @return 结果
     */
    @Override
    public int deleteBizMeasureHouseClockInById(Long id) {
        return bizMeasureHouseClockInMapper.deleteBizMeasureHouseClockInById(id);
    }
}
