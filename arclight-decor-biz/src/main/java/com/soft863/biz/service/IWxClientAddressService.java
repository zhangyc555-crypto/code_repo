package com.soft863.biz.service;


import com.soft863.biz.domain.WxClientAddress;
import com.soft863.system.domain.SysRegion;

import java.util.List;

/**
 * 客户地址Service接口
 *
 * @author tianyakun
 * @date 2025-04-07
 */
public interface IWxClientAddressService {
    /**
     * 查询客户地址
     *
     * @param id 客户地址主键
     * @return 客户地址
     */
    public WxClientAddress selectWxClientAddressById(Long id);

    /**
     * 查询客户地址列表
     *
     * @param wxClientAddress 客户地址
     * @return 客户地址集合
     */
    public List<WxClientAddress> selectWxClientAddressList(WxClientAddress wxClientAddress);

    /**
     * 新增客户地址
     *
     * @param wxClientAddress 客户地址
     * @return 结果
     */
    public int insertWxClientAddress(WxClientAddress wxClientAddress);

    /**
     * 修改客户地址
     *
     * @param wxClientAddress 客户地址
     * @return 结果
     */
    public int updateWxClientAddress(WxClientAddress wxClientAddress);

    /**
     * 批量删除客户地址
     *
     * @param ids 需要删除的客户地址主键集合
     * @return 结果
     */
    public int deleteWxClientAddressByIds(Long[] ids);

    /**
     * 删除客户地址信息
     *
     * @param id 客户地址主键
     * @return 结果
     */
    public int deleteWxClientAddressById(Long id);

    /**
     * 获取地区
     * @param regionCode
     * @return
     */
    List<SysRegion> getRegionList(String regionCode);

    void initRegion();

    /**
     * 客户获取默认地址
     * @return
     */
    WxClientAddress getMyAddress();

    WxClientAddress getDefaultAddress(Long clientId);

    /**
     * 获取全部地区
     * @return
     */
    List<SysRegion> getAllRegion();

}
