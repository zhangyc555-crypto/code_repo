package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizMeasureHouseAppoint;
import com.soft863.biz.service.IBizMeasureHouseAppointService;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 量房预约Controller
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@RestController
@RequestMapping("/biz/appoint")
@Api(tags = "PC端_量房预约")
public class BizMeasureHouseAppointController extends BaseController {
    @Autowired
    private IBizMeasureHouseAppointService bizMeasureHouseAppointService;

    /**
     * 查询量房预约列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:appoint:list')")
    @GetMapping("/list")
    @ApiOperation(value = "量房预约列表")
    public TableDataInfo list(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        startPage();
        List<BizMeasureHouseAppoint> list = bizMeasureHouseAppointService.selectBizMeasureHouseAppointList(bizMeasureHouseAppoint);
        return getDataTable(list);
    }

    /**
     * 导出量房预约列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:appoint:export')")
    @Log(title = "量房预约", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ApiOperation(value = "导出量房预约列表")
    public void export(HttpServletResponse response, BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        List<BizMeasureHouseAppoint> list = bizMeasureHouseAppointService.selectBizMeasureHouseAppointList(bizMeasureHouseAppoint);
        ExcelUtil<BizMeasureHouseAppoint> util = new ExcelUtil<BizMeasureHouseAppoint>(BizMeasureHouseAppoint.class);
        util.exportExcel(response, list, "量房预约数据");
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


    /**
     * 上传户型图/平面图/效果图
     */
    //@PreAuthorize("@ss.hasPermi('biz:appoint:edit')")
    @Log(title = "量房预约", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "上传户型图/平面图/施工图/效果图")
    public AjaxResult edit(@RequestBody BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        return toAjax(bizMeasureHouseAppointService.updateBizMeasureHouseAppoint(bizMeasureHouseAppoint));
    }

    @ApiOperation(value = "上传详细报价")
    @PostMapping("/uploadOfferDetail")
    public AjaxResult uploadOfferDetail(@RequestBody BizMeasureHouseAppoint bizMeasureHouseAppoint) throws Exception {
        return toAjax(bizMeasureHouseAppointService.uploadOfferDetail(bizMeasureHouseAppoint));
    }

    @ApiOperation(value = "上传合同")
    @PostMapping("/uploadContract")
    public AjaxResult uploadContract(@RequestBody BizMeasureHouseAppoint bizMeasureHouseAppoint){
        return toAjax(bizMeasureHouseAppointService.uploadContract(bizMeasureHouseAppoint));
    }
}
