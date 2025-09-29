package com.soft863.web.controller.biz.offer;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.BizOfferRuleRough;
import com.soft863.biz.service.IBizOfferRuleRoughService;
import com.soft863.common.annotation.RepeatSubmit;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.core.page.TableDataInfo;

/**
 * 平台_智能报价-规则管理_粗报价设置Controller
 *
 * @author soft863
 * @date 2025-03-24
 */
@RestController
@Api(tags = "PC端_智能报价管理_规则管理_粗报价设置")
@RequestMapping("/system/rough")
public class BizOfferRuleRoughController extends BaseController
{
    @Autowired
    private IBizOfferRuleRoughService bizOfferRuleRoughService;

    /**
     * 查询平台_智能报价-规则管理_粗报价设置列表
     */
    //@PreAuthorize("@ss.hasPermi('system:rough:list')")
    @ApiOperation(value = "智能报价规则_粗报价列表")
    @GetMapping("/list")
    public TableDataInfo list(BizOfferRuleRough bizOfferRuleRough)
    {
        startPage();
        List<BizOfferRuleRough> list = bizOfferRuleRoughService.selectBizOfferRuleRoughList(bizOfferRuleRough);
        return getDataTable(list);
    }

    /**
     * 导出平台_智能报价-规则管理_粗报价设置列表
     */
    //@PreAuthorize("@ss.hasPermi('system:rough:export')")
    @ApiOperation(value = "导出_智能报价规则_粗报价列表")
    @Log(title = "平台_智能报价-规则管理_粗报价设置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizOfferRuleRough bizOfferRuleRough)
    {
        List<BizOfferRuleRough> list = bizOfferRuleRoughService.selectBizOfferRuleRoughList(bizOfferRuleRough);
        ExcelUtil<BizOfferRuleRough> util = new ExcelUtil<BizOfferRuleRough>(BizOfferRuleRough.class);
        util.exportExcel(response, list, "平台_智能报价-规则管理_粗报价设置数据");
    }

    /**
     * 获取平台_智能报价-规则管理_粗报价设置详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:rough:query')")
    @ApiOperation(value = "智能报价规则_粗报价详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bizOfferRuleRoughService.selectBizOfferRuleRoughById(id));
    }

    /**
     * 新增平台_智能报价-规则管理_粗报价设置
     */
    //@PreAuthorize("@ss.hasPermi('system:rough:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "新增_智能报价规则_粗报价")
    @Log(title = "平台_智能报价-规则管理_粗报价设置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizOfferRuleRough bizOfferRuleRough)
    {
        return toAjax(bizOfferRuleRoughService.insertBizOfferRuleRough(bizOfferRuleRough));
    }

    /**
     * 修改平台_智能报价-规则管理_粗报价设置
     */
    //@PreAuthorize("@ss.hasPermi('system:rough:edit')")
    @ApiOperation(value = "修改_智能报价规则_粗报价")
    @Log(title = "平台_智能报价-规则管理_粗报价设置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizOfferRuleRough bizOfferRuleRough)
    {
        return toAjax(bizOfferRuleRoughService.updateBizOfferRuleRough(bizOfferRuleRough));
    }

    /**
     * 删除平台_智能报价-规则管理_粗报价设置
     */
    //@PreAuthorize("@ss.hasPermi('system:rough:remove')")
    @ApiOperation(value = "删除_智能报价规则_粗报价")
    @Log(title = "平台_智能报价-规则管理_粗报价设置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bizOfferRuleRoughService.deleteBizOfferRuleRoughByIds(ids));
    }
}
