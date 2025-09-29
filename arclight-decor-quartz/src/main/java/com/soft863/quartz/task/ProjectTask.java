package com.soft863.quartz.task;

import com.soft863.biz.domain.BizDaysInfo;
import com.soft863.biz.domain.BizSetBuildWorker;
import com.soft863.biz.domain.project.BizBuildCheckRecord;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.service.IBizBuildCheckRecordService;
import com.soft863.biz.service.IBizDaysInfoService;
import com.soft863.biz.service.IBizProjectInfoService;
import com.soft863.biz.service.IBizProjectScheduleService;
import com.soft863.common.config.weixin.ma.WxMaProperties;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.weixin.cp.WxSendMessageUtil;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.service.ISysMessageService;
import com.soft863.system.service.ISysUserService;
import com.soft863.wx.domain.vo.WxMaterialScheduleWarnVO;
import com.soft863.wx.service.IWxClientService;
import com.soft863.wx.service.IWxMaterialEntranceWarnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * 项目任务调度
 *
 * @author
 */
@Component("projectTask")
public class ProjectTask
{
    @Autowired
    private IBizProjectInfoService projectInfoService;
    @Autowired
    private IBizProjectScheduleService projectScheduleService;
    @Autowired
    private IBizBuildCheckRecordService checkRecordService;
    @Autowired
    private IWxMaterialEntranceWarnService warnService;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private IBizDaysInfoService daysInfoService;
    @Autowired
    private IWxClientService clientService;
    @Autowired
    private ISysUserService userService;

    /**服务人员token**/
    @Value("${wxService.token}")
    private String serviceToken;

    @Autowired
    private WxMaProperties properties;

    @Autowired
    private WxSendMessageUtil sendMessageUtil;

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    /**
     * 项目状态变更
     */
    public void setProjectStatus()
    {
        /**获取所有状态为“进行中的项目”**/
        List<BizProjectInfo> infoList = projectInfoService.getProjectListByStatus("1",sdf.format(new Date()));
        if(infoList.size() > 0){
            infoList.stream().forEach(i ->{
                /**判断当前阶段是否已经申请验收**/
                List<BizBuildCheckRecord> recordList = checkRecordService.getCheckInfoStatus(i.getId(),i.getStage());
                if(recordList.size() > 0){
                    /**状态变更为”【类目】验收中“**/
                    i.setStatus("2");
                }
                projectInfoService.setMyProject(i);
            });
        }
    }

    /**
     * 项目进度（阶段）变更
     */
    public void setProjectStage()
    {
        /**获取所有进行中的项目**/
        List<BizProjectInfo> infoList = projectInfoService.getProjectListByStatus("1",null);
        if(infoList.size() > 0){
            infoList.stream().forEach(i ->{
                /**获取当前阶段任务**/
                BizProjectSchedule schedule = projectScheduleService.getScheduleList(i.getProjectCode(), sdf.format(new Date()));
                if(schedule != null){
                    /**获取该项目的阶段数量**/
                    Integer num = projectScheduleService.getScheduleNum(i.getProjectCode()).size();
                    /**变更阶段**/
                    i.setStage(schedule.getItem());
                    /**统计进度**/
                    i.setScheduleValue((Double.parseDouble(schedule.getItem())/num));
                    projectInfoService.setMyProject(i);
                }
            });
        }
    }

    /**
     * 消息进场提醒
     */
    public void getMaterialsWarn()
    {
        /**获取当前时间**/
        Calendar calendar = Calendar.getInstance();
        /**将日期加一天**/
        calendar.add(Calendar.DAY_OF_YEAR, 1);
        String nowDay = sdf.format(calendar.getTime());
        /**施工计划：所有消息提前一天提醒**/
        List<BizProjectSchedule> scheduleList = projectScheduleService.getScheduleListByDate(nowDay);
        if(scheduleList.size() > 0){
            /**发送提醒消息**/
            scheduleList.stream().forEach(s ->{
                /**提醒客户**/
                if(StringUtils.isNotNull(s.getClientPhone())){
                    sendMessage(s,"0",null);
                    /**获取客户openId**/
                    WxClient wxClient = clientService.selectWxClientById(s.getClientId());
                    if(wxClient != null){
                        sendMessageCustomer(wxClient.getOpenId(),"0",s);
                    }
                }
                /**提醒供应商**/
                if(StringUtils.isNotNull(s.getSupperId())){
                    sendMessage(s,"4",null);
                    if(StringUtils.isNotNull(s.getClientPhone())){
                        String accessToken = sendMessageUtil.getAccessToken();
                        /**根据手机号码获取userId**/
                        String toUser = null;
                        try {
                            toUser = sendMessageUtil.getWeChatUserId(accessToken,s.getClientPhone());
                            sendMessageUtil.sendWeChatMessage(toUser,s.getStartDate()+"："+s.getContext(),accessToken);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                /**提醒管家**/
                if(StringUtils.isNotNull(s.getMajordomoId())){
                    sendMessage(s,"1",null);
                    SysUser user = userService.selectUserById(s.getMajordomoId());
                    if(user != null){
                        sendMessageCustomer(user.getOpenId(),"0",s);
                    }
                }
                /**提醒团队负责人**/
                if(StringUtils.isNotNull(s.getOvermanId())){
                    sendMessage(s,"2",null);
                    SysUser user = userService.selectUserById(s.getOvermanId());
                    if(user != null){
                        sendMessageCustomer(user.getOpenId(),"0",s);
                    }
                }
                /**提醒工人**/
                if(StringUtils.isNotNull(s.getWorkerList())){
                    s.getWorkerList().stream().forEach(w ->{
                        sendMessage(s,"3",w);
                        SysUser user = userService.selectUserById(w.getUserId());
                        if(user != null){
                            sendMessageCustomer(user.getOpenId(),"0",s);
                        }
                    });
                }
            });
        }
        /**获取所有未完成的项目**/
        List<BizProjectInfo> infoList = projectInfoService.getProjectListByStatus("4",sdf.format(new Date()));
        if(infoList.size() > 0){
            infoList.stream().forEach(p ->{
                /**获取所有项目的材料进场提醒设置**/
                List<WxMaterialScheduleWarnVO> warnVOList = warnService.getEntranceWarnList(p.getProjectCode());
                if(warnVOList.size() > 0){
                    warnVOList.stream().forEach(s ->{
                        /**求时间差**/
                        Long diff = ChronoUnit.DAYS.between(LocalDate.now(),LocalDate.parse(sdf.format(s.getStartDate())));
                        if(s.getWarnDay() >= diff && (s.getWarnDay() - diff) != 1){
                            /**提醒客户**/
                            if(StringUtils.isNotNull(s.getClientPhone())){
                                sendMessage(s,"0",null);
                            }
                            /**提醒供应商**/
                            if(StringUtils.isNotNull(s.getSupperId())){
                                sendMessage(s,"4",null);
                            }
                            /**提醒管家**/
                            if(StringUtils.isNotNull(s.getMajordomoId())){
                                sendMessage(s,"1",null);
                            }
                            /**提醒团队负责人**/
                            if(StringUtils.isNotNull(s.getOverManId())){
                                sendMessage(s,"2",null);
                            }
                            /**提醒工人**/
                            if(StringUtils.isNotNull(s.getWorkList())){
                                s.getWorkList().stream().forEach(w ->{
                                    sendMessage(s,"3",w);
                                });
                            }
                        }
                    });
                }
            });
        }
    }

    /**发送消息（PC端的消息记录表）**/
    private void sendMessage(BizProjectSchedule s, String type, BizSetBuildWorker w){
        comSendMessage(s.getProjectCode(),type, s.getItem(), s.getContext(), s.getClientId(), s.getMajordomoId());
        SysMessage message = null;
        if(type.equals("2")){
            message.setReceiverId(s.getOvermanId());
        }if(type.equals("3")){
            message.setReceiverId(w.getUserId());
        }if(type.equals("4")){
            message.setReceiverId(s.getSupperId());
        }
        messageService.insertSysMessage(message);
    }

    private void sendMessage(WxMaterialScheduleWarnVO s, String type, BizSetBuildWorker w){
        comSendMessage(s.getProjectCode(),type, s.getItem(), s.getContext(), s.getClientId(), s.getMajordomoId());
        SysMessage message = null;
        if(type.equals("2")){
            message.setReceiverId(s.getMajordomoId());
        }if(type.equals("3")){
            message.setReceiverId(w.getUserId());
        }if(type.equals("4")){
            message.setReceiverId(s.getSupperId());
        }
        messageService.insertSysMessage(message);
    }

    private void comSendMessage(String projectCode,String type, String item, String context, Long clientId, Long majordomoId) {
        SysMessage message = new SysMessage();
        message.setSender(0L);
        message.setTitle(item);
        message.setContent(context);
        message.setType(type);
        message.setProjectCode(projectCode);
        if(type.equals("0")){
            message.setReceiverId(clientId);
        }
        if(type.equals("1")){
            message.setReceiverId(majordomoId);
        }
    }

    /**
     * 发送消息至微信小程序
     * @param openId 微信openId
     * @param type 0:客户端 1：服务人员端
     * @return
     */
    public AjaxResult sendMessageCustomer(String openId,String type,BizProjectSchedule schedule)
    {
        /**模版id**/
        String templateId = "1111";
        /**获取token**/
        String token;
        if(type.equals("0")){
            token = properties.getConfigs().get(0).getToken();
        }else {
            token = serviceToken;
        }
        /**发送消息url**/
        String url = "https://api.weixin.qq.com/cgi-bin/message/subscribe/send?access_token=" + token;
        Map<String, Object> map = new HashMap<>();
        /**设置需要传递的信息**/
        if(StringUtils.isNotNull(schedule)){
            //TODO /**设置需要传递的信息**/
            map.put("内容",schedule.getContext());
        }
        /**发送消息**/
        sendMessageUtil.sendWxMessage(url,map,openId,templateId);
        return AjaxResult.success();
    }

    /**
     * 添加天表数据
     */
    public void setDays(){
        System.err.println("定时任务，添加天数据*********我进来了！！！！");
        Date date = new Date();
        String day = sdf.format(date);
        /**判断当天数据是否存在**/
        BizDaysInfo daysInfo = daysInfoService.getDaysInfo(day);
        if(daysInfo == null){
            BizDaysInfo bizDaysInfo = new BizDaysInfo();
            bizDaysInfo.setDays(date);
            daysInfoService.insertBizDaysInfo(bizDaysInfo);
        }
    }
}
