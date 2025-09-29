package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxClientOfferItem;
import com.soft863.wx.domain.WxClientOfferItemDetail;
import com.soft863.wx.domain.vo.WxClientOfferItemVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 小程序_客户获取报价记录Mapper接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface WxClientOfferItemMapper 
{
    /**
     * 查询小程序_客户获取报价记录
     * 
     * @param id 小程序_客户获取报价记录主键
     * @return 小程序_客户获取报价记录
     */
    public WxClientOfferItem selectWxClientOfferItemById(Long id);

    /**
     * 查询小程序_客户获取报价记录列表
     * 
     * @param wxClientOfferItem 小程序_客户获取报价记录
     * @return 小程序_客户获取报价记录集合
     */
    public List<WxClientOfferItem> selectWxClientOfferItemList(WxClientOfferItem wxClientOfferItem);

    /**
     * 新增小程序_客户获取报价记录
     * 
     * @param wxClientOfferItem 小程序_客户获取报价记录
     * @return 结果
     */
    public int insertWxClientOfferItem(WxClientOfferItem wxClientOfferItem);

    public int addBatchItem(@Param("itemList") List<WxClientOfferItem> itemList);

    /**
     * 修改小程序_客户获取报价记录
     * 
     * @param wxClientOfferItem 小程序_客户获取报价记录
     * @return 结果
     */
    public int updateWxClientOfferItem(WxClientOfferItem wxClientOfferItem);

    /**
     * 删除小程序_客户获取报价记录
     * 
     * @param id 小程序_客户获取报价记录主键
     * @return 结果
     */
    public int deleteWxClientOfferItemById(Long id);

    /**
     * 批量删除小程序_客户获取报价记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxClientOfferItemByIds(Long[] ids);

    /**查询已报价的记录**/
    public List<WxClientOfferItem> getItemRecordList(@Param("offerId") Long offerId);

    /**查询各类目的人工、主材、辅材的统计**/
    public List<WxClientOfferItemVO> getItemSetSumList(@Param("tate") Double rate,
                                                       @Param("fitmentType") String fitmentType,
                                                       @Param("bedroomNum") int bedroomNum,
                                                       @Param("restNum") int restNum,
                                                       @Param("balconyNum") int balconyNum,
                                                       @Param("houseIds") String houseIds);

    /**查询各类目的人工、主材、辅材的统计**/
    public List<WxClientOfferItemVO> getOfferItemSumList(@Param("offerId") Long offerId);

    public Double getAllSum(@Param("offerId") Long offerId);
}
