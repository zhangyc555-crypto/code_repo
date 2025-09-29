package com.soft863.web.controller.biz;

import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.wx.domain.WxHomeQaFile;
import com.soft863.wx.service.IWxHomeQaFileService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 微信小程序_首页常见问题的附件Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "PC端_小程序常见问题附件")
@RequestMapping("/biz/QaFile")
public class BizHomeQaFileController extends BaseController
{
    @Autowired
    private IWxHomeQaFileService wxHomeQaFileService;

    /**
     * 查询微信小程序_首页常见问题的附件列表
     */
    //@PreAuthorize("@ss.hasPermi('system:file:list')")
    @GetMapping("/list")
    public TableDataInfo list(WxHomeQaFile wxHomeQaFile)
    {
        startPage();
        List<WxHomeQaFile> list = wxHomeQaFileService.selectWxHomeQaFileList(wxHomeQaFile);
        return getDataTable(list);
    }

    /**
     * 导出微信小程序_首页常见问题的附件列表
     */
    //@PreAuthorize("@ss.hasPermi('system:file:export')")
    @Log(title = "微信小程序_首页常见问题的附件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WxHomeQaFile wxHomeQaFile)
    {
        List<WxHomeQaFile> list = wxHomeQaFileService.selectWxHomeQaFileList(wxHomeQaFile);
        ExcelUtil<WxHomeQaFile> util = new ExcelUtil<WxHomeQaFile>(WxHomeQaFile.class);
        util.exportExcel(response, list, "微信小程序_首页常见问题的附件数据");
    }

    /**
     * 获取微信小程序_首页常见问题的附件详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:file:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxHomeQaFileService.selectWxHomeQaFileById(id));
    }

    /**
     * 新增微信小程序_首页常见问题的附件
     */
    //@PreAuthorize("@ss.hasPermi('system:file:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "微信小程序_首页常见问题的附件", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WxHomeQaFile wxHomeQaFile)
    {
        return toAjax(wxHomeQaFileService.insertWxHomeQaFile(wxHomeQaFile));
    }

    /**
     * 修改微信小程序_首页常见问题的附件
     */
    //@PreAuthorize("@ss.hasPermi('system:file:edit')")
    @Log(title = "微信小程序_首页常见问题的附件", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WxHomeQaFile wxHomeQaFile)
    {
        return toAjax(wxHomeQaFileService.updateWxHomeQaFile(wxHomeQaFile));
    }

    /**
     * 删除微信小程序_首页常见问题的附件
     */
    //@PreAuthorize("@ss.hasPermi('system:file:remove')")
    @Log(title = "微信小程序_首页常见问题的附件", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wxHomeQaFileService.deleteWxHomeQaFileByIds(ids));
    }
}
