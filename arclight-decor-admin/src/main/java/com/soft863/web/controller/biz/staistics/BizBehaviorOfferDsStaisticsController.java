package com.soft863.web.controller.biz.staistics;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.staistics.BizBehaviorOfferDsStaistics;
import com.soft863.biz.service.IBizBehaviorOfferDsStaisticsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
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
@Api(tags = "PC_用户行为统计_装修报价下载量和分享量")
@RequestMapping("/system/offerDs")
public class BizBehaviorOfferDsStaisticsController extends BaseController
{
    @Autowired
    private IBizBehaviorOfferDsStaisticsService bizBehaviorOfferDsStaisticsService;

    /**
     * 查询用户行为统计_装修报价使用量统计列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:list')")
    @ApiOperation(value = "装修报价下载量和分享量")
    @GetMapping("/list")
    public AjaxResult list(BizBehaviorOfferDsStaistics bizBehaviorOfferDsStaistics)
    {
        List<BizBehaviorOfferDsStaistics> list = bizBehaviorOfferDsStaisticsService.selectBizBehaviorOfferDsStaisticsList(bizBehaviorOfferDsStaistics);
        return AjaxResult.success(list);
    }

    /**
     * 导出用户行为统计_装修报价使用量统计列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:export')")
    @Log(title = "用户行为统计_装修报价使用量统计", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizBehaviorOfferDsStaistics bizBehaviorOfferDsStaistics)
    {
        List<BizBehaviorOfferDsStaistics> list = bizBehaviorOfferDsStaisticsService.selectBizBehaviorOfferDsStaisticsList(bizBehaviorOfferDsStaistics);
        ExcelUtil<BizBehaviorOfferDsStaistics> util = new ExcelUtil<BizBehaviorOfferDsStaistics>(BizBehaviorOfferDsStaistics.class);
        util.exportExcel(response, list, "用户行为统计_装修报价使用量统计数据");
    }

    @Log(title = "用户行为统计_装修报价使用量统计", businessType = BusinessType.INSERT)
    @ApiOperation(value = "新增_装修报价下载量和分享量")
    @PostMapping
    public AjaxResult add(@RequestBody BizBehaviorOfferDsStaistics bizBehaviorOfferDsStaistics)
    {
        return toAjax(bizBehaviorOfferDsStaisticsService.insertBizBehaviorOfferDsStaistics(bizBehaviorOfferDsStaistics));
    }
}
