package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizMeasureHouseAppointConfig;
import com.soft863.biz.domain.BizMeasureHouseCost;
import com.soft863.biz.service.IBizMeasureHouseAppointConfigService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 量房预约配置Controller
 *
 * @author tianyakun
 * @date 2025-03-28
 */
@RestController
@RequestMapping("/biz/appointConfig")
@Api(tags = "PC端_量房预约配置")
public class BizMeasureHouseAppointConfigController extends BaseController {
    @Autowired
    private IBizMeasureHouseAppointConfigService bizMeasureHouseAppointConfigService;

    /**
     * 查询量房预约配置列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询量房预约配置列表")
    public AjaxResult list(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        return success(bizMeasureHouseAppointConfigService.selectBizMeasureHouseAppointConfigList(bizMeasureHouseAppointConfig));
    }

    /**
     * 导出量房预约配置列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:export')")
    @Log(title = "量房预约配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ApiOperation(value = "导出量房预约配置列表")
    public void export(HttpServletResponse response, BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        List<BizMeasureHouseAppointConfig> list = bizMeasureHouseAppointConfigService.selectBizMeasureHouseAppointConfigList(bizMeasureHouseAppointConfig);
        ExcelUtil<BizMeasureHouseAppointConfig> util = new ExcelUtil<BizMeasureHouseAppointConfig>(BizMeasureHouseAppointConfig.class);
        util.exportExcel(response, list, "量房预约配置数据");
    }

    /**
     * 获取量房预约配置详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取量房预约配置详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizMeasureHouseAppointConfigService.selectBizMeasureHouseAppointConfigById(id));
    }

    /**
     * 新增量房预约配置
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "量房预约配置", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增量房预约配置")
    public AjaxResult add(@RequestBody BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        return toAjax(bizMeasureHouseAppointConfigService.insertBizMeasureHouseAppointConfig(bizMeasureHouseAppointConfig));
    }

    /**
     * 修改量房预约配置
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:edit')")
    @Log(title = "量房预约配置", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改量房预约配置")
    public AjaxResult edit(@RequestBody BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        return toAjax(bizMeasureHouseAppointConfigService.updateBizMeasureHouseAppointConfig(bizMeasureHouseAppointConfig));
    }

    @Log(title = "量房预约配置", businessType = BusinessType.UPDATE)
    @PostMapping("/updateStatus")
    @ApiOperation(value = "修改量房预约配置状态")
    public AjaxResult updateStatus(@RequestBody BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig) {
        return toAjax(bizMeasureHouseAppointConfigService.updateStatus(bizMeasureHouseAppointConfig));
    }

    /**
     * 删除量房预约配置
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:remove')")
    @Log(title = "量房预约配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除量房预约配置")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizMeasureHouseAppointConfigService.deleteBizMeasureHouseAppointConfigByIds(ids));
    }

    /**
     * 获取量房费用
     *
     * @return
     */
    @GetMapping("/getMeasureCost")
    @ApiOperation(value = "获取量房费用")
    public AjaxResult getMeasureCost() {
        return success(bizMeasureHouseAppointConfigService.getMeasureCost());
    }

    /**
     * 设置量房费用
     *
     * @return
     */
    @PostMapping("/updateMeasureCost")
    @ApiOperation(value = "设置量房费用")
    public AjaxResult updateMeasureCost(@RequestBody BizMeasureHouseCost bizMeasureHouseCost) {
        return success(bizMeasureHouseAppointConfigService.updateMeasureCost(bizMeasureHouseCost));
    }
}
