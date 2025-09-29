package com.soft863.web.controller.biz.staistics;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.staistics.BizBehaviorProductOrderStaistics;
import com.soft863.biz.service.IBizBehaviorProductOrderStaisticsService;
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
 * 用户行为统计_商品下单量Controller
 *
 * @author soft863
 * @date 2025-03-25
 */
@RestController
@Api(tags = "PC_用户行为统计_商品下单量")
@RequestMapping("/biz/orderPlace")
public class BizBehaviorProductOrderStaisticsController extends BaseController
{
    @Autowired
    private IBizBehaviorProductOrderStaisticsService bizBehaviorProductOrderStaisticsService;

    /**
     * 查询用户行为统计_商品下单量列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:list')")
    @ApiOperation(value = "商品下单量")
    @GetMapping("/list")
    public AjaxResult list(BizBehaviorProductOrderStaistics bizBehaviorProductOrderStaistics)
    {
        List<BizBehaviorProductOrderStaistics> list = bizBehaviorProductOrderStaisticsService.selectBizBehaviorProductOrderStaisticsList(bizBehaviorProductOrderStaistics);
        return AjaxResult.success(list);
    }

    /**
     * 导出用户行为统计_商品下单量列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:export')")
    @Log(title = "用户行为统计_商品下单量", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizBehaviorProductOrderStaistics bizBehaviorProductOrderStaistics)
    {
        List<BizBehaviorProductOrderStaistics> list = bizBehaviorProductOrderStaisticsService.selectBizBehaviorProductOrderStaisticsList(bizBehaviorProductOrderStaistics);
        ExcelUtil<BizBehaviorProductOrderStaistics> util = new ExcelUtil<BizBehaviorProductOrderStaistics>(BizBehaviorProductOrderStaistics.class);
        util.exportExcel(response, list, "用户行为统计_商品下单量数据");
    }

    /**
     * 新增用户行为统计_商品下单量
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:add')")
    @Log(title = "用户行为统计_商品下单量", businessType = BusinessType.INSERT)
    @ApiOperation(value = "新增_商品下单量")
    @PostMapping
    public AjaxResult add(@RequestBody BizBehaviorProductOrderStaistics bizBehaviorProductOrderStaistics)
    {
        return toAjax(bizBehaviorProductOrderStaisticsService.insertBizBehaviorProductOrderStaistics(bizBehaviorProductOrderStaistics));
    }
}
