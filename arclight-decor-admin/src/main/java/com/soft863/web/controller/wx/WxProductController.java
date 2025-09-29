package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.domain.BizProductClassification;
import com.soft863.biz.service.IBizProductClassificationService;
import com.soft863.biz.service.IBizProductService;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.AuxiliaryMaterialStatusEnum;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 客户地址Controller
 *
 * @author tianyakun
 * @date 2025-04-07
 */
@RestController
@RequestMapping("/wx/product")
@Api(tags = "wx_商品")
public class WxProductController extends BaseController {
    @Autowired
    private IBizProductService bizProductService;
    @Autowired
    private IBizProductClassificationService bizProductClassificationService;

    @GetMapping("/productClassificationList")
    @ApiOperation(value = "查询商品分类列表")
    public AjaxResult productClassificationList() {
        BizProductClassification bizProductClassification = new BizProductClassification();
        bizProductClassification.setStatus(AuxiliaryMaterialStatusEnum.ENABLE.getCode());
        return success(bizProductClassificationService.selectBizProductClassificationList(bizProductClassification));
    }

    @GetMapping("/supplierList")
    @ApiOperation(value = "供应商列表")
    public AjaxResult supplierList() {
        return success(bizProductService.supplierList());
    }

    /**
     * 查询商品列表
     */
    @GetMapping("/productList")
    @ApiOperation(value = "客户查询商品列表")
    public TableDataInfo productList(BizProduct bizProduct) {
        startPage();
        List<BizProduct> list = bizProductService.productList(bizProduct);
        return getDataTable(list);
    }


    /**
     * 获取商品详细信息
     */
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取商品详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizProductService.selectProductInfo(id));
    }

}
