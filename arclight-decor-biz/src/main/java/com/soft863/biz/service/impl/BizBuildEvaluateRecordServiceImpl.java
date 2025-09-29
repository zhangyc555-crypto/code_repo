package com.soft863.biz.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.biz.domain.project.BizBuildEvaluateFile;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.service.IBizBuildEvaluateFileService;
import com.soft863.biz.service.IBizProjectInfoService;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.enums.MessageTargetUserType;
import com.soft863.common.enums.MessageTemplateEnum;
import com.soft863.common.enums.MessageType;
import com.soft863.common.enums.WeiXinMpType;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.service.IPush;
import com.soft863.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft863.biz.mapper.BizBuildEvaluateRecordMapper;
import com.soft863.biz.domain.project.BizBuildEvaluateRecord;
import com.soft863.biz.service.IBizBuildEvaluateRecordService;

/**
 * 项目管理_施工评价记录Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildEvaluateRecordServiceImpl implements IBizBuildEvaluateRecordService
{
    @Autowired
    private BizBuildEvaluateRecordMapper bizBuildEvaluateRecordMapper;

    @Autowired
    private IBizBuildEvaluateFileService bizBuildEvaluateFileService;
    @Autowired
    private IBizProjectInfoService projectInfoService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IPush push;

    /**
     * 查询项目管理_施工评价记录
     *
     * @param id 项目管理_施工评价记录主键
     * @return 项目管理_施工评价记录
     */
    @Override
    public BizBuildEvaluateRecord selectBizBuildEvaluateRecordById(Long id)
    {
        return bizBuildEvaluateRecordMapper.selectBizBuildEvaluateRecordById(id);
    }

    /**
     * 查询项目管理_施工评价记录列表
     *
     * @param bizBuildEvaluateRecord 项目管理_施工评价记录
     * @return 项目管理_施工评价记录
     */
    @Override
    public List<BizBuildEvaluateRecord> selectBizBuildEvaluateRecordList(BizBuildEvaluateRecord bizBuildEvaluateRecord)
    {
        List<BizBuildEvaluateRecord> recordList = bizBuildEvaluateRecordMapper.selectBizBuildEvaluateRecordList(bizBuildEvaluateRecord);
        if(recordList.size() > 0){
            recordList.stream().forEach(r ->{
                BizBuildEvaluateFile evaluateFile = new BizBuildEvaluateFile();
                evaluateFile.setEvaluateId(r.getId());
                r.setDetailList(bizBuildEvaluateFileService.selectBizBuildEvaluateFileList(evaluateFile));
            });
        }
        return recordList;
    }

    /**
     * 新增项目管理_施工评价记录
     *
     * @param bizBuildEvaluateRecord 项目管理_施工评价记录
     * @return 结果
     */
    @Override
    public int insertBizBuildEvaluateRecord(BizBuildEvaluateRecord bizBuildEvaluateRecord)
    {
        EntityUtils.setCreate(bizBuildEvaluateRecord);
        int res = bizBuildEvaluateRecordMapper.insertBizBuildEvaluateRecord(bizBuildEvaluateRecord);
        if(res > 0){
            /**添加施工评价记录图**/
            if(StringUtils.isNotNull(bizBuildEvaluateRecord.getDetailList())){
                bizBuildEvaluateRecord.getDetailList().stream().forEach(d ->{
                    d.setEvaluateId(bizBuildEvaluateRecord.getId());
                    EntityUtils.setCreate(d);
                    bizBuildEvaluateFileService.insertBizBuildEvaluateFile(d);
                });
            }
            /**微信小程序通知**/
            BizProjectInfo projectInfo = projectInfoService.selectBizProjectInfoById(bizBuildEvaluateRecord.getProjectId());
            push.push(getPushMajor(projectInfo,bizBuildEvaluateRecord));
            push.push(getPushTeam(projectInfo,bizBuildEvaluateRecord));
        }
        return res;
    }

    /**
     * 修改项目管理_施工评价记录
     *
     * @param bizBuildEvaluateRecord 项目管理_施工评价记录
     * @return 结果
     */
    @Override
    public int updateBizBuildEvaluateRecord(BizBuildEvaluateRecord bizBuildEvaluateRecord)
    {
        EntityUtils.setUpdate(bizBuildEvaluateRecord);
        return bizBuildEvaluateRecordMapper.updateBizBuildEvaluateRecord(bizBuildEvaluateRecord);
    }

    /**
     * 批量删除项目管理_施工评价记录
     *
     * @param ids 需要删除的项目管理_施工评价记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildEvaluateRecordByIds(Long[] ids)
    {
        return bizBuildEvaluateRecordMapper.deleteBizBuildEvaluateRecordByIds(ids);
    }

    /**
     * 删除项目管理_施工评价记录信息
     *
     * @param id 项目管理_施工评价记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildEvaluateRecordById(Long id)
    {
        return bizBuildEvaluateRecordMapper.deleteBizBuildEvaluateRecordById(id);
    }

    private PushVo getPushMajor(BizProjectInfo projectInfo,BizBuildEvaluateRecord bizBuildEvaluateRecord) {
        SysUser client = userService.getClientInfo(projectInfo.getClientId());
        SysUser user = userService.selectUserById(projectInfo.getUserId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.BUILD_EVALUATE_Service).senderId(user.getUserId())
                .build();
        /**评价结果**/
        String result = null;
        if(bizBuildEvaluateRecord.getScore() == 1D){
            result = "一星：很差";
        }if(bizBuildEvaluateRecord.getScore() == 2D){
            result = "二星：不满意";
        }if(bizBuildEvaluateRecord.getScore() == 3D){
            result = "三星：一般";
        }if(bizBuildEvaluateRecord.getScore() == 4D){
            result = "四星：满意";
        }if(bizBuildEvaluateRecord.getScore() == 5D){
            result = "五星：超赞";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing7", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing4", result)
                , new WxMaSubscribeMessage.MsgData("name6", client.getUserName())
                , new WxMaSubscribeMessage.MsgData("date5", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.MAJORDOMO, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    private PushVo getPushTeam(BizProjectInfo projectInfo,BizBuildEvaluateRecord bizBuildEvaluateRecord) {
        SysUser client = userService.getClientInfo(projectInfo.getClientId());
        SysUser user = null;
        if(StringUtils.isNotNull(projectInfo.getLeaderId())){
            user = userService.selectUserById(Long.parseLong(projectInfo.getLeaderId()));
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.BUILD_EVALUATE_Service).senderId(user.getUserId())
                .build();
        /**评价结果**/
        String result = null;
        if(bizBuildEvaluateRecord.getScore() == 1D){
            result = "一星：很差";
        }if(bizBuildEvaluateRecord.getScore() == 2D){
            result = "二星：不满意";
        }if(bizBuildEvaluateRecord.getScore() == 3D){
            result = "三星：一般";
        }if(bizBuildEvaluateRecord.getScore() == 4D){
            result = "四星：满意";
        }if(bizBuildEvaluateRecord.getScore() == 5D){
            result = "五星：超赞";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing7", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing4", result)
                , new WxMaSubscribeMessage.MsgData("name6", client.getUserName())
                , new WxMaSubscribeMessage.MsgData("date5", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.FOREMAN, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }
}
