package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizCalendarConfig;
import com.soft863.biz.domain.SysSupplier;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.vo.BizBuildScheduleListVO;
import com.soft863.biz.domain.vo.BizBuildScheduleVO;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.IBizProjectScheduleService;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.utils.PostponeDateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.mapper.SysDictDataMapper;
import com.soft863.system.mapper.SysMessageMapper;
import com.soft863.system.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

/**
 * 项目管理_施工排期Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizProjectScheduleServiceImpl implements IBizProjectScheduleService
{
    @Autowired
    private BizProjectScheduleMapper bizProjectScheduleMapper;

    @Autowired
    private SysDictDataMapper dictDataMapper;

    @Autowired
    private SysSupplierMapper supplierMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private BizSetBuildWorkerMapper buildWorkerMapper;
    @Autowired
    private BizProjectInfoMapper projectInfoMapper;
    @Autowired
    private SysMessageMapper messageMapper;
    @Autowired
    private BizCalendarConfigMapper calendarConfigMapper;

    /**
     * 查询项目管理_施工排期
     *
     * @param id 项目管理_施工排期主键
     * @return 项目管理_施工排期
     */
    @Override
    public BizProjectSchedule selectBizProjectScheduleById(Long id)
    {
        return bizProjectScheduleMapper.selectBizProjectScheduleById(id);
    }

    /**
     * 查询项目管理_施工排期列表
     *
     * @param bizProjectSchedule 项目管理_施工排期
     * @return 项目管理_施工排期
     */
    @Override
    public List<BizProjectSchedule> selectBizProjectScheduleList(BizProjectSchedule bizProjectSchedule)
    {
        List<BizProjectSchedule> scheduleList = bizProjectScheduleMapper.selectBizProjectScheduleList(bizProjectSchedule);
        if(scheduleList.size() > 0){
            scheduleList.stream().forEach(s ->{
                s.setWorkerList(buildWorkerMapper.getListByScheduleId(s.getId()));
            });
        }
        return scheduleList;
    }

    /**
     * 新增项目管理_施工排期
     *
     * @param bizProjectSchedule 项目管理_施工排期
     * @return 结果
     */
    @Override
    public int insertBizProjectSchedule(BizProjectSchedule bizProjectSchedule)
    {
        EntityUtils.setCreate(bizProjectSchedule);
        return bizProjectScheduleMapper.insertBizProjectSchedule(bizProjectSchedule);
    }

    /**
     * 修改项目管理_施工排期
     *
     * @param bizProjectSchedule 项目管理_施工排期
     * @return 结果
     */
    @Override
    public int updateBizProjectSchedule(BizProjectSchedule bizProjectSchedule)
    {
        EntityUtils.setUpdate(bizProjectSchedule);
        return bizProjectScheduleMapper.updateBizProjectSchedule(bizProjectSchedule);
    }

    /**
     * 批量删除项目管理_施工排期
     *
     * @param ids 需要删除的项目管理_施工排期主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectScheduleByIds(Long[] ids)
    {
        return bizProjectScheduleMapper.deleteBizProjectScheduleByIds(ids);
    }

    /**
     * 删除项目管理_施工排期信息
     *
     * @param id 项目管理_施工排期主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectScheduleById(Long id)
    {
        return bizProjectScheduleMapper.deleteBizProjectScheduleById(id);
    }


    /**
     * 导入施工排期
     * @param scheduleList
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String importDataByImport(List<BizProjectSchedule> scheduleList,String projectCode) throws Exception {
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        if (StringUtils.isNull(scheduleList) || scheduleList.size() == 0)
        {
            throw new RuntimeException("导入数据不能为空！");
        }
        /**数据验证**/
        List<BizProjectSchedule> scheduleListImport = checkDataImport(scheduleList);
        for (BizProjectSchedule schedule : scheduleListImport) {
            if (StringUtils.isNotEmpty(schedule.getMsg())){
                failureNum++;
                String msg = null;
                if (StringUtils.isNotEmpty(schedule.getContext())) {
                    msg = "<br/>" + failureNum + "、项目内容： " + schedule.getContext() + " 导入失败：" + schedule.getMsg();
                }
                failureMsg.append(msg);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！");

            return failureMsg.toString();
        } else {
            bizProjectScheduleMapper.deleteScheduleByCode(projectCode);
            for (BizProjectSchedule schedule : scheduleListImport) {
                if (StringUtils.isEmpty(schedule.getMsg())){
                    successNum++;
                    EntityUtils.setCreate(schedule);
                    schedule.setProjectCode(projectCode);
                    bizProjectScheduleMapper.insertBizProjectSchedule(schedule);
                }
            }
            /**排期提醒**/
            BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectByCode(projectCode);
            if(projectInfo != null && StringUtils.isNotNull(projectInfo.getClientId())){
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("施工排期提醒");
                message.setContent("您的施工任务已排期，请及时确认！项目名称："+projectInfo.getProjectName());
                message.setType("0");
                message.setProjectCode(projectInfo.getProjectCode());
                message.setReceiverId(projectInfo.getClientId());
                message.setCreateTime(new Date());
                messageMapper.insertSysMessage(message);
            }
            successMsg.insert(0, "恭喜您，数据已全部导入成功，共" + successNum + "条！");
            return successMsg.toString();
        }
    }

    /***
     * 数据验证
     * @param scheduleList
     * @return
     */
    private List<BizProjectSchedule> checkDataImport(List<BizProjectSchedule> scheduleList) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String item = null;
        List<BizProjectSchedule> detailListImport = new ArrayList<>();
        for (BizProjectSchedule schedule : scheduleList) {
            /**获取类目**/
            if(StringUtils.isNotEmpty(schedule.getItem()) && !schedule.getItem().contains("小计") && !schedule.getItem().contains("合计")){
                item = schedule.getItem();
                /**根据类目名称获取类目id**/
                String dictValue = dictDataMapper.selectDictValue("schedule_type",item);
                if(dictValue != null){
                    item = dictValue;
                }else {
                    schedule.setMsg("类目不存在，请检查之后再导入！");
                }
            }
            /**设置施工项目**/
            schedule.setItem(item);
            /**判断客户信息**/
            if(StringUtils.isNotEmpty(schedule.getClientPhone())){
                SysUser user = sysUserMapper.getClientInfoBuPhone(schedule.getClientPhone());
                if(user != null){
                    schedule.setClientPhone(user.getPhonenumber());
                    schedule.setClientId(user.getUserId());
                }else {
                    schedule.setMsg("客户不存在，请检查之后再导入");
                }
            }
            /**判断供应商信息**/
            if(StringUtils.isNotEmpty(schedule.getSupper())){
                SysSupplier supplier = supplierMapper.getSupplierByPhone(null,schedule.getSupper());
                if(supplier != null){
                    schedule.setSupperId(supplier.getId());
                }else {
                    schedule.setMsg("供应商不存在，请检查之后再导入！");
                }
            }
            /**判断管家负责人信息**/
            if(StringUtils.isNotEmpty(schedule.getMajordomo())){
                /**获取管家信息**/
                SysUser user = sysUserMapper.getUserByRoleKeyUserName("majordomo",schedule.getMajordomo());
                if(user != null){
                    schedule.setMajordomoId(user.getUserId());
                }else {
                    schedule.setMsg("管家不存在，请检查之后再导入");
                }
            }
            /**判断工长负责人信息**/
            if(StringUtils.isNotEmpty(schedule.getOverMan())){
                SysUser user = sysUserMapper.getUserByRoleKeyUserName("foreman",schedule.getOverMan());
                if(user != null){
                    schedule.setOvermanId(user.getUserId());
                }else {
                    schedule.setMsg("团队负责人不存在，请检查之后再导入！");
                }
            }
            /**判断选材**/
            if(StringUtils.isNotEmpty(schedule.getIsPlatform())){
                if(schedule.getIsPlatform().equals("是")){
                    schedule.setIsPlatform("1");
                }else {
                    schedule.setIsPlatform("0");
                }
            }else {
                schedule.setIsPlatform("0");
            }
            /**判断商品编码**/
            if((StringUtils.isEmpty(schedule.getIsPlatform()) && StringUtils.isNotEmpty(schedule.getOrderCode())) ||
                    (StringUtils.isNotEmpty(schedule.getIsPlatform()) && schedule.getIsPlatform().equals("否") && StringUtils.isNotEmpty(schedule.getOrderCode()))){
                schedule.setMsg("商品编码必须在是否选材选择是时才能填写，请检查！");
            }
            /**判断工期**/
            if(StringUtils.isNotEmpty(schedule.getStartStr())){
                schedule.setStartDate(sdf.parse(schedule.getStartStr()));
                schedule.setOldStartDate(sdf.parse(schedule.getStartStr()));
            }else {
                schedule.setMsg("开始时间不能为空，请检查之后再导入！");
            }
            /**判断工期**/
            if(StringUtils.isNotEmpty(schedule.getEndStr())){
                schedule.setEndDate(sdf.parse(schedule.getEndStr()));
                schedule.setOldEndDate(sdf.parse(schedule.getEndStr()));
            }else {
                schedule.setMsg("结束时间不能为空，请检查之后再导入！");
            }
            detailListImport.add(schedule);
        }
        return detailListImport;
    }

    @Override
    public List<String> getBuildItem(String projectCode){
        return bizProjectScheduleMapper.getBuildItem(projectCode);
    }

    /**微信端（客户）查看的施工周期**/
    @Override
    public BizBuildScheduleVO getBuildDateByItem(String item,String projectCode){
        return bizProjectScheduleMapper.getBuildDateByItem(item,projectCode);
    }
    /**微信端（客户）查看的施工计划**/
    @Override
    public List<BizProjectSchedule> getBuildPlan(String item,String projectCode,String dateStr) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        /**节假日集合**/
        Set<LocalDate> holidays = new HashSet<>();
        /**调休日集合**/
        Set<LocalDate> workWeekends = new HashSet<>();
        /**日期的转换**/
        LocalDate date = sdf.parse(dateStr).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        /**获取日历信息**/
        List<BizCalendarConfig> configList = calendarConfigMapper.getCalendarList(dateStr);
        /**判断该日期是否节假日**/
        if(configList.size() > 0){
            configList.stream().forEach(c ->{
                /**节假日**/
                if(c.getType().equals("1")){
                    holidays.add(c.getSetDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
                }
                /**调休日**/
                if(c.getType().equals("2")){
                    workWeekends.add(c.getSetDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
                }
            });
        }
        /**判断选择的日期是否为节假日、周末**/
        boolean result = PostponeDateUtils.isValidWorkDay(date,holidays,workWeekends);
        List<BizProjectSchedule> scheduleList = new ArrayList<>();
        if(result){
            scheduleList = bizProjectScheduleMapper.getBuildPlan(item,projectCode,dateStr);
            if(scheduleList.size() > 0){
                scheduleList.stream().forEach(schedule ->{
                    schedule.setWorkerList(buildWorkerMapper.getListByScheduleId(schedule.getId()));
                });
            }
        }
        return scheduleList;
    }

    /**
     * 获取当前阶段任务
     * @param projectCode
     * @param dateStr
     * @return
     */
    @Override
    public BizProjectSchedule getScheduleList(String projectCode,String dateStr){
        return bizProjectScheduleMapper.getScheduleList(projectCode,dateStr);
    }

    @Override
    public BizBuildScheduleListVO getScheduleVOList(String projectCode, String item){
        BizBuildScheduleListVO listVO = bizProjectScheduleMapper.getDateVOByItem(projectCode,item);
        if(listVO != null){
            /**获取工人信息**/
            listVO.setWorkList(bizProjectScheduleMapper.getWorker(projectCode, item));
            /**获取施工计划**/
            BizProjectSchedule projectSchedule = new BizProjectSchedule();
            projectSchedule.setProjectCode(projectCode);
            projectSchedule.setItem(item);
            List<BizProjectSchedule> scheduleList = bizProjectScheduleMapper.selectBizProjectScheduleList(projectSchedule);
            if(scheduleList.size() > 0){
                scheduleList.stream().forEach(s ->{
                    s.setWorkerList(buildWorkerMapper.getListByScheduleId(s.getId()));
                });
            }
            listVO.setScheduleList(scheduleList);
        }
        return listVO;
    }

    @Override
    public List<BizProjectSchedule> getScheduleNum(String projectCode){
        return bizProjectScheduleMapper.getScheduleNum(projectCode);
    }

    @Override
    public List<BizProjectSchedule> getScheduleListByDate(String dateStr)
    {
        List<BizProjectSchedule> scheduleList = bizProjectScheduleMapper.getScheduleListByDate(dateStr);
        if(scheduleList.size() > 0){
            scheduleList.stream().forEach(schedule ->{
                schedule.setWorkerList(buildWorkerMapper.getListByScheduleId(schedule.getId()));
            });
        }
        return scheduleList;
    }

    @Override
    public List<BizProjectSchedule> getBizProjectScheduleList(BizProjectSchedule bizProjectSchedule)
    {
        return bizProjectScheduleMapper.selectBizProjectScheduleList(bizProjectSchedule);
    }

    @Override
    public List<BizProjectSchedule> getBizProjectScheduleListByWork(String projectCode,Long userId,String item)
    {
        return bizProjectScheduleMapper.getBizProjectScheduleListByWork(projectCode, userId,item);
    }

    @Override
    /**获取当天的施工内容（延期申请使用）**/
    public List<BizProjectSchedule> getScheduleContentList(Long projectId){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return bizProjectScheduleMapper.getScheduleContentList(projectId,sdf.format(new Date()));
    }
}
