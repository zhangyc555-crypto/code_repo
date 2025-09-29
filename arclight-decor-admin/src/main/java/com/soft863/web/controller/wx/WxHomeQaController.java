package com.soft863.web.controller.wx;

import java.util.List;
import com.soft863.wx.domain.WxHomeQa;
import com.soft863.wx.service.IWxHomeQaService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;

/**
 * 微信小程序_首页常见问题Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "小程序_首页常见问题")
@RequestMapping("/wxHome/qa")
public class WxHomeQaController extends BaseController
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
     * 获取微信小程序_首页常见问题详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:qa:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wxHomeQaService.selectWxHomeQaById(id));
    }

    @ApiOperation(value = "设置常见问题浏览量")
    @GetMapping(value = "setView/{id}")
    public AjaxResult setView(@PathVariable("id") Long id)
    {
        WxHomeQa homeQa = wxHomeQaService.selectWxHomeQaById(id);
        if(homeQa != null){
            /**装修指南分享量**/
            homeQa.setReadQuantity(homeQa.getReadQuantity()+1);
        }
        return success(wxHomeQaService.setQaCount(homeQa));
    }
}
