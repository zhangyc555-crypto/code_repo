package com.soft863.web.controller.biz;

import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.wx.domain.WxHomeQa;
import com.soft863.wx.service.IWxHomeQaService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 微信小程序_首页常见问题Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "PC端_小程序常见问题")
@RequestMapping("/biz/wxQa")
public class BizHomeQaController extends BaseController
{
    @Autowired
    private IWxHomeQaService wxHomeQaService;

    /**
     * 查询微信小程序_首页常见问题列表
     */
    //@PreAuthorize("@ss.hasPermi('system:qa:list')")
    @GetMapping("/list")
    public TableDataInfo list(WxHomeQa wxHomeQa)
    {
        startPage();
        List<WxHomeQa> list = wxHomeQaService.selectWxHomeQaList(wxHomeQa);
        return getDataTable(list);
    }

    /**
     * 导出微信小程序_首页常见问题列表
     */
    //@PreAuthorize("@ss.hasPermi('system:qa:export')")
    @Log(title = "微信小程序_首页常见问题", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WxHomeQa wxHomeQa)
    {
        List<WxHomeQa> list = wxHomeQaService.selectWxHomeQaList(wxHomeQa);
        ExcelUtil<WxHomeQa> util = new ExcelUtil<WxHomeQa>(WxHomeQa.class);
        util.exportExcel(response, list, "微信小程序_首页常见问题数据");
    }

    /**
     * 获取微信小程序_首页常见问题详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:qa:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxHomeQaService.selectWxHomeQaById(id));
    }

    /**
     * 新增微信小程序_首页常见问题
     */
    //@PreAuthorize("@ss.hasPermi('system:qa:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "微信小程序_首页常见问题", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WxHomeQa wxHomeQa)
    {
        return toAjax(wxHomeQaService.insertWxHomeQa(wxHomeQa));
    }

    /**
     * 修改微信小程序_首页常见问题
     */
    //@PreAuthorize("@ss.hasPermi('system:qa:edit')")
    @Log(title = "微信小程序_首页常见问题", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WxHomeQa wxHomeQa)
    {
        return toAjax(wxHomeQaService.updateWxHomeQa(wxHomeQa));
    }

    /**
     * 删除微信小程序_首页常见问题
     */
    //@PreAuthorize("@ss.hasPermi('system:qa:remove')")
    @Log(title = "微信小程序_首页常见问题", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wxHomeQaService.deleteWxHomeQaByIds(ids));
    }
}
