package com.soft863.wx.service.impl;

import java.util.Date;
import java.util.List;

import com.soft863.biz.domain.project.BizBuildCheckRecord;
import com.soft863.biz.domain.vo.BizBuildCheckVO;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.IBizBuildCheckRecordDetailService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.wx.domain.vo.WxClientMineVO;
import com.soft863.wx.domain.vo.WxServiceCaseInfoVO;
import com.soft863.wx.domain.vo.WxServiceInfoVO;
import com.soft863.wx.domain.vo.WxServiceMineVO;
import com.soft863.wx.mapper.WxClientMapper;
import com.soft863.wx.mapper.WxMaterialAlterRecordMapper;
import com.soft863.wx.service.IWxClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 微信小程序_客户信息Service业务层处理
 *
 * @author soft863
 * @date 2025-03-20
 */
@Service
public class WxClientServiceImpl implements IWxClientService
{
    @Autowired
    private WxClientMapper wxClientMapper;
    @Autowired
    private BizBuildRecordMapper bizBuildRecordMapper;
    @Autowired
    private BizBuildCheckRecordMapper bizBuildCheckRecordMapper;
    @Autowired
    private IBizBuildCheckRecordDetailService bizBuildCheckRecordDetailService;
    @Autowired
    private BizBuildCheckFileMapper bizBuildCheckFileMapper;
    @Autowired
    private WxMaterialAlterRecordMapper alterRecordMapper;
    @Autowired
    private BizFitmentTeamMemberMapper teamMemberMapper;

    /**
     * 查询微信小程序_客户信息
     *
     * @param id 微信小程序_客户信息主键
     * @return 微信小程序_客户信息
     */
    @Override
    public WxClient selectWxClientById(Long id)
    {
        return wxClientMapper.selectWxClientById(id);
    }

    @Override
    public WxClient selectWxClientByOpenId(String openId){
        return wxClientMapper.selectWxClientByOpenId(openId);
    }

    /**
     * 查询微信小程序_客户信息列表
     *
     * @param wxClient 微信小程序_客户信息
     * @return 微信小程序_客户信息
     */
    @Override
    public List<WxClient> selectWxClientList(WxClient wxClient)
    {
        return wxClientMapper.selectWxClientList(wxClient);
    }

    /**
     * 新增微信小程序_客户信息
     *
     * @param wxClient 微信小程序_客户信息
     * @return 结果
     */
    @Override
    public int insertWxClient(WxClient wxClient)
    {
        Date date = new Date();
        wxClient.setCreateTime(date);
        wxClient.setCreateBy("admin");
        wxClient.setUpdateTime(date);
        wxClient.setUpdateBy("admin");
        return wxClientMapper.insertWxClient(wxClient);
    }

    /**
     * 修改微信小程序_客户信息
     *
     * @param wxClient 微信小程序_客户信息
     * @return 结果
     */
    @Override
    public int updateWxClient(WxClient wxClient)
    {
        wxClient.setUpdateTime(DateUtils.getNowDate());
        wxClient.setUpdateBy(wxClient.getOpenId());
        return wxClientMapper.updateWxClient(wxClient);
    }

    /**
     * 批量删除微信小程序_客户信息
     *
     * @param ids 需要删除的微信小程序_客户信息主键
     * @return 结果
     */
    @Override
    public int deleteWxClientByIds(Long[] ids)
    {
        return wxClientMapper.deleteWxClientByIds(ids);
    }

    /**
     * 删除微信小程序_客户信息信息
     *
     * @param id 微信小程序_客户信息主键
     * @return 结果
     */
    @Override
    public int deleteWxClientById(Long id)
    {
        return wxClientMapper.deleteWxClientById(id);
    }

    @Override
    public WxClient selectWxClientByPhone(String phone){
        return wxClientMapper.selectWxClientByPhone(phone);
    }

    @Override
    public BizBuildCheckVO getBuildCheckInfo(Long projectId, String type){
        BizBuildCheckVO bizBuildCheckVO = bizBuildCheckRecordMapper.getBuildCheckInfo(projectId, type);
        if(bizBuildCheckVO != null){
            /**获取工人信息**/
            bizBuildCheckVO.setWorkList(bizBuildRecordMapper.getWorker(projectId, type));
            /**验收记录**/
            List<BizBuildCheckRecord> recordList = bizBuildCheckRecordMapper.getBuildCheckRecordList(projectId, type);
            if(recordList.size() > 0){
                recordList.stream().forEach(r ->{
                    /**材料申报集合**/
                    r.setMaterialList(alterRecordMapper.getMaterialList(r.getId(),"2"));
                    /**验收审批集合**/
                    r.setDetailList(bizBuildCheckRecordDetailService.getCheckRecordDetailList(r.getId()));
                    /**附件集合**/
                    r.setFileList(bizBuildCheckFileMapper.getCheckFileList(r.getId()));
                });
            }
            bizBuildCheckVO.setCheckList(recordList);
        }
        return bizBuildCheckVO;
    }

    @Override
    public WxClientMineVO getMineInfo(String openId){
        WxClientMineVO wxMineVO = new WxClientMineVO();
        /**预约量房**/
        wxMineVO.setReservedRoomNum(wxClientMapper.getReservedRoomNum(openId));
        /**项目跟进**/
        wxMineVO.setProjectNum(wxClientMapper.getProjectNum(openId));
        /**我的订单**/
        wxMineVO.setOrderNum(wxClientMapper.getMyOrderNum(openId));
        /**我的收藏**/
        wxMineVO.setCollectNum(wxClientMapper.getCollectNum(openId));
        /**消息提醒**/
        wxMineVO.setMessageNum(wxClientMapper.getMessageNum(openId));
        /**购物车**/
        wxMineVO.setShoppingCart(wxClientMapper.getMyShoppingCarNum(openId));
        return wxMineVO;
    }

    @Override
    public WxServiceMineVO getServiceMineInfo(String openId){
        WxServiceMineVO serviceMineVO = new WxServiceMineVO();
        /**消息提醒**/
        serviceMineVO.setMessageNum(wxClientMapper.getServiceMessageNum(openId));
        /**设计师案例**/
        serviceMineVO.setCaseNum(wxClientMapper.getMyCaseNum(openId));
        /**管家案例**/
        serviceMineVO.setCaseNum(wxClientMapper.getMyCaseNum(openId));
        /**被收藏数量**/
        serviceMineVO.setCaseNum(wxClientMapper.getServiceCollectNum(openId));
        return serviceMineVO;
    }

    /**服务人员详情**/
    @Override
    public WxServiceInfoVO getServiceInfo(Long userId,Long clientId,String type){
        WxServiceInfoVO infoVO = wxClientMapper.getServiceInfo(userId,clientId,type);
        if(infoVO != null){
            infoVO.setUserAvatarList(wxClientMapper.getUserAvatarList(userId, type));
        }
        return infoVO;
    }

    /**团队详情**/
    @Override
    public WxServiceInfoVO getTeamInfo(Long userId,Long clientId,String type){
        WxServiceInfoVO infoVO = wxClientMapper.getTeamInfo(userId,clientId,type);
        if(infoVO != null){
            infoVO.setMemberList(teamMemberMapper.selectListByTeamId(infoVO.getId()));
            infoVO.setUserAvatarList(wxClientMapper.getUserAvatarList(userId, type));
        }
        return infoVO;
    }

    /**根据选择的人员类型获取所有头像**/
    public List<String> getUserAvatarList(Long userId, String type){
        return wxClientMapper.getUserAvatarList(userId, type);
    }

    @Override
    /**管家案例**/
    public List<WxServiceCaseInfoVO> getServiceCaseList(Long userId, String type){
        return wxClientMapper.getServiceCaseList(userId, type);
    }
}
