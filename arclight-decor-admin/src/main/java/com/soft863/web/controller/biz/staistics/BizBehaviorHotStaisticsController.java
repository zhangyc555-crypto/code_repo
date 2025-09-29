package com.soft863.web.controller.biz.staistics;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.staistics.BizBehaviorHotStaistics;
import com.soft863.biz.service.IBizBehaviorHotStaisticsService;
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
 * 用户行为统计_热门功能统计Controller
 *
 * @author soft863
 * @date 2025-03-25
 */
@RestController
@Api(tags = "PC_用户行为统计_热门功能使用量")
@RequestMapping("/biz/hot")
public class BizBehaviorHotStaisticsController extends BaseController
{
    @Autowired
    private IBizBehaviorHotStaisticsService bizBehaviorHotStaisticsService;

    /**
     * 查询用户行为统计_热门功能统计列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:list')")
    @GetMapping("/list")
    @ApiOperation(value = "热门功能使用量")
    public AjaxResult list(BizBehaviorHotStaistics bizBehaviorHotStaistics)
    {
        List<BizBehaviorHotStaistics> list = bizBehaviorHotStaisticsService.selectBizBehaviorHotStaisticsList(bizBehaviorHotStaistics);
        return AjaxResult.success(list);
    }

    /**
     * 导出用户行为统计_热门功能统计列表
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:export')")
    @Log(title = "用户行为统计_热门功能统计", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizBehaviorHotStaistics bizBehaviorHotStaistics)
    {
        List<BizBehaviorHotStaistics> list = bizBehaviorHotStaisticsService.selectBizBehaviorHotStaisticsList(bizBehaviorHotStaistics);
        ExcelUtil<BizBehaviorHotStaistics> util = new ExcelUtil<BizBehaviorHotStaistics>(BizBehaviorHotStaistics.class);
        util.exportExcel(response, list, "用户行为统计_热门功能统计数据");
    }

    /**
     * 新增用户行为统计_热门功能统计
     */
    //@PreAuthorize("@ss.hasPermi('system:staistics:add')")
    @Log(title = "用户行为统计_热门功能统计", businessType = BusinessType.INSERT)
    @ApiOperation(value = "新增_热门功能使用量")
    @PostMapping
    public AjaxResult add(@RequestBody BizBehaviorHotStaistics bizBehaviorHotStaistics)
    {
        return toAjax(bizBehaviorHotStaisticsService.insertBizBehaviorHotStaistics(bizBehaviorHotStaistics));
    }
}
