package com.soft863.web.controller.wx;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.wx.domain.WxHomeQaFile;
import com.soft863.wx.service.IWxHomeQaFileService;
import io.swagger.annotations.Api;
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
 * 微信小程序_首页常见问题的附件Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "小程序_常见问题附件")
@RequestMapping("/wxHomeQa/file")
public class WxHomeQaFileController extends BaseController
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
     * 获取微信小程序_首页常见问题的附件详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:file:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxHomeQaFileService.selectWxHomeQaFileById(id));
    }
}
