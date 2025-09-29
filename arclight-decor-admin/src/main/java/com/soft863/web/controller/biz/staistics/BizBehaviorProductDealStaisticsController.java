package com.soft863.web.controller.biz.staistics;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.staistics.BizBehaviorProductDealStaistics;
import com.soft863.biz.service.IBizBehaviorProductDealStaisticsService;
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
 * 用户行为统计_商品成交金额Controller
 *
 * @author soft863
 * @date 2025-03-25
 */
@RestController
@Api(tags = "PC_用户行为统计_商品成交量")
@RequestMapping("/biz/orderDeal")
public class BizBehaviorProductDealStaisticsController extends BaseController
{
    @Autowired
    private IBizBehaviorProductDealStaisticsService bizBehaviorProductDealStaisticsService;

    /**
     * 查询用户行为统计_商品成交金额列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:list')")
    @ApiOperation(value = "商品成交金额")
    @GetMapping("/list")
    public AjaxResult list(BizBehaviorProductDealStaistics bizBehaviorProductDealStaistics)
    {
        List<BizBehaviorProductDealStaistics> list = bizBehaviorProductDealStaisticsService.selectBizBehaviorProductDealStaisticsList(bizBehaviorProductDealStaistics);
        return AjaxResult.success(list);
    }

    /**
     * 导出用户行为统计_商品成交金额列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:export')")
    @Log(title = "用户行为统计_商品成交金额", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizBehaviorProductDealStaistics bizBehaviorProductDealStaistics)
    {
        List<BizBehaviorProductDealStaistics> list = bizBehaviorProductDealStaisticsService.selectBizBehaviorProductDealStaisticsList(bizBehaviorProductDealStaistics);
        ExcelUtil<BizBehaviorProductDealStaistics> util = new ExcelUtil<BizBehaviorProductDealStaistics>(BizBehaviorProductDealStaistics.class);
        util.exportExcel(response, list, "用户行为统计_商品成交金额数据");
    }

    /**
     * 新增用户行为统计_商品成交金额
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:add')")
    @Log(title = "用户行为统计_商品成交金额", businessType = BusinessType.INSERT)
    @ApiOperation(value = "新增_商品成交金额")
    @PostMapping
    public AjaxResult add(@RequestBody BizBehaviorProductDealStaistics bizBehaviorProductDealStaistics)
    {
        return toAjax(bizBehaviorProductDealStaisticsService.insertBizBehaviorProductDealStaistics(bizBehaviorProductDealStaistics));
    }
}
