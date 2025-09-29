package com.soft863.web.controller.biz.offer;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.BizOfferItemStandard;
import com.soft863.biz.service.IBizOfferItemStandardService;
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
 * 平台_智能报价-类目信息标准Controller
 *
 * @author soft863
 * @date 2025-03-24
 */
@RestController
@Api(tags = "PC端_智能报价_参数管理_类目信息标准")
@RequestMapping("/biz/standard")
public class BizOfferItemStandardController extends BaseController
{
    @Autowired
    private IBizOfferItemStandardService bizOfferItemStandardService;

    /**
     * 查询平台_智能报价-类目信息标准列表
     */
    //@PreAuthorize("@ss.hasPermi('system:standard:list')")
    @ApiOperation(value = "类目信息标准列表")
    @GetMapping("/list")
    public AjaxResult list(BizOfferItemStandard bizOfferItemStandard)
    {
        List<BizOfferItemStandard> list = bizOfferItemStandardService.selectBizOfferItemStandardList(bizOfferItemStandard);
        return AjaxResult.success(list);
    }

    /**
     * 导出平台_智能报价-类目信息标准列表
     */
    //@PreAuthorize("@ss.hasPermi('system:standard:export')")
    @Log(title = "平台_智能报价-类目信息标准", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizOfferItemStandard bizOfferItemStandard)
    {
        List<BizOfferItemStandard> list = bizOfferItemStandardService.selectBizOfferItemStandardList(bizOfferItemStandard);
        ExcelUtil<BizOfferItemStandard> util = new ExcelUtil<BizOfferItemStandard>(BizOfferItemStandard.class);
        util.exportExcel(response, list, "平台_智能报价-类目信息标准数据");
    }

    /**
     * 获取平台_智能报价-类目信息标准详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:standard:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bizOfferItemStandardService.selectBizOfferItemStandardById(id));
    }

    /**
     * 新增平台_智能报价-类目信息标准
     */
    //@PreAuthorize("@ss.hasPermi('system:standard:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "平台_智能报价-类目信息标准", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizOfferItemStandard bizOfferItemStandard)
    {
        return toAjax(bizOfferItemStandardService.insertBizOfferItemStandard(bizOfferItemStandard));
    }

    /**
     * 修改平台_智能报价-类目信息标准
     */
    //@PreAuthorize("@ss.hasPermi('system:standard:edit')")
    @Log(title = "平台_智能报价-类目信息标准", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizOfferItemStandard bizOfferItemStandard)
    {
        return toAjax(bizOfferItemStandardService.updateBizOfferItemStandard(bizOfferItemStandard));
    }

    /**
     * 删除平台_智能报价-类目信息标准
     */
    //@PreAuthorize("@ss.hasPermi('system:standard:remove')")
    @Log(title = "平台_智能报价-类目信息标准", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bizOfferItemStandardService.deleteBizOfferItemStandardByIds(ids));
    }
}
