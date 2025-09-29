package com.soft863.web.controller.wx;

import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.wx.domain.WxWorkAlbum;
import com.soft863.wx.service.IWxWorkAlbumService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 工作相册Controller
 *
 * @author tianyakun
 * @date 2025-04-18
 */
@RestController
@RequestMapping("/wx/album")
@Api(tags = "wx_工作相册")
public class WxWorkAlbumController extends BaseController {
    @Autowired
    private IWxWorkAlbumService wxWorkAlbumService;

    /**
     * 查询工作相册列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "工作相册列表")
    public TableDataInfo list(WxWorkAlbum wxWorkAlbum) {
        wxWorkAlbum.setUserId(SecurityUtils.getUserId());
        startPage();
        List<WxWorkAlbum> list = wxWorkAlbumService.selectWxWorkAlbumList(wxWorkAlbum);
        return getDataTable(list);
    }

    /**
     * 获取工作相册详细信息
     */
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "工作相册详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(wxWorkAlbumService.selectWxWorkAlbumById(id));
    }

    /**
     * 新增工作相册
     */
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "工作相册", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增工作相册")
    public AjaxResult add(@RequestBody WxWorkAlbum wxWorkAlbum) {
        return toAjax(wxWorkAlbumService.insertWxWorkAlbum(wxWorkAlbum));
    }

    /**
     * 修改工作相册
     */
    @Log(title = "工作相册", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改工作相册")
    public AjaxResult edit(@RequestBody WxWorkAlbum wxWorkAlbum) {
        return toAjax(wxWorkAlbumService.updateWxWorkAlbum(wxWorkAlbum));
    }

    /**
     * 删除工作相册
     */
    @Log(title = "工作相册", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除工作相册")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wxWorkAlbumService.deleteWxWorkAlbumByIds(ids));
    }

    @Log(title = "工作相册", businessType = BusinessType.INSERT)
    @PostMapping("/addList")
    @ApiOperation(value = "批量新增_工作相册")
    public AjaxResult addList(@RequestBody List<WxWorkAlbum> albumList) {
        if(StringUtils.isNotNull(albumList)){
            wxWorkAlbumService.deleteAlbumById(albumList.get(0).getUserId());
            albumList.stream().forEach(a ->{
                wxWorkAlbumService.insertWxWorkAlbum(a);
            });
        }
        return toAjax(1);
    }
}
