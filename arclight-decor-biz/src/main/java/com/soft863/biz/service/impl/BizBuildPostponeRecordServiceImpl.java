package com.soft863.biz.service.impl;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.biz.domain.BizCalendarConfig;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.vo.BizBuildScheduleVO;
import com.soft863.biz.mapper.BizCalendarConfigMapper;
import com.soft863.biz.mapper.BizProjectInfoMapper;
import com.soft863.biz.mapper.BizProjectScheduleMapper;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.enums.MessageTargetUserType;
import com.soft863.common.enums.MessageTemplateEnum;
import com.soft863.common.enums.MessageType;
import com.soft863.common.enums.WeiXinMpType;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.PostponeDateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.service.IPush;
import com.soft863.system.service.ISysMessageService;
import com.soft863.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft863.biz.mapper.BizBuildPostponeRecordMapper;
import com.soft863.biz.domain.project.BizBuildPostponeRecord;
import com.soft863.biz.service.IBizBuildPostponeRecordService;

/**
 * 项目管理_项目延期记录Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildPostponeRecordServiceImpl implements IBizBuildPostponeRecordService
{
    @Autowired
    private BizBuildPostponeRecordMapper bizBuildPostponeRecordMapper;
    @Autowired
    private BizProjectScheduleMapper scheduleMapper;
    @Autowired
    private BizCalendarConfigMapper calendarConfigMapper;
    @Autowired
    private BizProjectInfoMapper projectInfoMapper;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IPush push;

    /**
     * 查询项目管理_项目延期记录
     *
     * @param id 项目管理_项目延期记录主键
     * @return 项目管理_项目延期记录
     */
    @Override
    public BizBuildPostponeRecord selectBizBuildPostponeRecordById(Long id)
    {
        return bizBuildPostponeRecordMapper.selectBizBuildPostponeRecordById(id);
    }

    /**
     * 查询项目管理_项目延期记录列表
     *
     * @param bizBuildPostponeRecord 项目管理_项目延期记录
     * @return 项目管理_项目延期记录
     */
    @Override
    public List<BizBuildPostponeRecord> selectBizBuildPostponeRecordList(BizBuildPostponeRecord bizBuildPostponeRecord)
    {
        return bizBuildPostponeRecordMapper.selectBizBuildPostponeRecordList(bizBuildPostponeRecord);
    }

    /**
     * 新增项目管理_项目延期记录
     *
     * @param bizBuildPostponeRecord 项目管理_项目延期记录
     * @return 结果
     */
    @Override
    public int insertBizBuildPostponeRecord(BizBuildPostponeRecord bizBuildPostponeRecord)
    {
        /**获取本项目中未审批通过的延期**/
        BizBuildPostponeRecord postponeRecord = new BizBuildPostponeRecord();
        postponeRecord.setProjectId(bizBuildPostponeRecord.getProjectId());
        postponeRecord.setStatus("0");
        List<BizBuildPostponeRecord> recordList = bizBuildPostponeRecordMapper.selectBizBuildPostponeRecordList(postponeRecord);
        if(recordList.size() > 0){
            return -1;
        }
        EntityUtils.setCreate(bizBuildPostponeRecord);
        int res = bizBuildPostponeRecordMapper.insertBizBuildPostponeRecord(bizBuildPostponeRecord);
        if(res > 0){
            /**施工排期延期**/
            setPostpone(bizBuildPostponeRecord,"0");
            BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(bizBuildPostponeRecord.getProjectId());
            /**通知管家**/
            if(projectInfo != null && StringUtils.isNotNull(projectInfo.getUserId())){
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("项目延期申请");
                message.setContent("您的项目有延期申请，请及时确认！项目名称："+projectInfo.getProjectName());
                message.setType("1");
                message.setProjectCode(projectInfo.getProjectCode());
                message.setReceiverId(projectInfo.getUserId());
                messageService.insertSysMessage(message);
                /**微信小程序通知**/
                push.push(getPushVo(projectInfo));
            }
        }
        return res;
    }

    /**
     * 修改项目管理_项目延期记录
     *
     * @param bizBuildPostponeRecord 项目管理_项目延期记录
     * @return 结果
     */
    @Override
    public int updateBizBuildPostponeRecord(BizBuildPostponeRecord bizBuildPostponeRecord)
    {
        EntityUtils.setUpdate(bizBuildPostponeRecord);
        int res = bizBuildPostponeRecordMapper.updateBizBuildPostponeRecord(bizBuildPostponeRecord);
        /**延期审批通过，所有施工日期顺延**/
        if(res > 0){
            BizBuildPostponeRecord postponeRecord = bizBuildPostponeRecordMapper.selectBizBuildPostponeRecordById(bizBuildPostponeRecord.getId());
            if(postponeRecord != null){
                BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(postponeRecord.getProjectId());
                if(bizBuildPostponeRecord.getStatus().equals("2")){
                    /**审批通过通知客户和团队负责人**/
                    if(projectInfo != null){
                        if(StringUtils.isNotNull(projectInfo.getClientId())){
                            SysMessage message = new SysMessage();
                            message.setSender(0L);
                            message.setTitle("项目延期申请审核通过");
                            message.setContent("您的项目延期申请已确认。项目名称："+projectInfo.getProjectName());
                            message.setType("0");
                            message.setProjectCode(projectInfo.getProjectCode());
                            message.setReceiverId(projectInfo.getClientId());
                            messageService.insertSysMessage(message);
                            /**微信小程序通知**/
                            push.push(getPushTeamResult(projectInfo,"0"));
                        }if(StringUtils.isNotNull(projectInfo.getLeaderId())){
                            SysMessage message = new SysMessage();
                            message.setSender(0L);
                            message.setTitle("项目延期申请审核通过");
                            message.setContent("您的项目延期申请已确认。项目名称："+projectInfo.getProjectName());
                            message.setType("2");
                            message.setProjectCode(projectInfo.getProjectCode());
                            message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
                            messageService.insertSysMessage(message);
                            /**微信小程序通知**/
                            push.push(getPushTeamResult(projectInfo,"2"));
                        }
                    }
                    /**异步处理延期施工排期**/
                    ExecutorService executor = Executors.newFixedThreadPool(1);
                    Runnable task = () -> {
                        /**施工排期延期**/
                        setPostpone(bizBuildPostponeRecord,"1");
                    };
                    executor.execute(task);
                    executor.shutdown();
                }else {
                    /**审批通过通知客户和团队负责人**/
                    if(projectInfo != null){
                        if(StringUtils.isNotNull(projectInfo.getLeaderId())){
                            SysMessage message = new SysMessage();
                            message.setSender(0L);
                            message.setTitle("项目延期申请审核");
                            message.setContent("您的项目延期申请未通过。项目名称："+projectInfo.getProjectName());
                            message.setType("2");
                            message.setProjectCode(projectInfo.getProjectCode());
                            message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
                            messageService.insertSysMessage(message);
                            /**微信小程序通知**/
                            push.push(getPushTeamResult(projectInfo,"3"));
                        }
                    }
                }
            }
        }
        return res;
    }

    /**
     * 批量删除项目管理_项目延期记录
     *
     * @param ids 需要删除的项目管理_项目延期记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildPostponeRecordByIds(Long[] ids)
    {
        return bizBuildPostponeRecordMapper.deleteBizBuildPostponeRecordByIds(ids);
    }

    /**
     * 删除项目管理_项目延期记录信息
     *
     * @param id 项目管理_项目延期记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildPostponeRecordById(Long id)
    {
        return bizBuildPostponeRecordMapper.deleteBizBuildPostponeRecordById(id);
    }

    /**
     * 施工排期延期
     * @param bizBuildPostponeRecord
     * @param type 0:新增，只修改一条数据；1：审批，同步全部数据
     */
    public void setPostpone(BizBuildPostponeRecord bizBuildPostponeRecord,String type){
        /**获取项目延期时长**/
        int postDay;
        BizBuildPostponeRecord record = bizBuildPostponeRecordMapper.selectBizBuildPostponeRecordById(bizBuildPostponeRecord.getId());
        if(record != null){
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            /**延期开始时间**/
            String startDate = sdf.format(record.getCreateTime());
            Date date = new Date();
            try {
                date = sdf.parse(startDate);
            }catch (Exception e){
                e.getMessage();
            }
            postDay = record.getPostponeDay();
            /**获取所有需要顺延的施工排期**/
            List<BizProjectSchedule> scheduleList;
            if(type.equals("0")){
                /**获取申请的数据**/
                scheduleList = scheduleMapper.getScheduleListByPostId(record.getProjectId(),bizBuildPostponeRecord.getScheduleId(),startDate);
            }else {
                /**获取所有数据**/
                scheduleList = scheduleMapper.getScheduleListByPostId(record.getProjectId(),null,startDate);
            }
            if(scheduleList.size() > 0){
                /**节假日集合**/
                Set<LocalDate> holidays = new HashSet<>();
                /**调休日集合**/
                Set<LocalDate> workWeekends = new HashSet<>();
                /**获取日历信息**/
                List<BizCalendarConfig> configList = calendarConfigMapper.getCalendarList(startDate);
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
                /**获取每一施工内容延期后的日期**/
                int finalPostDay = postDay;
                Date finalDate = date;
                scheduleList.stream().forEach(s ->{
                    /**施工开始日期**/
                    LocalDate startLocalDate = s.getStartDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    LocalDate endLocalDate = s.getEndDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    s.setUpdateBy("管理员");
                    s.setUpdateTime(new Date());
                    if(finalDate.getTime() < s.getStartDate().getTime()){
                        /**延期后的开始时间**/
                        LocalDate nowStartDate = PostponeDateUtils.addWorkDays(startLocalDate, finalPostDay,holidays,workWeekends);
                        if(type.equals("0")){
                            s.setDelayStartDate(Date.from(nowStartDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                        }else {
                            s.setStartDate(Date.from(nowStartDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                        }
                    }else {
                        s.setDelayStartDate(s.getStartDate());
                    }
                    /**延期后的结束时间**/
                    LocalDate nowEndDate = PostponeDateUtils.addWorkDays(endLocalDate, finalPostDay,holidays,workWeekends);
                    if(type.equals("0")){
                        s.setDelayEndDate(Date.from(nowEndDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                    }else {
                        s.setEndDate(Date.from(nowEndDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                    }
                    /**更新原工期**/
                    s.setOldStartDate(s.getStartDate());
                    s.setOldEndDate(s.getEndDate());
                    scheduleMapper.updateBizProjectSchedule(s);
                });
            }
            /**审批完结，更新项目结束工期**/
            if(type.equals("1")){
                /**获取最新的项目结束日期**/
                BizProjectInfo projectInfo = projectInfoMapper.selectBizProjectInfoById(record.getProjectId());
                if(projectInfo != null){
                    BizBuildScheduleVO scheduleVO = scheduleMapper.getBuildDateByItem(null,projectInfo.getProjectCode());
                    if(scheduleVO != null){
                        /**修改项目结束工期**/
                        projectInfoMapper.updateProjectEndDate(record.getProjectId(),scheduleVO.getEndDate());
                    }
                }
            }
        }
    }

    /**
     * 消息_项目验收申请
     * @param projectInfo
     * @return
     */
    private PushVo getPushVo(BizProjectInfo projectInfo) {
        SysUser user = userService.selectUserById(projectInfo.getUserId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_TO_AUDIT_Service).senderId(user.getUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing10", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("phrase4", "延期申请")
                , new WxMaSubscribeMessage.MsgData("thing3", "您的项目有延期申请，请及时确认")
                , new WxMaSubscribeMessage.MsgData("thing8", SecurityUtils.getNickName())
                , new WxMaSubscribeMessage.MsgData("time9", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.MAJORDOMO, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 消息_项目延期审核结果
     * @param projectInfo
     * @return
     */
    private PushVo getPushTeamResult(BizProjectInfo projectInfo,String type) {
        SysUser user = null;
        if(type.equals("0")){
            user = userService.getClientInfo(projectInfo.getClientId());
        }else {
            if(StringUtils.isNotNull(projectInfo.getLeaderId())){
                user = userService.selectUserById(Long.parseLong(projectInfo.getLeaderId()));
            }
        }
        PushVo pushVo = null;
        if(type.equals("0")){
            if(StringUtils.isNotNull(projectInfo.getLeaderId())){
                pushVo = PushVo.builder()
                        .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_AUDIT_RESULT).senderId(user.getUserId())
                        .build();
            }
        }else {
            pushVo = PushVo.builder()
                    .templateEnum(MessageTemplateEnum.PROJECT_CHECK_APPLY_AUDIT_RESULT_Service).senderId(user.getUserId())
                    .build();
        }
        List<WxMaSubscribeMessage.MsgData> dataList;
        if(type.equals("3")){
            dataList = Arrays.asList(
                    new WxMaSubscribeMessage.MsgData("thing11", projectInfo.getProjectName())
                    , new WxMaSubscribeMessage.MsgData("thing2", "项目延期申请审核")
                    , new WxMaSubscribeMessage.MsgData("thing3", "您的项目延期申请未通过")
                    , new WxMaSubscribeMessage.MsgData("date5", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
            );
        }else {
            dataList = Arrays.asList(
                    new WxMaSubscribeMessage.MsgData("thing11", projectInfo.getProjectName())
                    , new WxMaSubscribeMessage.MsgData("thing2", "项目延期申请审核")
                    , new WxMaSubscribeMessage.MsgData("thing3", "您的项目延期申请已确认")
                    , new WxMaSubscribeMessage.MsgData("date5", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
            );
        }
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList;
        if(type.equals("0")){
            targetUserInfoList = Collections.singletonList(
                    new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.MINI_APP_MESSAGE))
            );
        }else {
            targetUserInfoList = Collections.singletonList(
                    new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.FOREMAN, Arrays.asList(MessageType.MINI_APP_MESSAGE))
            );
        }
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }
}
