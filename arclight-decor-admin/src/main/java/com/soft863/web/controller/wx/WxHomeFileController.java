package com.soft863.web.controller.wx;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.wx.domain.WxHomeFile;
import com.soft863.wx.service.IWxHomeFileService;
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
 * 微信小程序_首页附件Controller
 *
 * @author soft863
 * @date 2025-03-21
 */
@RestController
@Api(tags = "wx_小程序首页附件")
@RequestMapping("/wxHome/file")
public class WxHomeFileController extends BaseController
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
     * 获取微信小程序_首页附件详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:file:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxHomeFileService.selectWxHomeFileById(id));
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
