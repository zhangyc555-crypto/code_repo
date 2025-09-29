package com.soft863.web.controller.biz;

import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.wx.domain.WxFitmentGuide;
import com.soft863.wx.service.IWxFitmentGuideService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 微信小程序_装修指南Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "PC端_小程序装修指南")
@RequestMapping("/biz/wxGuide")
public class BizFitmentGuideController extends BaseController
{
    @Autowired
    private IWxFitmentGuideService wxFitmentGuideService;

    /**
     * 查询微信小程序_装修指南列表
     */
    //@PreAuthorize("@ss.hasPermi('system:guide:list')")
    @GetMapping("/list")
    public TableDataInfo list(WxFitmentGuide wxFitmentGuide)
    {
        startPage();
        List<WxFitmentGuide> list = wxFitmentGuideService.selectWxFitmentGuideList(wxFitmentGuide);
        return getDataTable(list);
    }

    /**
     * 导出微信小程序_装修指南列表
     */
    //@PreAuthorize("@ss.hasPermi('system:guide:export')")
    @Log(title = "微信小程序_装修指南", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WxFitmentGuide wxFitmentGuide)
    {
        List<WxFitmentGuide> list = wxFitmentGuideService.selectWxFitmentGuideList(wxFitmentGuide);
        ExcelUtil<WxFitmentGuide> util = new ExcelUtil<WxFitmentGuide>(WxFitmentGuide.class);
        util.exportExcel(response, list, "微信小程序_装修指南数据");
    }

    /**
     * 获取微信小程序_装修指南详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:guide:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxFitmentGuideService.selectWxFitmentGuideById(id));
    }

    /**
     * 新增微信小程序_装修指南
     */
    //@PreAuthorize("@ss.hasPermi('system:guide:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "微信小程序_装修指南", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WxFitmentGuide wxFitmentGuide)
    {
        return toAjax(wxFitmentGuideService.insertWxFitmentGuide(wxFitmentGuide));
    }

    /**
     * 修改微信小程序_装修指南
     */
    //@PreAuthorize("@ss.hasPermi('system:guide:edit')")
    @Log(title = "微信小程序_装修指南", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WxFitmentGuide wxFitmentGuide)
    {
        return toAjax(wxFitmentGuideService.updateWxFitmentGuide(wxFitmentGuide));
    }

    /**
     * 删除微信小程序_装修指南
     */
    //@PreAuthorize("@ss.hasPermi('system:guide:remove')")
    @Log(title = "微信小程序_装修指南", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wxFitmentGuideService.deleteWxFitmentGuideByIds(ids));
    }
}
