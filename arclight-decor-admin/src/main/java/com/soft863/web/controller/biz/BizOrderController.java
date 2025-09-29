package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizOrder;
import com.soft863.biz.domain.request.BizOrderOperateVo;
import com.soft863.biz.domain.request.BizOrderQueryVo;
import com.soft863.biz.service.IBizOrderService;
import com.soft863.common.annotation.Log;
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
@RequestMapping("/biz/order")
@Api(tags = "PC端_订单")
public class BizOrderController extends BaseController {
    @Autowired
    private IBizOrderService bizOrderService;


    @GetMapping("/list")
    @ApiOperation(value = "查询订单列表")
    public TableDataInfo list(BizOrderQueryVo queryVo) {
        startPage();
        List<BizOrder> list = bizOrderService.selectBizOrderList(queryVo);
        return getDataTable(list);
    }

    @GetMapping("/statistics")
    @ApiOperation(value = "订单统计")
    public AjaxResult statistics(BizOrderQueryVo queryVo) {
        return success(bizOrderService.statistics(queryVo));
    }

    /**
     * 获取订单详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:order:query')")
    @GetMapping(value = "/{orderNo}")
    @ApiOperation(value = "获取订单详细信息")
    public AjaxResult getInfo(@PathVariable("orderNo") String orderNo) {
        return success(bizOrderService.orderDetail(orderNo));
    }


    //@PreAuthorize("@ss.hasPermi('biz:order:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PostMapping("/confirmOrder")
    @ApiOperation(value = "确认订单")
    public AjaxResult confirm(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.confirmOrder(bizOrderOperateVo));
    }

    @PostMapping("/cancelOrder")
    @ApiOperation(value = "取消订单")
    public AjaxResult cancelOrder(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.supplierCancelOrder(bizOrderOperateVo));
    }

    @PostMapping("/uploadPaymentProof")
    @ApiOperation(value = "上传付款凭证")
    public AjaxResult uploadPaymentProof(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.uploadPaymentProof(bizOrderOperateVo));
    }

    @PostMapping("/uploadProductionProof")
    @ApiOperation(value = "上传生产凭证")
    public AjaxResult uploadProductionProof(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.uploadProductionProof(bizOrderOperateVo));
    }

    @PostMapping("/confirmDelivery")
    @ApiOperation(value = "确认发货")
    public AjaxResult confirmDelivery(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.confirmDelivery(bizOrderOperateVo));
    }

    @PostMapping("/uploadDeliveryProof")
    @ApiOperation(value = "上传送货凭证")
    public AjaxResult uploadDeliveryProof(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.uploadDeliveryProof(bizOrderOperateVo));
    }

    @PostMapping("/uploadInstallProof")
    @ApiOperation(value = "上传安装凭证")
    public AjaxResult uploadInstallProof(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.uploadInstallProof(bizOrderOperateVo));
    }

    @PostMapping("/uploadCheckProof")
    @ApiOperation(value = "上传验收凭证")
    public AjaxResult uploadCheckProof(@RequestBody BizOrderOperateVo bizOrderOperateVo) {
        return toAjax(bizOrderService.uploadCheckProof(bizOrderOperateVo));
    }
}
