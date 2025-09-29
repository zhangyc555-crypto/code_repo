package com.soft863.web.controller.biz.offer;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.BizOfferItemSet;
import com.soft863.biz.service.IBizOfferItemSetService;
import com.soft863.common.annotation.RepeatSubmit;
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
 * 平台_智能报价-类目信息Controller
 *
 * @author soft863
 * @date 2025-03-22
 */
@RestController
@Api(tags = "PC端_智能报价管理_参数管理_类目信息")
@RequestMapping("/biz/itemSet")
public class BizOfferItemSetController extends BaseController
{
    @Autowired
    private IBizOfferItemSetService bizOfferItemSetService;

    /**
     * 删除平台_智能报价-类目信息
     */
    //@PreAuthorize("@ss.hasPermi('system:set:remove')")
    @Log(title = "平台_智能报价-类目信息", businessType = BusinessType.DELETE)
    @ApiOperation(value = "删除_类目信息")
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bizOfferItemSetService.deleteBizOfferItemSetByIds(ids));
    }


    /**
     * 获取平台_智能报价-根据房屋设置获取类目信息
     */
    //@PreAuthorize("@ss.hasPermi('system:set:query')")
    @ApiOperation(value = "根据房屋设置获取类目信息")
    @GetMapping(value = "/getItemInfo/{houseId}")
    public AjaxResult getInfoByHouseId(@PathVariable("houseId") Long houseId)
    {
        return AjaxResult.success(bizOfferItemSetService.getItemSetListByHouseId(houseId));
    }


    /**
     * 批量新增平台_智能报价-类目信息
     */
    //@PreAuthorize("@ss.hasPermi('system:set:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "批量新增_类目信息")
    @Log(title = "平台_智能报价-类目信息", businessType = BusinessType.INSERT)
    @PostMapping("/batchAdd")
    public AjaxResult batchAdd(@RequestBody List<BizOfferItemSet> list)
    {
        return toAjax(bizOfferItemSetService.batchAdd(list));
    }

    /**
     * 批量新增平台_智能报价-类目信息
     */
    //@PreAuthorize("@ss.hasPermi('system:set:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "批量新增_类目信息")
    @Log(title = "平台_智能报价-类目信息", businessType = BusinessType.INSERT)
    @PostMapping("/batchUpdate")
    public AjaxResult batchUpdate(@RequestBody List<BizOfferItemSet> list)
    {
        return toAjax(bizOfferItemSetService.batchAdd(list));
    }
}
