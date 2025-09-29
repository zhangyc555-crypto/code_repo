package com.soft863.biz.mapper;

import com.soft863.biz.domain.WxClientAddress;
import com.soft863.common.core.domain.entity.WxClient;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 客户地址Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-07
 */
public interface WxClientAddressMapper {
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

    public int updateByClientId(WxClientAddress wxClientAddress);

    /**
     * 删除客户地址
     *
     * @param id 客户地址主键
     * @return 结果
     */
    public int deleteWxClientAddressById(Long id);

    /**
     * 批量删除客户地址
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxClientAddressByIds(Long[] ids);

    WxClient selectClientByClientId(@Param("clientId") Long clientId);

    WxClientAddress getDefaultAddress(@Param("clientId")Long clientId);

    WxClientAddress getLatestAddress(@Param("clientId")Long clientId);
}
