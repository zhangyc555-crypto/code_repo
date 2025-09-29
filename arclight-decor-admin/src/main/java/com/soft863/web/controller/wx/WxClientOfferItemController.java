package com.soft863.web.controller.wx;

import com.soft863.biz.service.IBizBehaviorOfferDsStaisticsService;
import com.soft863.wx.domain.WxClientOfferItem;
import com.soft863.wx.domain.WxFitmentOffer;
import com.soft863.wx.service.IWxClientOfferItemService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;

import javax.servlet.http.HttpServletResponse;

/**
 * 小程序_客户获取报价记录Controller
 *
 * @author soft863
 * @date 2025-03-25
 */
@RestController
@Api(tags = "wx_客户获取报价")
@RequestMapping("/wx/offerItem")
public class WxClientOfferItemController extends BaseController
{
    @Autowired
    private IWxClientOfferItemService wxClientOfferItemService;

    @Autowired
    private IBizBehaviorOfferDsStaisticsService bizBehaviorOfferDsStaisticsService;

    /**获取客户报价**/
    @Log(title = "小程序_客户获取报价记录", businessType = BusinessType.DELETE)
    @ApiOperation(value = "客户获取报价Id")
    @PostMapping("/getUserOfferId")
    public Long getUserOfferId(@RequestBody WxFitmentOffer wxFitmentOffer)
    {
        return wxClientOfferItemService.getUserOfferId(wxFitmentOffer);
    }


    /**获取客户报价**/
    @Log(title = "小程序_客户获取报价记录", businessType = BusinessType.DELETE)
    @ApiOperation(value = "客户获取报价")
    @PostMapping("/getUserOfferInfo/{offerId}")
    public AjaxResult getUserOfferInfo(@PathVariable("offerId") Long offerId)
    {
        return AjaxResult.success(wxClientOfferItemService.getUserOfferInfo(offerId));
    }

    /**通过分享查看客户报价信息**/
    @Log(title = "小程序_通过分享查看客户报价信息", businessType = BusinessType.DELETE)
    @ApiOperation(value = "通过分享查看客户报价信息")
    @PostMapping("/getShareOffer/{offerId}")
    public AjaxResult getShareOffer(@PathVariable("offerId") Long offerId)
    {
        WxClientOfferItem offerItem = new WxClientOfferItem();
        offerItem.setOfferId(offerId);
        return AjaxResult.success(wxClientOfferItemService.selectWxClientOfferItemList(offerItem));
    }

    /**客户获取报价详情**/
    @Log(title = "小程序_客户获取报价详情", businessType = BusinessType.DELETE)
    @ApiOperation(value = "客户获取报价详情")
    @GetMapping("/getUserOfferDetail")
    public AjaxResult getUserOfferDetail(@RequestParam("item") String item,
                                         @RequestParam("offerId") Long offerId,
                                         @RequestParam(value = "detailIds",required = false) String detailIds)
    {
        return AjaxResult.success(wxClientOfferItemService.getUserOfferDetail(item, offerId,detailIds));
    }

    /**分享装修报价**/
    @Log(title = "用户行为统计_分享装修报价", businessType = BusinessType.INSERT)
    @ApiOperation(value = "分享_装修报价")
    @PostMapping("/addShare")
    public AjaxResult addShare()
    {
        return toAjax(bizBehaviorOfferDsStaisticsService.addShare());
    }

    /**下载报价**/
    @Log(title = "下载报价", businessType = BusinessType.INSERT)
    @ApiOperation(value = "下载报价")
    @GetMapping("/downOffer")
    public void downOffer(HttpServletResponse response,
                          @RequestParam(value = "item",required = false) String item,
                          @RequestParam(value = "offerId") Long offerId,
                          @RequestParam(value = "detailIds",required = false) String detailIds) throws IOException {
        wxClientOfferItemService.downOfferExcel(response,item,offerId,detailIds);
    }

    /**预约设计师量房**/
    @Log(title = "预约设计师量房", businessType = BusinessType.INSERT)
    @ApiOperation(value = "预约设计师量房")
    @PostMapping("/getReservedRoom")
    public AjaxResult getReservedRoom()
    {
        return AjaxResult.success();
    }
}
