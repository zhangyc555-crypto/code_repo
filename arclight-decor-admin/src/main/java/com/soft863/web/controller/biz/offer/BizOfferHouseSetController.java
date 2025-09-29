package com.soft863.web.controller.biz.offer;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.BizOfferHouseSet;
import com.soft863.biz.service.IBizOfferHouseSetService;
import com.soft863.common.annotation.RepeatSubmit;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.core.page.TableDataInfo;

/**
 * 平台_智能报价-房屋信息Controller
 *
 * @author soft863
 * @date 2025-03-22
 */
@RestController
@Api(tags = "PC端_智能报价管理_参数管理_房间信息")
@RequestMapping("/biz/houseSet")
public class BizOfferHouseSetController extends BaseController
{
    @Autowired
    private IBizOfferHouseSetService bizOfferHouseSetService;

    /**
     * 查询平台_智能报价-房屋信息列表
     */
    //@PreAuthorize("@ss.hasPermi('system:set:list')")
    @ApiOperation(value = "房屋信息列表")
    @GetMapping("/list")
    public AjaxResult list(BizOfferHouseSet bizOfferHouseSet)
    {
        List<BizOfferHouseSet> list = bizOfferHouseSetService.selectBizOfferHouseSetList(bizOfferHouseSet);
        return AjaxResult.success(list);
    }

    /**
     * 导出平台_智能报价-房屋信息列表
     */
    //@PreAuthorize("@ss.hasPermi('system:set:export')")
    @ApiOperation(value = "导出_房屋信息列表")
    @Log(title = "平台_智能报价-房屋信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizOfferHouseSet bizOfferHouseSet)
    {
        List<BizOfferHouseSet> list = bizOfferHouseSetService.selectBizOfferHouseSetList(bizOfferHouseSet);
        ExcelUtil<BizOfferHouseSet> util = new ExcelUtil<BizOfferHouseSet>(BizOfferHouseSet.class);
        util.exportExcel(response, list, "平台_智能报价-房屋信息数据");
    }

    /**
     * 获取平台_智能报价-房屋信息详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:set:query')")
    @ApiOperation(value = "房屋信息详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(bizOfferHouseSetService.selectBizOfferHouseSetById(id));
    }

    /**
     * 新增平台_智能报价-房屋信息
     */
    //@PreAuthorize("@ss.hasPermi('system:set:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "平台_智能报价-房屋信息", businessType = BusinessType.INSERT)
    @ApiOperation(value = "新增_房屋信息")
    @PostMapping
    public AjaxResult add(@RequestBody BizOfferHouseSet bizOfferHouseSet)
    {
        int res = bizOfferHouseSetService.insertBizOfferHouseSet(bizOfferHouseSet);
        if(res == -1){
            return AjaxResult.error("不能重复添加设置！");
        }
        return toAjax(res);
    }

    /**
     * 修改平台_智能报价-房屋信息
     */
    //@PreAuthorize("@ss.hasPermi('system:set:edit')")
    @Log(title = "平台_智能报价-房屋信息", businessType = BusinessType.UPDATE)
    @ApiOperation(value = "修改_房屋信息")
    @PutMapping
    public AjaxResult edit(@RequestBody BizOfferHouseSet bizOfferHouseSet)
    {
        int res = bizOfferHouseSetService.updateBizOfferHouseSet(bizOfferHouseSet);
        if(res == -1){
            return AjaxResult.error("该信息已存在，请勿重复修改！");
        }
        return toAjax(res);
    }

    /**
     * 删除平台_智能报价-房屋信息
     */
    //@PreAuthorize("@ss.hasPermi('system:set:remove')")
    @Log(title = "平台_智能报价-房屋信息", businessType = BusinessType.DELETE)
    @ApiOperation(value = "删除_房屋信息")
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bizOfferHouseSetService.deleteBizOfferHouseSetByIds(ids));
    }

    @ApiOperation(value = "获取房屋面积信息")
    @Parameter(name = "type",description = "房屋类型")
    @GetMapping("/getHouseArea")
    public AjaxResult getHouseArea(@RequestParam("type") String type)
    {
        BizOfferHouseSet houseSet = new BizOfferHouseSet();
        houseSet.setType(type);
        List<BizOfferHouseSet> list = bizOfferHouseSetService.selectBizOfferHouseSetList(houseSet);
        return AjaxResult.success(list);
    }
}
