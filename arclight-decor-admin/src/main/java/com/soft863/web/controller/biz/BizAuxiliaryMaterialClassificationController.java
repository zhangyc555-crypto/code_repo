package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizAuxiliaryMaterialClassification;
import com.soft863.biz.service.IBizAuxiliaryMaterialClassificationService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 辅材分类Controller
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@RestController
@RequestMapping("/biz/classification")
@Api(tags = "PC端_辅材分类")
public class BizAuxiliaryMaterialClassificationController extends BaseController {
    @Autowired
    private IBizAuxiliaryMaterialClassificationService bizAuxiliaryMaterialClassificationService;

    /**
     * 查询辅材分类列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:classification:list')")
    @GetMapping("/list")
    @ApiOperation(value = "辅材分类列表")
    public AjaxResult list(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        return success(bizAuxiliaryMaterialClassificationService.selectBizAuxiliaryMaterialClassificationList(bizAuxiliaryMaterialClassification));
    }

    @GetMapping("/getList")
    @ApiOperation(value = "辅材分类下拉列表")
    public AjaxResult getList(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        return success(bizAuxiliaryMaterialClassificationService.getList(bizAuxiliaryMaterialClassification));
    }

    /**
     * 获取辅材分类详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:classification:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "辅材分类详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizAuxiliaryMaterialClassificationService.selectBizAuxiliaryMaterialClassificationById(id));
    }

    /**
     * 新增辅材分类
     */
    //@PreAuthorize("@ss.hasPermi('biz:classification:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "辅材分类", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增辅材分类")
    public AjaxResult add(@RequestBody BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        return toAjax(bizAuxiliaryMaterialClassificationService.insertBizAuxiliaryMaterialClassification(bizAuxiliaryMaterialClassification));
    }

    /**
     * 修改辅材分类
     */
    //@PreAuthorize("@ss.hasPermi('biz:classification:edit')")
    @Log(title = "辅材分类", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改辅材分类")
    public AjaxResult edit(@RequestBody BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        return toAjax(bizAuxiliaryMaterialClassificationService.updateBizAuxiliaryMaterialClassification(bizAuxiliaryMaterialClassification));
    }

    /**
     * 删除辅材分类
     */
    //@PreAuthorize("@ss.hasPermi('biz:classification:remove')")
    @Log(title = "辅材分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除辅材分类")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizAuxiliaryMaterialClassificationService.deleteBizAuxiliaryMaterialClassificationByIds(ids));
    }
}
