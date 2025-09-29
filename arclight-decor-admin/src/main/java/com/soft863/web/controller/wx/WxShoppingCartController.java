package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizShoppingCart;
import com.soft863.biz.domain.request.BizShoppingCartCreateOrderVo;
import com.soft863.biz.service.IBizShoppingCartService;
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
 * 购物车Controller
 *
 * @author tianyakun
 * @date 2025-04-09
 */
@RestController
@RequestMapping("/wx/shoppingCart")
@Api(tags = "wx_购物车")
public class WxShoppingCartController extends BaseController {
    @Autowired
    private IBizShoppingCartService bizShoppingCartService;

    /**
     * 查询购物车列表
     */
    //@PreAuthorize("@ss.hasPermi('wx:cart:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询购物车列表")
    public TableDataInfo list(BizShoppingCart bizShoppingCart) {
        startPage();
        List<BizShoppingCart> list = bizShoppingCartService.selectBizShoppingCartList(bizShoppingCart);
        return getDataTable(list);
    }

    @GetMapping("/getProductCount")
    @ApiOperation(value = "查询购物车商品数量")
    public AjaxResult getProductCount() {
        return success(bizShoppingCartService.getProductCount());
    }

    /**
     * 新增购物车
     */
    //@PreAuthorize("@ss.hasPermi('wx:cart:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "购物车", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "加入购物车")
    public AjaxResult add(@RequestBody BizShoppingCart bizShoppingCart) {
        return toAjax(bizShoppingCartService.insertBizShoppingCart(bizShoppingCart));
    }

    @PutMapping
    @ApiOperation(value = "编辑")
    public AjaxResult edit(@RequestBody BizShoppingCart bizShoppingCart) {
        return toAjax(bizShoppingCartService.updateBizShoppingCart(bizShoppingCart));
    }


    /**
     * 删除购物车
     */
    //@PreAuthorize("@ss.hasPermi('wx:cart:remove')")
    @Log(title = "购物车", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizShoppingCartService.deleteBizShoppingCartByIds(ids));
    }

    @PostMapping("/createOrder")
    @ApiOperation(value = "下单")
    public AjaxResult createOrder(@RequestBody BizShoppingCartCreateOrderVo createVo) {
        return toAjax(bizShoppingCartService.createOrder(createVo));
    }
}
