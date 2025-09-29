package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizMeasureHouseAppoint;
import com.soft863.biz.service.IBizMeasureHouseAppointService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 量房预约Controller
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@RestController
@RequestMapping("/wx/appoint")
@Api(tags = "wx_量房预约")
public class WxMeasureHouseAppointController extends BaseController {

    @Autowired
    private IBizMeasureHouseAppointService bizMeasureHouseAppointService;


    @GetMapping("/configList")
    @ApiOperation(value = "获取量房预约时间段")
    public AjaxResult configList(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        return success(bizMeasureHouseAppointService.configList(bizMeasureHouseAppoint));
    }

    @GetMapping("/architectAppointList")
    @ApiOperation(value = "获取设计师预约情况列表 status 0:关闭 1:可预约 2:已约满")
    public AjaxResult architectAppointList(@Param("architectUserId") Long architectUserId) {
        return success(bizMeasureHouseAppointService.architectAppointList(architectUserId));
    }

    /**
     * 新增量房预约
     */
    //@PreAuthorize("@ss.hasPermi('biz:appoint:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "量房预约", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增量房预约")
    public AjaxResult add(@RequestBody BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        return toAjax(bizMeasureHouseAppointService.insertBizMeasureHouseAppoint(bizMeasureHouseAppoint));
    }

    /**
     * 查询量房预约列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:appoint:list')")
    @GetMapping("/clientGetList")
    @ApiOperation(value = "客户获取量房预约列表")
    public TableDataInfo clientGetList() {
        startPage();
        List<BizMeasureHouseAppoint> list = bizMeasureHouseAppointService.clientGetList();
        return getDataTable(list);
    }

    /**
     * 获取量房预约详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:appoint:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "量房预约详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizMeasureHouseAppointService.selectBizMeasureHouseAppointById(id));
    }

    @PostMapping("/cancelAppoint")
    @ApiOperation(value = "取消预约")
    public AjaxResult cancelAppoint(@RequestBody BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        return toAjax(bizMeasureHouseAppointService.cancelAppoint(bizMeasureHouseAppoint));
    }

    @GetMapping("/taskList")
    @ApiOperation(value = "设计师任务列表")
    public AjaxResult taskList(@RequestParam(value = "userId",required = false) Long userId,
                               @RequestParam(value = "type",required = false) String type) {
        return success(bizMeasureHouseAppointService.taskList(userId,type));
    }

    @PutMapping
    @ApiOperation(value = "设计师上传户型图/平面图/施工图/效果图")
    public AjaxResult edit(@RequestBody BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        return toAjax(bizMeasureHouseAppointService.updateBizMeasureHouseAppoint(bizMeasureHouseAppoint));
    }

    @GetMapping("/detailOffer")
    @ApiOperation(value = "详细报价")
    public AjaxResult detailOffer(@RequestParam Long appointId) {
        return success(bizMeasureHouseAppointService.detailOffer(appointId));
    }
}
