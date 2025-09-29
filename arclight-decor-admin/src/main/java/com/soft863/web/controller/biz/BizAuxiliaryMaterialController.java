package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizAuxiliaryMaterial;
import com.soft863.biz.domain.request.BizAuxiliaryMaterialInOutStorageSaveVO;
import com.soft863.biz.service.IBizAuxiliaryMaterialService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 辅材Controller
 *
 * @author tianyakun
 * @date 2025-03-26
 */
@RestController
@RequestMapping("/biz/material")
@Api(tags = "PC端_辅材管理")
public class BizAuxiliaryMaterialController extends BaseController {
    @Autowired
    private IBizAuxiliaryMaterialService bizAuxiliaryMaterialService;

    /**
     * 查询辅材列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:material:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询辅材列表")
    public TableDataInfo list(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        startPage();
        List<BizAuxiliaryMaterial> list = bizAuxiliaryMaterialService.selectBizAuxiliaryMaterialList(bizAuxiliaryMaterial);
        return getDataTable(list);
    }

    @GetMapping("/getList")
    @ApiOperation(value = "供应商查询辅材列表")
    public TableDataInfo getList(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        startPage();
        List<BizAuxiliaryMaterial> list = bizAuxiliaryMaterialService.getList(bizAuxiliaryMaterial);
        return getDataTable(list);
    }

    /**
     * 导出辅材列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:material:export')")
    @Log(title = "辅材", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ApiOperation(value = "导出辅材列表")
    public void export(HttpServletResponse response, BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        List<BizAuxiliaryMaterial> list = bizAuxiliaryMaterialService.selectBizAuxiliaryMaterialList(bizAuxiliaryMaterial);
        ExcelUtil<BizAuxiliaryMaterial> util = new ExcelUtil<BizAuxiliaryMaterial>(BizAuxiliaryMaterial.class);
        util.exportExcel(response, list, "辅材数据");
    }

    /**
     * 获取辅材详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:material:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "辅材详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizAuxiliaryMaterialService.selectBizAuxiliaryMaterialById(id));
    }

    /**
     * 新增辅材
     */
    //@PreAuthorize("@ss.hasPermi('biz:material:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "辅材", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增辅材")
    public AjaxResult add(@RequestBody BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        return toAjax(bizAuxiliaryMaterialService.insertBizAuxiliaryMaterial(bizAuxiliaryMaterial));
    }

    @Log(title = "辅材上下架", businessType = BusinessType.UPDATE)
    @PostMapping("/updateStatus")
    @ApiOperation(value = "辅材上下架")
    public AjaxResult updateStatus(@RequestBody BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        return toAjax(bizAuxiliaryMaterialService.updateStatus(bizAuxiliaryMaterial));
    }

    /**
     * 修改辅材
     */
    //@PreAuthorize("@ss.hasPermi('biz:material:edit')")
    @Log(title = "辅材", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改辅材")
    public AjaxResult edit(@RequestBody BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        return toAjax(bizAuxiliaryMaterialService.updateBizAuxiliaryMaterial(bizAuxiliaryMaterial));
    }

    /**
     * 删除辅材
     */
    //@PreAuthorize("@ss.hasPermi('biz:material:remove')")
    @Log(title = "辅材", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除辅材")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizAuxiliaryMaterialService.deleteBizAuxiliaryMaterialByIds(ids));
    }

    @Log(title = "保存出入库", businessType = BusinessType.UPDATE)
    @PostMapping("/saveInOutStorage")
    @ApiOperation(value = "保存出入库")
    public AjaxResult saveInOutStorage(@RequestBody BizAuxiliaryMaterialInOutStorageSaveVO bizAuxiliaryMaterialInOutStorageSaveVO) {
        return toAjax(bizAuxiliaryMaterialService.saveInOutStorage(bizAuxiliaryMaterialInOutStorageSaveVO));
    }

    @GetMapping("/getAuxiliaryMaterialList")
    @ApiOperation(value = "库存管理获取辅材列表")
    public AjaxResult getAuxiliaryMaterialList(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        return success(bizAuxiliaryMaterialService.getAuxiliaryMaterialList(bizAuxiliaryMaterial));
    }
}
