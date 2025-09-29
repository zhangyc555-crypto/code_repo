package com.soft863.wx.service;

import com.soft863.wx.domain.WxClientOfferItem;
import com.soft863.wx.domain.WxClientOfferItemDetail;
import com.soft863.wx.domain.WxFitmentOffer;
import com.soft863.wx.domain.vo.WxClientOfferItemVO;
import org.apache.ibatis.annotations.Param;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 小程序_客户获取报价记录Service接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface IWxClientOfferItemService 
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

    /**
     * 修改小程序_客户获取报价记录
     * 
     * @param wxClientOfferItem 小程序_客户获取报价记录
     * @return 结果
     */
    public int updateWxClientOfferItem(WxClientOfferItem wxClientOfferItem);

    /**
     * 批量删除小程序_客户获取报价记录
     * 
     * @param ids 需要删除的小程序_客户获取报价记录主键集合
     * @return 结果
     */
    public int deleteWxClientOfferItemByIds(Long[] ids);

    /**
     * 删除小程序_客户获取报价记录信息
     * 
     * @param id 小程序_客户获取报价记录主键
     * @return 结果
     */
    public int deleteWxClientOfferItemById(Long id);

    /**查询各类目的人工、主材、辅材的统计**/
    public List<WxClientOfferItem> getUserOfferInfo(Long offerId);


    /**获取报价id**/
    public Long getUserOfferId(WxFitmentOffer wxFitmentOffer);

    /**客户获取报价详情**/
    public List<WxClientOfferItemDetail> getUserOfferDetail(String item, Long offerId,String detailIds);

    /**下载报价**/
    public void downOfferExcel(HttpServletResponse response,String item, Long offerId,String detailIds) throws IOException;
}
