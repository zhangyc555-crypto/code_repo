package com.soft863.web.controller.wx;

import java.util.List;

import com.soft863.wx.domain.WxFitmentGuide;
import com.soft863.wx.service.IWxFitmentGuideService;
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
 * 微信小程序_装修指南Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "小程序_装修指南")
@RequestMapping("/wx/guide")
public class WxFitmentGuideController extends BaseController
{
    @Autowired
    private IWxFitmentGuideService wxFitmentGuideService;

    /**
     * 查询微信小程序_装修指南列表
     */
    //@PreAuthorize("@ss.hasPermi('system:guide:list')")
    @ApiOperation(value = "装修列表")
    @GetMapping("/list")
    public TableDataInfo list(WxFitmentGuide wxFitmentGuide)
    {
        startPage();
        wxFitmentGuide.setStatus("0");
        List<WxFitmentGuide> list = wxFitmentGuideService.selectWxFitmentGuideList(wxFitmentGuide);
        return getDataTable(list);
    }

    /**
     * 获取微信小程序_装修指南详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:guide:query')")
    @ApiOperation(value = "装修指南详细信息")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        WxFitmentGuide fitmentGuide = wxFitmentGuideService.selectWxFitmentGuideById(id);
        if(fitmentGuide != null){
            /**装修指南浏览量**/
            fitmentGuide.setReadQuantity(fitmentGuide.getReadQuantity()+1);
            wxFitmentGuideService.updateGuideByCount(fitmentGuide);
        }
        return success(fitmentGuide);
    }

    @ApiOperation(value = "设置装修指南分享量")
    @GetMapping(value = "setShare/{id}")
    public AjaxResult setReadOrShare(@PathVariable("id") Long id)
    {
        WxFitmentGuide fitmentGuide = wxFitmentGuideService.selectWxFitmentGuideById(id);
        if(fitmentGuide != null){
            /**装修指南分享量**/
            fitmentGuide.setShareQuantity(fitmentGuide.getShareQuantity()+1);
        }
        return success(wxFitmentGuideService.updateGuideByCount(fitmentGuide));
    }
}
