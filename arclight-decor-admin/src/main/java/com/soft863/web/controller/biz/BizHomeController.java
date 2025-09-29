package com.soft863.web.controller.biz;

import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.wx.domain.WxHome;
import com.soft863.wx.service.IWxHomeService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 微信小程序_首页Controller
 *
 * @author soft863
 * @date 2025-03-19
 */
@RestController
@Api(tags = "PC端_小程序首页设置")
@RequestMapping("/biz/wxHome")
public class BizHomeController extends BaseController
{
    @Autowired
    private IWxHomeService wxHomeService;

    /**
     * 查询微信小程序_首页列表
     */
    //@PreAuthorize"@ss.hasPermi('system:home:list')")
    @GetMapping("/list")
    public TableDataInfo list(WxHome wxHome)
    {
        startPage();
        List<WxHome> list = wxHomeService.selectWxHomeList(wxHome);
        return getDataTable(list);
    }

    /**
     * 导出微信小程序_首页列表
     */
    //@PreAuthorize"@ss.hasPermi('system:home:export')")
    @Log(title = "微信小程序_首页", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WxHome wxHome)
    {
        List<WxHome> list = wxHomeService.selectWxHomeList(wxHome);
        ExcelUtil<WxHome> util = new ExcelUtil<WxHome>(WxHome.class);
        util.exportExcel(response, list, "微信小程序_首页数据");
    }

    /**
     * 获取微信小程序_首页详细信息
     */
    //@PreAuthorize"@ss.hasPermi('system:home:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxHomeService.selectWxHomeById(id));
    }

    /**
     * 新增微信小程序_首页
     */
    //@PreAuthorize"@ss.hasPermi('system:home:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "微信小程序_首页", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WxHome wxHome)
    {
        return toAjax(wxHomeService.insertWxHome(wxHome));
    }

    /**
     * 修改微信小程序_首页
     */
    //@PreAuthorize"@ss.hasPermi('system:home:edit')")
    @Log(title = "微信小程序_首页", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WxHome wxHome)
    {
        return toAjax(wxHomeService.updateWxHome(wxHome));
    }

    /**
     * 删除微信小程序_首页
     */
    //@PreAuthorize"@ss.hasPermi('system:home:remove')")
    @Log(title = "微信小程序_首页", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wxHomeService.deleteWxHomeByIds(ids));
    }
}
