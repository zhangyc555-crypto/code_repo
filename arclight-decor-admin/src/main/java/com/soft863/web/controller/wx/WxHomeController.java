package com.soft863.web.controller.wx;

import java.util.List;

import com.soft863.wx.domain.WxHome;
import com.soft863.wx.service.IWxHomeService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.page.TableDataInfo;

/**
 * 微信小程序_首页Controller
 *
 * @author soft863
 * @date 2025-03-19
 */
@RestController
@Api(tags = "小程序_首页")
@RequestMapping("/wx/home")
public class WxHomeController extends BaseController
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

}
