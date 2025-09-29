package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizMeasureHouseClockIn;
import com.soft863.biz.service.IBizMeasureHouseClockInService;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 量房打卡Controller
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@RestController
@RequestMapping("/biz/measureHouseClockIn")
@Api(tags = "PC端_量房打卡")
public class BizMeasureHouseClockInController extends BaseController {
    @Autowired
    private IBizMeasureHouseClockInService bizMeasureHouseClockInService;

    /**
     * 查询量房打卡列表
     */
    //@PreAuthorize("@ss.hasPermi('system:in:list')")
    @GetMapping("/list")
    @ApiOperation(value = "量房打卡列表")
    public AjaxResult list(BizMeasureHouseClockIn bizMeasureHouseClockIn) {
        return success(bizMeasureHouseClockInService.selectBizMeasureHouseClockInList(bizMeasureHouseClockIn));
    }

}
