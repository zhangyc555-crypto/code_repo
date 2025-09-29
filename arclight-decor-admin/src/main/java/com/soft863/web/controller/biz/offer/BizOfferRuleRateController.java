package com.soft863.web.controller.biz.offer;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.BizOfferRuleRate;
import com.soft863.biz.service.IBizOfferRuleRateService;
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

/**
 * 平台_智能报价-规则管理Controller
 *
 * @author soft863
 * @date 2025-03-24
 */
@RestController
@Api(tags = "PC端_智能报价管理_规则管理_得房率")
@RequestMapping("/biz/rate")
public class BizOfferRuleRateController extends BaseController
{
    @Autowired
    private IBizOfferRuleRateService bizOfferRuleRateService;

    /**
     * 查询平台_智能报价-规则管理列表
     */
    //@PreAuthorize("@ss.hasPermi('system:rate:list')")
    @ApiOperation(value = "智能报价规则_得房率")
    @GetMapping("/list")
    public AjaxResult list(BizOfferRuleRate bizOfferRuleRate)
    {
        BizOfferRuleRate ruleRate = bizOfferRuleRateService.selectBizOfferRuleRateList(bizOfferRuleRate);
        return AjaxResult.success(ruleRate);
    }

    /**
     * 新增平台_智能报价-规则管理
     */
    //@PreAuthorize("@ss.hasPermi('system:rate:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "新增_智能报价规则_得房率")
    @Log(title = "平台_智能报价-规则管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizOfferRuleRate bizOfferRuleRate)
    {
        return toAjax(bizOfferRuleRateService.insertBizOfferRuleRate(bizOfferRuleRate));
    }

    /**
     * 修改平台_智能报价-规则管理
     */
    //@PreAuthorize("@ss.hasPermi('system:rate:edit')")
    @ApiOperation(value = "修改_智能报价规则_得房率")
    @Log(title = "平台_智能报价-规则管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizOfferRuleRate bizOfferRuleRate)
    {
        return toAjax(bizOfferRuleRateService.updateBizOfferRuleRate(bizOfferRuleRate));
    }
}
