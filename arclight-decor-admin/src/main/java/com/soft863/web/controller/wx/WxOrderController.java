package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizOrder;
import com.soft863.biz.domain.request.BizOrderCreateVo;
import com.soft863.biz.domain.request.BizOrderOperateVo;
import com.soft863.biz.service.IBizOrderService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单Controller
 *
 * @author tianyakun
 * @date 2025-04-10
 */
@RestController
@RequestMapping("/wx/order")
@Api(tags = "wx_订单")
public class WxOrderController extends BaseController {
    @Autowired
    private IBizOrderService bizOrderService;

    @GetMapping("/clientGetList")
    @ApiOperation(value = "客户订单列表")
    public TableDataInfo clientGetList(BizOrder bizOrder) {
        startPage();
        List<BizOrder> list = bizOrderService.clientGetList(bizOrder);
        return getDataTable(list);
    }

    /**
     * 获取订单详细信息
     */
    @GetMapping(value = "/{orderNo}")
    @ApiOperation(value = "订单详情")
    public AjaxResult orderDetail(@PathVariable("orderNo") String orderNo) {
        return success(bizOrderService.orderDetail(orderNo));
    }

    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "订单", businessType = BusinessType.INSERT)
    @PostMapping("/createOrder")
    @ApiOperation(value = "下单")
    public AjaxResult createOrder(@RequestBody BizOrderCreateVo createVo) {
        return toAjax(bizOrderService.createOrder(createVo));
    }

    @PostMapping("/cancelOrder")
    @ApiOperation(value = "取消订单")
    public AjaxResult cancelOrder(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.cancelOrder(bizOrderOperateVo));
    }

    @PostMapping("/confirmReceipt")
    @ApiOperation(value = "确认收货")
    public AjaxResult confirmReceipt(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.confirmReceipt(bizOrderOperateVo));
    }

    @PostMapping("/check")
    @ApiOperation(value = "验收")
    public AjaxResult check(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.check(bizOrderOperateVo));
    }
}
