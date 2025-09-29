package com.soft863.biz.service.impl;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.alibaba.fastjson2.JSON;
import com.github.pagehelper.PageInfo;
import com.soft863.biz.domain.*;
import com.soft863.biz.domain.response.BizMeasureHouseOfferDetailVO;
import com.soft863.biz.domain.vo.WxArchitectTaskListVO;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.IBizArchitectAppointConfigService;
import com.soft863.biz.service.IBizMeasureHouseAppointService;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.*;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.PageUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.minio.MinioUtils;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.mapper.SysDictDataMapper;
import com.soft863.system.mapper.SysUserMapper;
import com.soft863.system.service.IPush;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 量房预约Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@Service
public class BizMeasureHouseAppointServiceImpl implements IBizMeasureHouseAppointService {
    private final static Logger logger = LoggerFactory.getLogger(BizMeasureHouseAppointServiceImpl.class);
    @Resource
    private BizMeasureHouseAppointMapper bizMeasureHouseAppointMapper;

    @Resource
    private BizMeasureHouseAppointConfigMapper bizMeasureHouseAppointConfigMapper;

    @Autowired
    private IBizArchitectAppointConfigService bizArchitectAppointConfigService;

    @Resource
    private BizMeasureHouseCostMapper bizMeasureHouseCostMapper;
    @Resource
    private BizMeasureHouseClockInMapper bizMeasureHouseClockInMapper;
    @Resource
    private BizMeasureHouseContractFileMapper bizMeasureHouseContractFileMapper;
    @Resource
    private BizMeasureHouseOfferDetailMapper bizMeasureHouseOfferDetailMapper;

    @Resource
    private SysDictDataMapper dictDataMapper;

    @Resource
    private SysSupplierMapper supplierMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private WxClientAddressMapper wxClientAddressMapper;
    @Autowired
    private IPush push;

    @Value("${role.architect:}")
    private String architect;

    @Value("${minio.endpoint}")
    private String minioPoint;

    @Autowired
    private MinioUtils minioUtils;

    /**
     * 查询量房预约
     *
     * @param id 量房预约主键
     * @return 量房预约
     */
    @Override
    public BizMeasureHouseAppoint selectBizMeasureHouseAppointById(Long id) {
        BizMeasureHouseAppoint bizMeasureHouseAppoint = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointDetail(id);
        //打卡记录
        BizMeasureHouseClockIn bizMeasureHouseClockIn = new BizMeasureHouseClockIn();
        bizMeasureHouseClockIn.setAppointId(id);
        List<BizMeasureHouseClockIn> clockInList = bizMeasureHouseClockInMapper.selectBizMeasureHouseClockInList(bizMeasureHouseClockIn);
        bizMeasureHouseAppoint.setClockInList(clockInList);
        if (!CollectionUtils.isEmpty(clockInList)) {
            bizMeasureHouseAppoint.setMeasureTime(clockInList.get(clockInList.size() - 1).getCreateTime());
        }
        //合同
        bizMeasureHouseAppoint.setContractFileList(bizMeasureHouseContractFileMapper.selectListByAppointId(id));
        //详细报价
        bizMeasureHouseAppoint.setOfferDetailList(bizMeasureHouseOfferDetailMapper.selectListByAppointId(id));
        return bizMeasureHouseAppoint;
    }

    /**
     * 查询量房预约列表
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 量房预约
     */
    @Override
    public List<BizMeasureHouseAppoint> selectBizMeasureHouseAppointList(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        //设计师只能看自己的
        if (SecurityUtils.haveRole(architect)) {
            bizMeasureHouseAppoint.setArchitectUserId(SecurityUtils.getUserId());
        }
        List<BizMeasureHouseAppoint> appointList = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointList(bizMeasureHouseAppoint);
        if (CollectionUtils.isEmpty(appointList)) {
            return appointList;
        }
        List<BizMeasureHouseContractFile> bizMeasureHouseContractFiles = bizMeasureHouseContractFileMapper.selectListByAppointIdList(appointList.stream().map(BizMeasureHouseAppoint::getId).collect(Collectors.toList()));
        Map<Long, List<BizMeasureHouseContractFile>> fileMap = bizMeasureHouseContractFiles.stream().collect(Collectors.groupingBy(BizMeasureHouseContractFile::getAppointId));
        appointList.forEach(p -> p.setContractFileList(fileMap.getOrDefault(p.getId(), new ArrayList<>())));
        return appointList;
    }

    /**
     * 客户获取量房预约列表
     *
     * @return
     */
    @Override
    public List<BizMeasureHouseAppoint> clientGetList() {
        BizMeasureHouseAppoint bizMeasureHouseAppoint = new BizMeasureHouseAppoint();
        bizMeasureHouseAppoint.setClientId(SecurityUtils.getLoginUser().getClientId());
        return bizMeasureHouseAppointMapper.getBizMeasureHouseAppointList(bizMeasureHouseAppoint);
    }

    /**
     * 设计师任务列表
     *
     * @return
     */
    @Override
    public WxArchitectTaskListVO taskList(Long userId,String status) {
        if(StringUtils.isNull(userId)){
            userId = SecurityUtils.getUserId();
        }
        //获取数量
        WxArchitectTaskListVO wxArchitectTaskListVO = bizMeasureHouseAppointMapper.selectCountByArchitectUserId(userId);
        PageUtils.startPage();
        BizMeasureHouseAppoint bizMeasureHouseAppoint = new BizMeasureHouseAppoint();
        bizMeasureHouseAppoint.setArchitectUserId(userId);
        bizMeasureHouseAppoint.setStatus(status);
        List<BizMeasureHouseAppoint> list = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointList(bizMeasureHouseAppoint);
        //获取分页列表
        TableDataInfo rspData = new TableDataInfo();
        rspData.setRows(list);
        rspData.setTotal(new PageInfo(list).getTotal());
        wxArchitectTaskListVO.setDataInfo(rspData);
        return wxArchitectTaskListVO;
    }

    /**
     * 详细报价
     *
     * @param appointId
     * @return
     */
    @Override
    public List<BizMeasureHouseOfferDetailVO> detailOffer(Long appointId) {
        return bizMeasureHouseOfferDetailMapper.selectByAppointId(appointId);
    }

    /**
     * 新增量房预约
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizMeasureHouseAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        //校验是否可以预约
        verifyBeforeAppoint(bizMeasureHouseAppoint);
        //生成量房预约编号
        bizMeasureHouseAppoint.setAppointNo(getAppointNo());
        bizMeasureHouseAppoint.setClientId(SecurityUtils.getLoginUser().getClientId());
        //设置量房费用
        bizMeasureHouseAppoint.setMeasureCost(bizMeasureHouseCostMapper.selectBizMeasureHouseCostList(new BizMeasureHouseCost()).get(0).getMeasureCost());
        //设置预约时间配置
        BizMeasureHouseAppointConfig appointConfig = bizMeasureHouseAppointConfigMapper.selectBizMeasureHouseAppointConfigById(bizMeasureHouseAppoint.getAppointConfigId());
        if (appointConfig == null || String.valueOf(Constants.NUM_ZERO).equals(appointConfig.getStatus())) {
            throw new ServiceException("预约失败,预约时间配置不存在");
        }
        bizMeasureHouseAppoint.setStartTime(appointConfig.getStartTime());
        bizMeasureHouseAppoint.setEndTime(appointConfig.getEndTime());
        bizMeasureHouseAppoint.setTimePeriodType(appointConfig.getTimePeriodType());
        EntityUtils.setCreate(bizMeasureHouseAppoint);
        int result = bizMeasureHouseAppointMapper.insertBizMeasureHouseAppoint(bizMeasureHouseAppoint);
        if (result > 0) {
            //发送消息
            appointSuccessPush(bizMeasureHouseAppoint);
        }
        return result;
    }

    /**
     * 预约成功发送消息
     * 给客户保存站内消息,发送小程序消息
     * 给设计师保存站内消息,发送小程序消息
     *
     * @param bizMeasureHouseAppoint
     */
    private void appointSuccessPush(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        try {
            SysUser architectUser = sysUserMapper.selectUserByUserId(bizMeasureHouseAppoint.getArchitectUserId());
            WxClient wxClient = wxClientAddressMapper.selectClientByClientId(bizMeasureHouseAppoint.getClientId());
            //给客户发消息
            push.push(getAppointSuccessClientPushVo(bizMeasureHouseAppoint, architectUser, wxClient));
            //给设计师发消息
            push.push(getAppointSuccessArchitectPushVo(bizMeasureHouseAppoint, architectUser, wxClient));
        } catch (Exception e) {
            logger.error("量房预约成功后发送消息失败,预约信息:{}", JSON.toJSONString(bizMeasureHouseAppoint), e);
        }

    }

    /**
     * 获取预约成功通知_客户发消息参数
     *
     * @param bizMeasureHouseAppoint
     * @param architectUser
     * @param wxClient
     * @return
     */
    private PushVo getAppointSuccessClientPushVo(BizMeasureHouseAppoint bizMeasureHouseAppoint, SysUser architectUser, WxClient wxClient) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.APPOINT_SUCCESS_CLIENT).senderId(bizMeasureHouseAppoint.getClientId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("name1", architectUser.getNickName())
                , new WxMaSubscribeMessage.MsgData("phone_number2", architectUser.getPhonenumber())
                , new WxMaSubscribeMessage.MsgData("data3", String.format("%s %s-%s", bizMeasureHouseAppoint.getAppointDate().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD))
                        , bizMeasureHouseAppoint.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm")), bizMeasureHouseAppoint.getEndTime().format(DateTimeFormatter.ofPattern("HH:mm"))))
                , new WxMaSubscribeMessage.MsgData("thing4", bizMeasureHouseAppoint.getAddress())
                , new WxMaSubscribeMessage.MsgData("phrase5", "上门量房")
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(wxClient.getOpenId(), wxClient.getId(), wxClient.getPhone(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.NOTICE, MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 获取预约成功通知_设计师发消息参数
     *
     * @param bizMeasureHouseAppoint
     * @param architectUser
     * @param wxClient
     * @return
     */
    private PushVo getAppointSuccessArchitectPushVo(BizMeasureHouseAppoint bizMeasureHouseAppoint, SysUser architectUser, WxClient wxClient) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.APPOINT_SUCCESS_ARCHITECT).senderId(bizMeasureHouseAppoint.getClientId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("name1", wxClient.getNickName())
                , new WxMaSubscribeMessage.MsgData("phone_number2", wxClient.getPhone())
                , new WxMaSubscribeMessage.MsgData("data3", String.format("%s %s-%s", bizMeasureHouseAppoint.getAppointDate().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD))
                        , bizMeasureHouseAppoint.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm")), bizMeasureHouseAppoint.getEndTime().format(DateTimeFormatter.ofPattern("HH:mm"))))
                , new WxMaSubscribeMessage.MsgData("thing4", bizMeasureHouseAppoint.getAddress())
                , new WxMaSubscribeMessage.MsgData("phrase5", "上门量房")
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(architectUser.getOpenId(), architectUser.getUserId(), architectUser.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.ARCHITECT, Arrays.asList(MessageType.NOTICE, MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 预约取消发送消息
     * 给客户保存站内消息,发送小程序消息
     * 给设计师保存站内消息,发送小程序消息
     *
     * @param bizMeasureHouseAppoint
     */
    private void appointCancelPush(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        try {
            SysUser architectUser = sysUserMapper.selectUserByUserId(bizMeasureHouseAppoint.getArchitectUserId());
            WxClient wxClient = wxClientAddressMapper.selectClientByClientId(bizMeasureHouseAppoint.getClientId());
            //给客户发消息
            push.push(getAppointCancelClientPushVo(bizMeasureHouseAppoint, architectUser, wxClient));
            //给设计师发消息
            push.push(getAppointCancelArchitectPushVo(bizMeasureHouseAppoint, architectUser, wxClient));
        } catch (Exception e) {
            logger.error("量房预约取消后发送消息失败,预约信息:{}", JSON.toJSONString(bizMeasureHouseAppoint), e);
        }
    }

    /**
     * 获取预约取消通知_客户发消息参数
     *
     * @param bizMeasureHouseAppoint
     * @param architectUser
     * @param wxClient
     * @return
     */
    private PushVo getAppointCancelClientPushVo(BizMeasureHouseAppoint bizMeasureHouseAppoint, SysUser architectUser, WxClient wxClient) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.APPOINT_CANCEL_CLIENT).senderId(bizMeasureHouseAppoint.getClientId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing1", String.format("量房_%s %s-%s", bizMeasureHouseAppoint.getAppointDate().format(DateTimeFormatter.ofPattern("MM/dd"))
                        , bizMeasureHouseAppoint.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm")), bizMeasureHouseAppoint.getEndTime().format(DateTimeFormatter.ofPattern("HH:mm"))))
                , new WxMaSubscribeMessage.MsgData("time3", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
                , new WxMaSubscribeMessage.MsgData("name4", architectUser.getNickName())
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(wxClient.getOpenId(), wxClient.getId(), wxClient.getPhone(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.NOTICE, MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 获取预约取消通知_设计师发消息参数
     *
     * @param bizMeasureHouseAppoint
     * @param architectUser
     * @param wxClient
     * @return
     */
    private PushVo getAppointCancelArchitectPushVo(BizMeasureHouseAppoint bizMeasureHouseAppoint, SysUser architectUser, WxClient wxClient) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.APPOINT_CANCEL_ARCHITECT).senderId(bizMeasureHouseAppoint.getClientId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing1", String.format("量房_%s %s-%s", bizMeasureHouseAppoint.getAppointDate().format(DateTimeFormatter.ofPattern("MM/dd"))
                        , bizMeasureHouseAppoint.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm")), bizMeasureHouseAppoint.getEndTime().format(DateTimeFormatter.ofPattern("HH:mm"))))
                , new WxMaSubscribeMessage.MsgData("time3", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
                , new WxMaSubscribeMessage.MsgData("name4", wxClient.getNickName())
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(architectUser.getOpenId(), architectUser.getUserId(), architectUser.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.ARCHITECT, Arrays.asList(MessageType.NOTICE, MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 量房完成发送消息
     * 给客户保存站内消息,发送小程序消息
     * 给设计师保存站内消息,发送小程序消息
     *
     * @param bizMeasureHouseAppoint
     */
    private void appointCompletePush(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        try {
            SysUser architectUser = sysUserMapper.selectUserByUserId(bizMeasureHouseAppoint.getArchitectUserId());
            WxClient wxClient = wxClientAddressMapper.selectClientByClientId(bizMeasureHouseAppoint.getClientId());
            //给客户发消息
            push.push(getAppointCompleteClientPushVo(bizMeasureHouseAppoint, architectUser, wxClient));
            //给设计师发消息
            push.push(getAppointCompleteArchitectPushVo(bizMeasureHouseAppoint, architectUser));
        } catch (Exception e) {
            logger.error("量房预约完成后发送消息失败,预约信息:{}", JSON.toJSONString(bizMeasureHouseAppoint), e);
        }

    }

    /**
     * 获取量房完成通知_客户发消息参数
     *
     * @param bizMeasureHouseAppoint
     * @param architectUser
     * @param wxClient
     * @return
     */
    private PushVo getAppointCompleteClientPushVo(BizMeasureHouseAppoint bizMeasureHouseAppoint, SysUser architectUser, WxClient wxClient) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.MEASURE_COMPLETE_CLIENT).senderId(bizMeasureHouseAppoint.getArchitectUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing1", "上门量房")
                , new WxMaSubscribeMessage.MsgData("thing10", bizMeasureHouseAppoint.getAddress())
                , new WxMaSubscribeMessage.MsgData("time2", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
                , new WxMaSubscribeMessage.MsgData("thing5", architectUser.getNickName())
                , new WxMaSubscribeMessage.MsgData("phone_number6", architectUser.getPhonenumber())
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(wxClient.getOpenId(), wxClient.getId(), wxClient.getPhone(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.NOTICE, MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 获取量房完成通知_设计师发消息参数
     *
     * @param bizMeasureHouseAppoint
     * @param architectUser
     * @return
     */
    private PushVo getAppointCompleteArchitectPushVo(BizMeasureHouseAppoint bizMeasureHouseAppoint, SysUser architectUser) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.MEASURE_COMPLETE_ARCHITECT).senderId(bizMeasureHouseAppoint.getArchitectUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing1", "上门量房")
                , new WxMaSubscribeMessage.MsgData("thing10", bizMeasureHouseAppoint.getAddress())
                , new WxMaSubscribeMessage.MsgData("time2", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(architectUser.getOpenId(), architectUser.getUserId(), architectUser.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.ARCHITECT, Arrays.asList(MessageType.NOTICE, MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    /**
     * 生成量房预约编号 量房预约编号=A+年月日时+用户id后4位+2位流水号
     *
     * @return
     */
    private String getAppointNo() {
        LocalDateTime time = LocalDateTime.now().withMinute(0).withSecond(0).withNano(0);
        Long count = bizMeasureHouseAppointMapper.selectCount(time, time.plusHours(1));
        return String.format(CodeFormatEnum.APPOINT_NO.getCode(), time.format(DateTimeFormatter.ofPattern(DateUtils.YYYYMMDDHH)), SecurityUtils.getLoginUser().getClientId(), count + 1);
    }

    /**
     * 预约校验
     *
     * @param bizMeasureHouseAppoint
     */
    private void verifyBeforeAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        if (bizMeasureHouseAppoint.getAppointDate() == null || bizMeasureHouseAppoint.getAppointDate().isBefore(LocalDate.now())) {
            throw new ServiceException("预约失败,预约时间不能早于当天");
        }
        //校验设计师是否开启预约
        List<BizArchitectAppointConfig> architectAppointConfigs = getBizArchitectAppointConfigs(bizMeasureHouseAppoint.getAppointDate(), bizMeasureHouseAppoint.getAppointDate(), bizMeasureHouseAppoint.getArchitectUserId());
        if (CollectionUtils.isEmpty(architectAppointConfigs) || String.valueOf(Constants.NUM_ZERO).equals(architectAppointConfigs.get(0).getStatus())) {
            throw new ServiceException("预约失败,设计师未开启当天的预约");
        }
        //校验设计师在当前预约日期的时间段是否已约满
        Integer exist = bizMeasureHouseAppointMapper.existByParam(bizMeasureHouseAppoint);
        if (exist != null) {
            throw new ServiceException("预约失败,该时间段已约满");
        }
    }

    /**
     * 获取设计师时间范围内预约配置列表
     *
     * @param startDate
     * @param endDate
     * @param architectUserId
     * @return
     */
    private List<BizArchitectAppointConfig> getBizArchitectAppointConfigs(LocalDate startDate, LocalDate endDate, Long architectUserId) {
        BizArchitectAppointConfig bizArchitectAppointConfig = new BizArchitectAppointConfig();
        bizArchitectAppointConfig.setAppointDateStart(startDate);
        bizArchitectAppointConfig.setAppointDateEnd(endDate);
        bizArchitectAppointConfig.setArchitectUserId(architectUserId);
        return bizArchitectAppointConfigService.getBizArchitectAppointConfigs(bizArchitectAppointConfig);
    }

    /**
     * 修改量房预约
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizMeasureHouseAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        BizMeasureHouseAppoint appoint = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointById(bizMeasureHouseAppoint.getId());
        if (appoint == null) {
            throw new ServiceException("操作失败,数据不存在");
        }
//        Long userId = SecurityUtils.getUserId();
//        if (!userId.equals(appoint.getArchitectUserId())) {
//            throw new ServiceException("操作失败,非本设计师的预约,不能操作");
//        }
        if (appoint.getStatus().equals(MeasureHouseAppointStatusEnum.HAS_CANCEL.getCode())) {
            throw new ServiceException("操作失败,量房预约已取消");
        }
        //是否是上传户型图
        boolean uploadFloorPlan = StringUtils.isNotEmpty(bizMeasureHouseAppoint.getFloorPlan());
        //状态进行中时上传户型图,状态变为已完成
        boolean completeFlag = uploadFloorPlan && MeasureHouseAppointStatusEnum.UNDER_WAY.getCode().equals(appoint.getStatus());
        //上传户型图
        if (uploadFloorPlan) {
            if (!(MeasureHouseAppointStatusEnum.UNDER_WAY.getCode().equals(appoint.getStatus()) || MeasureHouseAppointStatusEnum.HAS_MEASURE.getCode().equals(appoint.getStatus()))) {
                throw new ServiceException("操作失败,量房状态为进行中/已量房才能上传户型图");
            }
            //上传户型图,状态变为已量房
            bizMeasureHouseAppoint.setStatus(MeasureHouseAppointStatusEnum.HAS_MEASURE.getCode());
        } else {
            if (!MeasureHouseAppointStatusEnum.HAS_MEASURE.getCode().equals(appoint.getStatus())) {
                throw new ServiceException("操作失败,还未上传户型图,不能上传平面图/施工图/效果图");
            }
        }
        EntityUtils.setUpdate(bizMeasureHouseAppoint);
        int result = bizMeasureHouseAppointMapper.updateBizMeasureHouseAppoint(bizMeasureHouseAppoint);
        if (result > 0 && completeFlag) {
            //发送消息
            appointCompletePush(bizMeasureHouseAppoint);
        }
        return result;
    }

    /**
     * 获取设计师预约情况列表
     *
     * @param architectUserId
     * @return
     */
    @Override
    public List<BizArchitectAppointConfig> architectAppointList(Long architectUserId) {
        //时间范围取当天-下下周当天(当前日期+14天)
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(14);
        return architectAppointList(architectUserId, today, endDate);
    }

    /**
     * 获取指定日期范围设计师预约情况列表
     *
     * @param architectUserId
     * @param startDate
     * @param endDate
     * @return
     */
    private List<BizArchitectAppointConfig> architectAppointList(Long architectUserId, LocalDate startDate, LocalDate endDate) {
        //获取设计师时间范围内预约配置列表
        List<BizArchitectAppointConfig> configList = getBizArchitectAppointConfigs(startDate, endDate, architectUserId);
        //获取设计师时间范围内已约满的日期列表
        List<LocalDate> appointDateList = bizMeasureHouseAppointMapper.selectAppointDateList(startDate, endDate, architectUserId);
        if (CollectionUtils.isEmpty(appointDateList)) {
            return configList;
        }
        for (BizArchitectAppointConfig config : configList) {
            if (appointDateList.contains(config.getAppointDate())) {
                config.setStatus(String.valueOf(Constants.NUM_TWO));
            }
        }
        return configList;
    }

    /**
     * 获取量房预约时间段
     *
     * @param bizMeasureHouseAppoint
     * @return
     */
    @Override
    public List<BizMeasureHouseAppointConfig> configList(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        //默认时间为当天
        LocalDate now = LocalDate.now();
        LocalDate appointDate = bizMeasureHouseAppoint.getAppointDate() == null ? now : bizMeasureHouseAppoint.getAppointDate();
        if (appointDate.isBefore(now) || appointDate.isAfter(now.plusDays(14))) {
            throw new ServiceException("操作错误,只能选择近14天");
        }
        //获取设计师时间当天的预约配置,当天关闭预约,返回空数组
        List<BizArchitectAppointConfig> architectAppointConfigs = getBizArchitectAppointConfigs(appointDate, appointDate, bizMeasureHouseAppoint.getArchitectUserId());
        if (CollectionUtils.isEmpty(architectAppointConfigs) || String.valueOf(Constants.NUM_ZERO).equals(architectAppointConfigs.get(0).getStatus())) {
            return new ArrayList<>();
        }
        return bizMeasureHouseAppointConfigMapper.configList(appointDate, bizMeasureHouseAppoint.getArchitectUserId());
    }

    /**
     * 上传详细报价
     *
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int uploadOfferDetail(BizMeasureHouseAppoint appoint) throws Exception {
        BizMeasureHouseAppoint bizMeasureHouseAppoint = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointById(appoint.getId());
        if (!MeasureHouseAppointStatusEnum.HAS_MEASURE.getCode().equals(bizMeasureHouseAppoint.getStatus())) {
            throw new ServiceException("操作失败,量房状态为已量房才能上传详细报价");
        }
        //保存详细报价
        saveOfferDetail(appoint);
        //修改量房预约的详细报价文件信息
        EntityUtils.setUpdate(appoint);
        return bizMeasureHouseAppointMapper.updateBizMeasureHouseAppoint(appoint);
    }

    /**
     * 上传合同
     *
     * @param bizMeasureHouseAppoint
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int uploadContract(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        BizMeasureHouseAppoint appoint = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointById(bizMeasureHouseAppoint.getId());
        if (!MeasureHouseAppointStatusEnum.HAS_MEASURE.getCode().equals(appoint.getStatus())) {
            throw new ServiceException("操作失败,量房状态为已量房才能上传合同");
        }
        //删除老合同
        bizMeasureHouseContractFileMapper.deleteByAppointId(bizMeasureHouseAppoint.getId());
        //新增合同
        List<BizMeasureHouseContractFile> contractFileList = bizMeasureHouseAppoint.getContractFileList();
        contractFileList.forEach(p -> {
            EntityUtils.setCreate(p);
            p.setAppointId(bizMeasureHouseAppoint.getId());
        });
        return bizMeasureHouseContractFileMapper.batchInsert(contractFileList);
    }

    /**
     * 取消预约
     *
     * @param bizMeasureHouseAppoint
     * @return
     */
    @Override
    public int cancelAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        BizMeasureHouseAppoint appoint = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointById(bizMeasureHouseAppoint.getId());
        if (!MeasureHouseAppointStatusEnum.NOT_START.getCode().equals(appoint.getStatus())) {
            throw new ServiceException("操作失败,未量房才能取消");
        }
        Long clientId = SecurityUtils.getLoginUser().getClientId();
        if (!clientId.equals(appoint.getClientId())) {
            throw new ServiceException("操作失败,非本人的预约,不能操作");
        }
        BizMeasureHouseAppoint updateParam = new BizMeasureHouseAppoint();
        updateParam.setId(bizMeasureHouseAppoint.getId());
        updateParam.setStatus(MeasureHouseAppointStatusEnum.HAS_CANCEL.getCode());
        EntityUtils.setUpdate(updateParam);
        int result = bizMeasureHouseAppointMapper.updateBizMeasureHouseAppoint(updateParam);
        if (result > 0) {
            //发送消息
            appointCancelPush(bizMeasureHouseAppoint);
        }
        return result;
    }

    /**
     * 保存详细报价
     *
     * @param appoint
     * @throws Exception
     */
    private void saveOfferDetail(BizMeasureHouseAppoint appoint) throws Exception {
        String detailOfferFileUrl = appoint.getDetailOfferFileUrl();
        MultipartFile multipartFile = minioUtils.convertUrlToMultipartFile(detailOfferFileUrl);
        ExcelUtil<BizMeasureHouseOfferDetail> offerDetailExcelUtil = new ExcelUtil<>(BizMeasureHouseOfferDetail.class);
        List<BizMeasureHouseOfferDetail> offerDetailList = offerDetailExcelUtil.importExcel(multipartFile.getInputStream(), 1);
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        if (StringUtils.isNull(offerDetailList) || offerDetailList.size() == 0) {
            throw new RuntimeException("导入数据不能为空！");
        }
        /**数据验证**/
        List<BizMeasureHouseOfferDetail> userListImport = checkDataImport(offerDetailList);
        for (BizMeasureHouseOfferDetail offerDetail : userListImport) {
            if (StringUtils.isNotEmpty(offerDetail.getMsg())) {
                failureNum++;
                String msg = offerDetail.getMsg();
                if (StringUtils.isNotEmpty(offerDetail.getMaterials())) {
                    msg = "<br/>" + failureNum + "、材料： " + offerDetail.getMaterials() + " 导入失败：" + offerDetail.getMsg();
                }
                failureMsg.append(msg);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！");
            throw new ServiceException(failureMsg.toString());
        } else {
            bizMeasureHouseOfferDetailMapper.deleteOfferDetailByAppointId(appoint.getId());
            for (BizMeasureHouseOfferDetail offerDetail : userListImport) {
                if (StringUtils.isEmpty(offerDetail.getMsg())) {
                    successNum++;
                    EntityUtils.setCreate(offerDetail);
                    offerDetail.setAppointId(appoint.getId());
                    bizMeasureHouseOfferDetailMapper.insertBizMeasureHouseOfferDetail(offerDetail);
                }
            }
            successMsg.insert(0, "恭喜您，数据已全部导入成功，共" + successNum + "条！");
        }
    }


    /***
     * 数据验证
     * @param offerDetailList
     * @return
     */
    private List<BizMeasureHouseOfferDetail> checkDataImport(List<BizMeasureHouseOfferDetail> offerDetailList) {
        String item = null;
        List<BizMeasureHouseOfferDetail> detailListImport = new ArrayList<>();
        for (BizMeasureHouseOfferDetail offerDetail : offerDetailList) {
            /**获取类目**/
            if (StringUtils.isNotEmpty(offerDetail.getItem()) && !offerDetail.getItem().contains("小计") && !offerDetail.getItem().contains("合计")) {
                item = offerDetail.getItem();
                /**根据类目名称获取类目id**/
                String dictValue = dictDataMapper.selectDictValue("offer_item", item);
                if (dictValue != null) {
                    item = dictValue;
                } else {
                    offerDetail.setMsg("类目不存在，请检查之后再导入！");
                }
            }
            if (offerDetail.getItem().contains("小计") || offerDetail.getItem().contains("合计")) {
                item = null;
            }
            if (item != null) {
                /**设置类目**/
                offerDetail.setItem(item);
                if (StringUtils.isNotEmpty(offerDetail.getIsMain())) {
                    /**根据属性名称获取属性code**/
                    String dictValue = dictDataMapper.selectDictValue("argument_type", offerDetail.getIsMain());
                    if (dictValue != null) {
                        offerDetail.setIsMain(dictValue);
                    } else {
                        offerDetail.setMsg("属性不存在，请检查之后再导入！");
                    }
                } else {
                    offerDetail.setMsg("属性不能为空，请检查之后再导入！");
                }
                /**根据供应商名称查询id**/
                if (StringUtils.isNotEmpty(offerDetail.getSupplierName())) {
                    SysSupplier supplier = supplierMapper.getSupplier(offerDetail.getSupplierName(), null);
                    if (supplier != null) {
                        offerDetail.setSupplierId(supplier.getId());
                    } else {
                        offerDetail.setMsg("供应商不存在，请检查之后再导入！");
                    }
                }
                detailListImport.add(offerDetail);
            }
        }
        return detailListImport;
    }
}
