package com.soft863.web.controller.biz;

import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.wx.domain.WxHomeFile;
import com.soft863.wx.service.IWxHomeFileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 微信小程序_首页附件Controller
 *
 * @author soft863
 * @date 2025-03-21
 */
@RestController
@Api(tags = "PC端_小程序首页附件")
@RequestMapping("/biz/wxHome/file")
public class BizHomeFileController extends BaseController
{
    @Autowired
    private IWxHomeFileService wxHomeFileService;

    /**
     * 查询微信小程序_首页附件列表
     */
    //@PreAuthorize("@ss.hasPermi('system:file:list')")
    @GetMapping("/list")
    public TableDataInfo list(WxHomeFile wxHomeFile)
    {
        startPage();
        List<WxHomeFile> list = wxHomeFileService.selectWxHomeFileList(wxHomeFile);
        return getDataTable(list);
    }

    /**
     * 导出微信小程序_首页附件列表
     */
    //@PreAuthorize("@ss.hasPermi('system:file:export')")
    @Log(title = "微信小程序_首页附件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WxHomeFile wxHomeFile)
    {
        List<WxHomeFile> list = wxHomeFileService.selectWxHomeFileList(wxHomeFile);
        ExcelUtil<WxHomeFile> util = new ExcelUtil<WxHomeFile>(WxHomeFile.class);
        util.exportExcel(response, list, "微信小程序_首页附件数据");
    }

    /**
     * 获取微信小程序_首页附件详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:file:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxHomeFileService.selectWxHomeFileById(id));
    }

    /**
     * 新增微信小程序_首页附件
     */
    //@PreAuthorize("@ss.hasPermi('system:file:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "微信小程序_首页附件", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WxHomeFile wxHomeFile)
    {
        return toAjax(wxHomeFileService.insertWxHomeFile(wxHomeFile));
    }

    /**
     * 修改微信小程序_首页附件
     */
    //@PreAuthorize("@ss.hasPermi('system:file:edit')")
    @Log(title = "微信小程序_首页附件", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WxHomeFile wxHomeFile)
    {
        return toAjax(wxHomeFileService.updateWxHomeFile(wxHomeFile));
    }

    /**
     * 删除微信小程序_首页附件
     */
    //@PreAuthorize("@ss.hasPermi('system:file:remove')")
    @Log(title = "微信小程序_首页附件", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wxHomeFileService.deleteWxHomeFileByIds(ids));
    }

    /**
     * 微信小程序_首页附件
     */
    //@PreAuthorize("@ss.hasPermi('system:file:add')")
    @Log(title = "微信小程序_根据类型查询首页附件", businessType = BusinessType.INSERT)
    @ApiOperation(value = "微信小程序_根据类型查询首页附件")
    @GetMapping("/getFileType/{type}")
    public AjaxResult getFileType(@PathVariable("type") String type)
    {
        return AjaxResult.success(wxHomeFileService.getFileType(type));
    }
}
