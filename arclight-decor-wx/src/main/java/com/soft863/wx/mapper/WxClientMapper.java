package com.soft863.wx.mapper;

import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.wx.domain.vo.WxServiceCaseInfoVO;
import com.soft863.wx.domain.vo.WxServiceInfoVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 微信小程序_客户信息Mapper接口
 * 
 * @author soft863
 * @date 2025-03-20
 */
public interface WxClientMapper 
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
     * 删除微信小程序_客户信息
     * 
     * @param id 微信小程序_客户信息主键
     * @return 结果
     */
    public int deleteWxClientById(Long id);

    /**
     * 批量删除微信小程序_客户信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxClientByIds(Long[] ids);

    public WxClient selectWxClientByPhone(String phone);

    /**我的收藏数量**/
    public int getCollectNum(@Param("openId") String openId);

    /**服务人员被收藏数量**/
    public int getServiceCollectNum(@Param("openId") String openId);

    /**我的订单数量**/
    public int getMyOrderNum(@Param("openId") String openId);

    /**我的购物车数量**/
    public int getMyShoppingCarNum(@Param("openId") String openId);

    /**我的项目跟进**/
    public int getProjectNum(@Param("openId") String openId);

    /**我的预约量房**/
    public int getReservedRoomNum(@Param("openId") String openId);

    /**我的消息提醒（客户端）**/
    public int getMessageNum(@Param("openId") String openId);

    /**我的消息提醒（服务人员端）**/
    public int getServiceMessageNum(@Param("openId") String openId);

    /**我的工作案例**/
    public int getMyCaseNum(@Param("openId") String openId);

    /**服务人员详情**/
    public WxServiceInfoVO getServiceInfo(@Param("userId") Long userId,@Param("clientId") Long clientId,@Param("type") String type);

    /**团队详情**/
    public WxServiceInfoVO getTeamInfo(@Param("userId") Long userId,@Param("clientId") Long clientId,@Param("type") String type);

    public List<String> getUserAvatarList(@Param("userId")Long userId, @Param("type")String type);

    /**管家案例**/
    public List<WxServiceCaseInfoVO> getServiceCaseList(@Param("userId")Long userId, @Param("type")String type);
}
