package com.soft863.web.controller.biz.staistics;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.staistics.BizBehaviorCaseVsStaistics;
import com.soft863.biz.service.IBizBehaviorCaseVsStaisticsService;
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
 * 用户行为统计_装修案例浏览量和分享量统计Controller
 *
 * @author soft863
 * @date 2025-03-25
 */
@RestController
@Api(tags = "PC_用户行为统计_装修案例浏览量和分享量")
@RequestMapping("/biz/caseVs")
public class BizBehaviorCaseVsStaisticsController extends BaseController
{
    @Autowired
    private IBizBehaviorCaseVsStaisticsService bizBehaviorCaseVsStaisticsService;

    /**
     * 查询用户行为统计_装修案例浏览量和分享量统计列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:list')")
    @ApiOperation(value = "装修案例浏览量和分享量统计列表")
    @GetMapping("/list")
    public AjaxResult list(BizBehaviorCaseVsStaistics bizBehaviorCaseVsStaistics)
    {
        List<BizBehaviorCaseVsStaistics> list = bizBehaviorCaseVsStaisticsService.selectBizBehaviorCaseVsStaisticsList(bizBehaviorCaseVsStaistics);
        return AjaxResult.success(list);
    }

    /**
     * 导出用户行为统计_装修案例浏览量和分享量统计列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:export')")
    @Log(title = "用户行为统计_装修案例浏览量和分享量统计", businessType = BusinessType.EXPORT)
    @ApiOperation(value = "导出装修案例浏览量和分享量统计")
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizBehaviorCaseVsStaistics bizBehaviorCaseVsStaistics)
    {
        List<BizBehaviorCaseVsStaistics> list = bizBehaviorCaseVsStaisticsService.selectBizBehaviorCaseVsStaisticsList(bizBehaviorCaseVsStaistics);
        ExcelUtil<BizBehaviorCaseVsStaistics> util = new ExcelUtil<BizBehaviorCaseVsStaistics>(BizBehaviorCaseVsStaistics.class);
        util.exportExcel(response, list, "用户行为统计_装修案例浏览量和分享量统计数据");
    }

    /**
     * 新增用户行为统计_装修案例浏览量和分享量统计
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:add')")
    @Log(title = "用户行为统计_装修案例浏览量和分享量统计", businessType = BusinessType.INSERT)
    @ApiOperation(value = "新增装修案例浏览量和分享量统计")
    @PostMapping
    public AjaxResult add(@RequestBody BizBehaviorCaseVsStaistics bizBehaviorCaseVsStaistics)
    {
        return toAjax(bizBehaviorCaseVsStaisticsService.insertBizBehaviorCaseVsStaistics(bizBehaviorCaseVsStaistics));
    }
}
