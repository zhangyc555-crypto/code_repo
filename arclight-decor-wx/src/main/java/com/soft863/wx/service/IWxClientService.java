package com.soft863.wx.service;

import com.soft863.biz.domain.vo.BizBuildCheckVO;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.wx.domain.vo.WxClientMineVO;
import com.soft863.wx.domain.vo.WxServiceCaseInfoVO;
import com.soft863.wx.domain.vo.WxServiceInfoVO;
import com.soft863.wx.domain.vo.WxServiceMineVO;

import java.util.List;

/**
 * 微信小程序_客户信息Service接口
 * 
 * @author soft863
 * @date 2025-03-20
 */
public interface IWxClientService 
{
    /**
     * 查询微信小程序_客户信息
     * 
     * @param id 微信小程序_客户信息主键
     * @return 微信小程序_客户信息
     */
    public WxClient selectWxClientById(Long id);

    public WxClient selectWxClientByOpenId(String openId);

    /**
     * 查询微信小程序_客户信息列表
     * 
     * @param wxClient 微信小程序_客户信息
     * @return 微信小程序_客户信息集合
     */
    public List<WxClient> selectWxClientList(WxClient wxClient);

    /**
     * 新增微信小程序_客户信息
     * 
     * @param wxClient 微信小程序_客户信息
     * @return 结果
     */
    public int insertWxClient(WxClient wxClient);

    /**
     * 修改微信小程序_客户信息
     * 
     * @param wxClient 微信小程序_客户信息
     * @return 结果
     */
    public int updateWxClient(WxClient wxClient);

    /**
     * 批量删除微信小程序_客户信息
     * 
     * @param ids 需要删除的微信小程序_客户信息主键集合
     * @return 结果
     */
    public int deleteWxClientByIds(Long[] ids);

    /**
     * 删除微信小程序_客户信息信息
     * 
     * @param id 微信小程序_客户信息主键
     * @return 结果
     */
    public int deleteWxClientById(Long id);

    public WxClient selectWxClientByPhone(String phone);

    public BizBuildCheckVO getBuildCheckInfo(Long projectId, String type);

    /**
     * 我的（客户端）
     * @param openId
     * @return
     */
    public WxClientMineVO getMineInfo(String openId);

    /**
     * 我的（服务人员端）
     * @param openId
     * @return
     */
    public WxServiceMineVO getServiceMineInfo(String openId);

    /**服务人员详情**/
    public WxServiceInfoVO getServiceInfo(Long userId,Long clientId,String type);

    /**团队详情**/
    public WxServiceInfoVO getTeamInfo(Long userId,Long clientId,String type);

    /**根据选择的人员类型获取所有头像**/
    public List<String> getUserAvatarList(Long userId, String type);

    /**管家案例**/
    public List<WxServiceCaseInfoVO> getServiceCaseList(Long userId, String type);
}
