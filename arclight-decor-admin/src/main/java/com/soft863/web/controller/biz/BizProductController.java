package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.domain.request.BizProductInOutStorageSaveVO;
import com.soft863.biz.service.IBizProductService;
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
 * 商品Controller
 *
 * @author tianyakun
 * @date 2025-04-06
 */
@RestController
@RequestMapping("/biz/product")
@Api(tags = "PC端_商品管理")
public class BizProductController extends BaseController {
    @Autowired
    private IBizProductService bizProductService;

    /**
     * 查询商品列表
     */
    //@PreAuthorize("@ss.hasPermi('system:product:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询商品列表")
    public TableDataInfo list(BizProduct bizProduct) {
        startPage();
        List<BizProduct> list = bizProductService.selectBizProductList(bizProduct);
        return getDataTable(list);
    }

    @GetMapping("/getList")
    @ApiOperation(value = "供应商查询商品列表")
    public TableDataInfo getList(BizProduct bizProduct) {
        startPage();
        List<BizProduct> list = bizProductService.getList(bizProduct);
        return getDataTable(list);
    }


    /**
     * 获取商品详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:product:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取商品详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizProductService.selectBizProductById(id));
    }


    /**
     * 新增商品
     */
    //@PreAuthorize("@ss.hasPermi('system:product:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "商品", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增商品")
    public AjaxResult add(@RequestBody BizProduct bizProduct) {
        return toAjax(bizProductService.insertBizProduct(bizProduct));
    }

    /**
     * 修改商品
     */
    //@PreAuthorize("@ss.hasPermi('system:product:edit')")
    @Log(title = "商品", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改商品")
    public AjaxResult edit(@RequestBody BizProduct bizProduct) {
        return toAjax(bizProductService.updateBizProduct(bizProduct));
    }

    @PostMapping("/updateStatus")
    @ApiOperation(value = "商品上下架")
    public AjaxResult updateStatus(@RequestBody BizProduct bizProduct) {
        return toAjax(bizProductService.updateStatus(bizProduct));
    }

    /**
     * 删除商品
     */
    //@PreAuthorize("@ss.hasPermi('system:product:remove')")
    @Log(title = "商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除商品")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizProductService.deleteBizProductByIds(ids));
    }

    @Log(title = "保存出入库", businessType = BusinessType.UPDATE)
    @PostMapping("/saveInOutStorage")
    @ApiOperation(value = "保存出入库")
    public AjaxResult saveInOutStorage(@RequestBody BizProductInOutStorageSaveVO bizProductInOutStorageSaveVO) {
        return toAjax(bizProductService.saveInOutStorage(bizProductInOutStorageSaveVO));
    }

    @GetMapping("/getProductList")
    @ApiOperation(value = "库存管理获取商品列表")
    public TableDataInfo getAuxiliaryMaterialList(BizProduct bizProduct) {
        startPage();
        return getDataTable(bizProductService.getProductList(bizProduct));
    }
}
