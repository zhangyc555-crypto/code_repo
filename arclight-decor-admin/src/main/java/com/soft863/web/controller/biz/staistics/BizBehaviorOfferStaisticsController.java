package com.soft863.web.controller.biz.staistics;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.staistics.BizBehaviorOfferStaistics;
import com.soft863.biz.service.IBizBehaviorOfferStaisticsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;

/**
 * 用户行为统计_装修报价使用量统计Controller
 *
 * @author soft863
 * @date 2025-03-25
 */
@RestController
@Api(tags = "PC_用户行为统计_装修报价使用量")
@RequestMapping("/biz/offerUse")
public class BizBehaviorOfferStaisticsController extends BaseController
{
    @Autowired
    private IBizBehaviorOfferStaisticsService bizBehaviorOfferStaisticsService;

    /**
     * 查询用户行为统计_装修报价使用量统计列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:list')")
    @ApiOperation(value = "装修报价使用量")
    @GetMapping("/list")
    public AjaxResult list(BizBehaviorOfferStaistics bizBehaviorOfferStaistics)
    {
        List<BizBehaviorOfferStaistics> list = bizBehaviorOfferStaisticsService.selectBizBehaviorOfferStaisticsList(bizBehaviorOfferStaistics);
        return AjaxResult.success(list);
    }

    /**
     * 导出用户行为统计_装修报价使用量统计列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:export')")
    @Log(title = "用户行为统计_装修报价使用量统计", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizBehaviorOfferStaistics bizBehaviorOfferStaistics)
    {
        List<BizBehaviorOfferStaistics> list = bizBehaviorOfferStaisticsService.selectBizBehaviorOfferStaisticsList(bizBehaviorOfferStaistics);
        ExcelUtil<BizBehaviorOfferStaistics> util = new ExcelUtil<BizBehaviorOfferStaistics>(BizBehaviorOfferStaistics.class);
        util.exportExcel(response, list, "用户行为统计_装修报价使用量统计数据");
    }

    /**
     * 新增用户行为统计_装修报价使用量统计
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:add')")
    @Log(title = "用户行为统计_装修报价使用量统计", businessType = BusinessType.INSERT)
    @ApiOperation(value = "新增_装修报价使用量")
    @PostMapping
    public AjaxResult add(@RequestBody BizBehaviorOfferStaistics bizBehaviorOfferStaistics)
    {
        return toAjax(bizBehaviorOfferStaisticsService.insertBizBehaviorOfferStaistics(bizBehaviorOfferStaistics));
    }
}
