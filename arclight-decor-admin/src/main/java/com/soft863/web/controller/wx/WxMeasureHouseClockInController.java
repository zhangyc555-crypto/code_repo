package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizMeasureHouseClockIn;
import com.soft863.biz.service.IBizMeasureHouseClockInService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 量房打卡Controller
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@RestController
@RequestMapping("/wx/measureHouseClockIn")
@Api(tags = "wx_量房打卡")
public class WxMeasureHouseClockInController extends BaseController {
    @Autowired
    private IBizMeasureHouseClockInService bizMeasureHouseClockInService;

    /**
     * 查询量房打卡列表
     */
    //@PreAuthorize("@ss.hasPermi('system:in:list')")
    @GetMapping("/list")
    @ApiOperation(value = "量房打卡列表")
    public TableDataInfo list(BizMeasureHouseClockIn bizMeasureHouseClockIn) {
        startPage();
        List<BizMeasureHouseClockIn> list = bizMeasureHouseClockInService.selectBizMeasureHouseClockInList(bizMeasureHouseClockIn);
        return getDataTable(list);
    }

    /**
     * 新增量房打卡
     */
    //@PreAuthorize("@ss.hasPermi('system:in:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "量房打卡", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增量房打卡")
    public AjaxResult add(@RequestBody BizMeasureHouseClockIn bizMeasureHouseClockIn) {
        return toAjax(bizMeasureHouseClockInService.insertBizMeasureHouseClockIn(bizMeasureHouseClockIn));
    }

}
