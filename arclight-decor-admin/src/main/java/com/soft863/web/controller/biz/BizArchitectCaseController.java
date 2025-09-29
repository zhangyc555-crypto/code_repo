package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizArchitectCase;
import com.soft863.biz.service.IBizArchitectCaseService;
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
 * 设计师案例Controller
 *
 * @author tianyakun
 * @date 2025-03-27
 */
@RestController
@RequestMapping("/biz/case")
@Api(tags = "PC端_设计师案例")
public class BizArchitectCaseController extends BaseController {
    @Autowired
    private IBizArchitectCaseService bizArchitectCaseService;

    /**
     * 查询设计师案例列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:case:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询设计师案例列表")
    public TableDataInfo list(BizArchitectCase bizArchitectCase) {
        startPage();
        List<BizArchitectCase> list = bizArchitectCaseService.selectBizArchitectCaseList(bizArchitectCase);
        return getDataTable(list);
    }

    @GetMapping("/getList")
    @ApiOperation(value = "案例库设计师案例列表")
    public TableDataInfo getList(BizArchitectCase bizArchitectCase) {
        startPage();
        List<BizArchitectCase> list = bizArchitectCaseService.getBizArchitectCaseList(bizArchitectCase);
        return getDataTable(list);
    }

    /**
     * 导出设计师案例列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:case:export')")
    @Log(title = "设计师案例", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ApiOperation(value = "导出设计师案例列表")
    public void export(HttpServletResponse response, BizArchitectCase bizArchitectCase) {
        List<BizArchitectCase> list = bizArchitectCaseService.selectBizArchitectCaseList(bizArchitectCase);
        ExcelUtil<BizArchitectCase> util = new ExcelUtil<BizArchitectCase>(BizArchitectCase.class);
        util.exportExcel(response, list, "设计师案例数据");
    }

    /**
     * 获取设计师案例详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:case:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "设计师案例详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizArchitectCaseService.selectBizArchitectCaseById(id));
    }

    /**
     * 新增设计师案例
     */
    //@PreAuthorize("@ss.hasPermi('biz:case:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "设计师案例", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增设计师案例")
    public AjaxResult add(@RequestBody BizArchitectCase bizArchitectCase) {
        return toAjax(bizArchitectCaseService.insertBizArchitectCase(bizArchitectCase));
    }

    /**
     * 审核
     * @param bizArchitectCase
     * @return
     */
    @PostMapping("/audit")
    @ApiOperation(value = "审核")
    public AjaxResult audit(@RequestBody BizArchitectCase bizArchitectCase) {
        return toAjax(bizArchitectCaseService.audit(bizArchitectCase));
    }

    @PostMapping("/updatePlatformCaseFlag")
    @ApiOperation(value = "修改平台展示状态")
    public AjaxResult updatePlatformCaseFlag(@RequestBody BizArchitectCase bizArchitectCase) {
        return toAjax(bizArchitectCaseService.updatePlatformCaseFlag(bizArchitectCase));
    }

    @PostMapping("/updateShowFlag")
    @ApiOperation(value = "修改展示状态")
    public AjaxResult updateShowFlag(@RequestBody BizArchitectCase bizArchitectCase) {
        return toAjax(bizArchitectCaseService.updateShowFlag(bizArchitectCase));
    }

    /**
     * 修改设计师案例
     */
    //@PreAuthorize("@ss.hasPermi('biz:case:edit')")
    @Log(title = "设计师案例", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改设计师案例")
    public AjaxResult edit(@RequestBody BizArchitectCase bizArchitectCase) {
        return toAjax(bizArchitectCaseService.updateBizArchitectCase(bizArchitectCase));
    }

    /**
     * 删除设计师案例
     */
    //@PreAuthorize("@ss.hasPermi('biz:case:remove')")
    @Log(title = "设计师案例", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除设计师案例")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizArchitectCaseService.deleteBizArchitectCaseByIds(ids));
    }
}
