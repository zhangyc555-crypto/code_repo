package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizProductClassification;
import com.soft863.biz.service.IBizProductClassificationService;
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
 * 商品分类Controller
 *
 * @author tianyakun
 * @date 2025-04-06
 */
@RestController
@RequestMapping("/biz/productClassification")
@Api(tags = "PC端_商品分类")
public class BizProductClassificationController extends BaseController {
    @Autowired
    private IBizProductClassificationService bizProductClassificationService;

    /**
     * 查询商品分类列表
     */
    //@PreAuthorize("@ss.hasPermi('system:classification:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询商品分类列表")
    public TableDataInfo list(BizProductClassification bizProductClassification) {
        startPage();
        List<BizProductClassification> list = bizProductClassificationService.selectBizProductClassificationList(bizProductClassification);
        return getDataTable(list);
    }

    @GetMapping("/getList")
    @ApiOperation(value = "商品分类下拉列表")
    public AjaxResult getList(BizProductClassification bizProductClassification) {
        return success(bizProductClassificationService.getList(bizProductClassification));
    }

    /**
     * 获取商品分类详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:classification:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取商品分类详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizProductClassificationService.selectBizProductClassificationById(id));
    }

    /**
     * 新增商品分类
     */
    //@PreAuthorize("@ss.hasPermi('system:classification:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "商品分类", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增商品分类")
    public AjaxResult add(@RequestBody BizProductClassification bizProductClassification) {
        return toAjax(bizProductClassificationService.insertBizProductClassification(bizProductClassification));
    }

    @PostMapping("/updateStatus")
    @ApiOperation(value = "修改商品分类状态")
    public AjaxResult updateStatus(@RequestBody BizProductClassification bizProductClassification) {
        return toAjax(bizProductClassificationService.updateStatus(bizProductClassification));
    }

    /**
     * 修改商品分类
     */
    //@PreAuthorize("@ss.hasPermi('system:classification:edit')")
    @Log(title = "商品分类", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改商品分类")
    public AjaxResult edit(@RequestBody BizProductClassification bizProductClassification) {
        return toAjax(bizProductClassificationService.updateBizProductClassification(bizProductClassification));
    }

    /**
     * 删除商品分类
     */
    //@PreAuthorize("@ss.hasPermi('system:classification:remove')")
    @Log(title = "商品分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除商品分类")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizProductClassificationService.deleteBizProductClassificationByIds(ids));
    }
}
