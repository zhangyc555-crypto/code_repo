package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizArchitectAppointConfig;
import com.soft863.biz.domain.request.BizArchitectAppointConfigUpdateVO;
import com.soft863.biz.mapper.BizArchitectAppointConfigMapper;
import com.soft863.biz.mapper.BizMeasureHouseAppointMapper;
import com.soft863.biz.service.IBizArchitectAppointConfigService;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.mapper.SysUserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 设计师量房预约配置Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-31
 */
@Service
public class BizArchitectAppointConfigServiceImpl implements IBizArchitectAppointConfigService {
    @Resource
    private BizArchitectAppointConfigMapper bizArchitectAppointConfigMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private BizMeasureHouseAppointMapper bizMeasureHouseAppointMapper;

    /**
     * 查询设计师量房预约配置
     *
     * @param id 设计师量房预约配置主键
     * @return 设计师量房预约配置
     */
    @Override
    public BizArchitectAppointConfig selectBizArchitectAppointConfigById(Long id) {
        return bizArchitectAppointConfigMapper.selectBizArchitectAppointConfigById(id);
    }

    /**
     * 查询设计师量房预约配置列表
     *
     * @param bizArchitectAppointConfig 设计师量房预约配置
     * @return 设计师量房预约配置
     */
    @Override
    public List<BizArchitectAppointConfig> selectBizArchitectAppointConfigList(BizArchitectAppointConfig bizArchitectAppointConfig) {
        return bizArchitectAppointConfigMapper.selectBizArchitectAppointConfigList(bizArchitectAppointConfig);
    }

    /**
     * 新增设计师量房预约配置
     *
     * @param bizArchitectAppointConfig 设计师量房预约配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizArchitectAppointConfig(BizArchitectAppointConfig bizArchitectAppointConfig) {
        bizArchitectAppointConfig.setCreateTime(DateUtils.getNowDate());
        return bizArchitectAppointConfigMapper.insertBizArchitectAppointConfig(bizArchitectAppointConfig);
    }

    /**
     * 修改设计师量房预约配置
     *
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizArchitectAppointConfig(BizArchitectAppointConfigUpdateVO updateVO) {
        List<BizArchitectAppointConfig> configList = updateVO.getConfigList();
        List<LocalDate> nextWeekDateList = DateUtils.getBetweenDates(LocalDate.now().plusDays(1), LocalDate.now().plusDays(14));
        for (BizArchitectAppointConfig bizArchitectAppointConfig : configList) {
            if (!nextWeekDateList.contains(bizArchitectAppointConfig.getAppointDate())){
                throw new RuntimeException("操作失败,预约日期不在明天-14天后范围内");
            }
        }
        Long userId = SecurityUtils.getUserId();
        //已经有预约的日期不能关闭
        List<LocalDate> closeDateList = configList.stream().filter(p->String.valueOf(Constants.NUM_ZERO).equals(p.getStatus())).map(BizArchitectAppointConfig::getAppointDate).collect(Collectors.toList());
        if(closeDateList.size() > 0){
            List<LocalDate> existAppointDate = bizMeasureHouseAppointMapper.selectListByParam(closeDateList, userId);
            if (!CollectionUtils.isEmpty(existAppointDate)){
                throw new ServiceException(existAppointDate.stream().map(p->p.format(DateTimeFormatter.ofPattern("yyyy年MM月dd日"))).collect(Collectors.joining(","))+"已有客户预约,不能关闭");
            }
        }
        List<BizArchitectAppointConfig> updateList=new ArrayList<>();
        List<BizArchitectAppointConfig> insertList=new ArrayList<>();
        for (BizArchitectAppointConfig bizArchitectAppointConfig : configList) {
            bizArchitectAppointConfig.setArchitectUserId(userId);
            if (bizArchitectAppointConfig.getId()==null){
                EntityUtils.setCreate(bizArchitectAppointConfig);
                insertList.add(bizArchitectAppointConfig);
            }else {
                EntityUtils.setUpdate(bizArchitectAppointConfig);
                updateList.add(bizArchitectAppointConfig);
            }
        }
        if (!insertList.isEmpty()){
            bizArchitectAppointConfigMapper.batchInsert(insertList);
        }
        if (!updateList.isEmpty()){
            for (BizArchitectAppointConfig bizArchitectAppointConfig : updateList) {
                bizArchitectAppointConfigMapper.updateBizArchitectAppointConfig(bizArchitectAppointConfig);
            }
        }
        return Constants.NUM_ONE;
    }

    /**
     * 批量删除设计师量房预约配置
     *
     * @param ids 需要删除的设计师量房预约配置主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizArchitectAppointConfigByIds(Long[] ids) {
        return bizArchitectAppointConfigMapper.deleteBizArchitectAppointConfigByIds(ids);
    }

    /**
     * 删除设计师量房预约配置信息
     *
     * @param id 设计师量房预约配置主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizArchitectAppointConfigById(Long id) {
        return bizArchitectAppointConfigMapper.deleteBizArchitectAppointConfigById(id);
    }

    /**
     * 月预约配置列表
     * @param bizArchitectAppointConfig
     * @return
     */
    @Override
    public List<BizArchitectAppointConfig> monthAppointConfigList(BizArchitectAppointConfig bizArchitectAppointConfig) {
        //获取设计师指定月份的预约配置 开始时间从该月的第一天和用户注册时间中取靠后者，结束时间从当月最后一天和当前日期的14天后中取靠前者
        Long userId = SecurityUtils.getUserId();
        SysUser sysUser = sysUserMapper.selectUserById(userId);
        LocalDate createDate = sysUser.getCreateTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        bizArchitectAppointConfig.setArchitectUserId(userId);
        LocalDate monthFirstDate = YearMonth.parse(bizArchitectAppointConfig.getAppointMonth(), DateTimeFormatter.ofPattern(DateUtils.YYYY_MM)).atDay(1);
        LocalDate appointDateStart = createDate.isAfter(monthFirstDate)?createDate:monthFirstDate;
        LocalDate lastDayOfMonth = monthFirstDate.with(TemporalAdjusters.lastDayOfMonth());
        LocalDate fourTeenDaysAfter = LocalDate.now().plusDays(14);
        LocalDate appointDateEnd=fourTeenDaysAfter.isBefore(lastDayOfMonth)?fourTeenDaysAfter:lastDayOfMonth;
        //注册时间晚于结束时间 返回空集合
        if (createDate.isAfter(appointDateEnd)){
            return new ArrayList<>();
        }
        bizArchitectAppointConfig.setAppointDateStart(appointDateStart);
        bizArchitectAppointConfig.setAppointDateEnd(appointDateEnd);
        List<BizArchitectAppointConfig> list = bizArchitectAppointConfigMapper.selectList(bizArchitectAppointConfig);
        //获取开始时间-结束时间的日期列表,预约配置列表中缺少的日期,补上(补上的预约配置状态为开启)
        List<LocalDate> betweenDateList = DateUtils.getBetweenDates(appointDateStart, appointDateEnd);
        List<BizArchitectAppointConfig> configs = fillAppointConfigList(userId, list, betweenDateList,String.valueOf(Constants.NUM_ONE));
        //如果结束时间早于当月最后一天,补上结束时间/当月第一天中靠后的日期-当月最后一天的数据(补上的预约配置状态为开启)
        if (appointDateEnd.isBefore(lastDayOfMonth)){
            LocalDate date=appointDateEnd.isAfter(monthFirstDate)?appointDateEnd:monthFirstDate;
            configs.addAll(fillAppointConfigList(userId, new ArrayList<>(), DateUtils.getBetweenDates(date, lastDayOfMonth),String.valueOf(Constants.NUM_TWO)));
        }
        return configs;
    }


    private List<BizArchitectAppointConfig> fillAppointConfigList(Long userId, List<BizArchitectAppointConfig> list,  List<LocalDate> betweenDateList,String status) {
        Map<LocalDate, BizArchitectAppointConfig> appointConfigMap = list.stream().collect(Collectors.toMap(BizArchitectAppointConfig::getAppointDate, v -> v));
        for (LocalDate localDate : betweenDateList) {
            if (!appointConfigMap.containsKey(localDate)){
                BizArchitectAppointConfig bizArchitectAppointConfig1 = new BizArchitectAppointConfig();
                bizArchitectAppointConfig1.setAppointDate(localDate);
                bizArchitectAppointConfig1.setArchitectUserId(userId);
                bizArchitectAppointConfig1.setStatus(status);
                list.add(bizArchitectAppointConfig1);
            }
        }
        return list.stream().sorted(Comparator.comparing(BizArchitectAppointConfig::getAppointDate)).collect(Collectors.toList());
    }

    /**
     * 下周预约配置列表
     * @return
     */
    @Override
    public List<BizArchitectAppointConfig> nextWeekAppointConfigList() {
        //获取设计师下周的预约配置
        BizArchitectAppointConfig bizArchitectAppointConfig=new BizArchitectAppointConfig();
        Long userId = SecurityUtils.getUserId();
        bizArchitectAppointConfig.setArchitectUserId(userId);
        //开始日期 明天
        bizArchitectAppointConfig.setAppointDateStart(LocalDate.now().plusDays(1));
        //结束日期 当天+14天
        bizArchitectAppointConfig.setAppointDateEnd(LocalDate.now().plusDays(14));
        return getBizArchitectAppointConfigs(bizArchitectAppointConfig);
    }

    /**
     * 获取指定时间的预约配置列表
     * @param bizArchitectAppointConfig
     * @return
     */
    @Override
    public List<BizArchitectAppointConfig> getBizArchitectAppointConfigs(BizArchitectAppointConfig bizArchitectAppointConfig) {
        List<BizArchitectAppointConfig> list = bizArchitectAppointConfigMapper.selectList(bizArchitectAppointConfig);
        //获取日期列表,预约配置列表中缺少的日期,补上
        List<LocalDate> betweenDateList = DateUtils.getBetweenDates(bizArchitectAppointConfig.getAppointDateStart(), bizArchitectAppointConfig.getAppointDateEnd());
        return fillAppointConfigList(bizArchitectAppointConfig.getArchitectUserId(), list, betweenDateList,String.valueOf(Constants.NUM_ONE));
    }
}
