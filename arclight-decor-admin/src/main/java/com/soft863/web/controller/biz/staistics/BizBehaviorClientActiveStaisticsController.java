package com.soft863.web.controller.biz.staistics;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.staistics.BizBehaviorClientActiveStaistics;
import com.soft863.biz.service.IBizBehaviorClientActiveStaisticsService;
import io.swagger.annotations.Api;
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
import com.soft863.common.core.page.TableDataInfo;

/**
 * 用户行为统计_用户活跃量Controller
 *
 * @author soft863
 * @date 2025-04-25
 */
@RestController
@Api(tags = "PC_用户行为统计_用户活跃量")
@RequestMapping("/biz/active")
public class BizBehaviorClientActiveStaisticsController extends BaseController
{
    @Autowired
    private IBizBehaviorClientActiveStaisticsService bizBehaviorClientActiveStaisticsService;

    /**
     * 查询用户行为统计_用户活跃量列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics)
    {
        startPage();
        List<BizBehaviorClientActiveStaistics> list = bizBehaviorClientActiveStaisticsService.selectBizBehaviorClientActiveStaisticsList(bizBehaviorClientActiveStaistics);
        return getDataTable(list);
    }

    /**
     * 导出用户行为统计_用户活跃量列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:export')")
    @Log(title = "用户行为统计_用户活跃量", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics)
    {
        List<BizBehaviorClientActiveStaistics> list = bizBehaviorClientActiveStaisticsService.selectBizBehaviorClientActiveStaisticsList(bizBehaviorClientActiveStaistics);
        ExcelUtil<BizBehaviorClientActiveStaistics> util = new ExcelUtil<BizBehaviorClientActiveStaistics>(BizBehaviorClientActiveStaistics.class);
        util.exportExcel(response, list, "用户行为统计_用户活跃量数据");
    }

    /**
     * 新增用户行为统计_用户活跃量
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:add')")
    @Log(title = "用户行为统计_用户活跃量", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics)
    {
        return toAjax(bizBehaviorClientActiveStaisticsService.insertBizBehaviorClientActiveStaistics(bizBehaviorClientActiveStaistics));
    }

}
