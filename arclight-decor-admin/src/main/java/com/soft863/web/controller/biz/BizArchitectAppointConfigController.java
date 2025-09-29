package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizArchitectAppointConfig;
import com.soft863.biz.domain.request.BizArchitectAppointConfigUpdateVO;
import com.soft863.biz.service.IBizArchitectAppointConfigService;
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
 * 设计师量房预约配置Controller
 *
 * @author tianyakun
 * @date 2025-03-31
 */
@RestController
@RequestMapping("/biz/config")
@Api(tags = "PC端_设计师量房预约配置")
public class BizArchitectAppointConfigController extends BaseController {
    @Autowired
    private IBizArchitectAppointConfigService bizArchitectAppointConfigService;

    /**
     * 月预约配置列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:list')")
    @GetMapping("/monthAppointConfigList")
    @ApiOperation(value = "月预约配置列表")
    public AjaxResult monthAppointConfigList(BizArchitectAppointConfig bizArchitectAppointConfig) {
        return success(bizArchitectAppointConfigService.monthAppointConfigList(bizArchitectAppointConfig));
    }

    /**
     * 下周预约配置列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:list')")
    @GetMapping("/nextWeekAppointConfigList")
    @ApiOperation(value = "下周预约配置列表")
    public AjaxResult nextWeekAppointConfigList() {
        return success(bizArchitectAppointConfigService.nextWeekAppointConfigList());
    }

    /**
     * 导出设计师量房预约配置列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:export')")
    @Log(title = "设计师量房预约配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ApiOperation(value = "导出设计师量房预约配置列表")
    public void export(HttpServletResponse response, BizArchitectAppointConfig bizArchitectAppointConfig) {
        List<BizArchitectAppointConfig> list = bizArchitectAppointConfigService.selectBizArchitectAppointConfigList(bizArchitectAppointConfig);
        ExcelUtil<BizArchitectAppointConfig> util = new ExcelUtil<BizArchitectAppointConfig>(BizArchitectAppointConfig.class);
        util.exportExcel(response, list, "设计师量房预约配置数据");
    }

    /**
     * 获取设计师量房预约配置详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取设计师量房预约配置详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizArchitectAppointConfigService.selectBizArchitectAppointConfigById(id));
    }

    /**
     * 新增设计师量房预约配置
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "设计师量房预约配置", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增设计师量房预约配置")
    public AjaxResult add(@RequestBody BizArchitectAppointConfig bizArchitectAppointConfig) {
        return toAjax(bizArchitectAppointConfigService.insertBizArchitectAppointConfig(bizArchitectAppointConfig));
    }

    /**
     * 修改设计师量房预约配置
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:edit')")
    @Log(title = "设计师量房预约配置", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改")
    public AjaxResult edit(@RequestBody BizArchitectAppointConfigUpdateVO updateVO) {
        return toAjax(bizArchitectAppointConfigService.updateBizArchitectAppointConfig(updateVO));
    }

    /**
     * 删除设计师量房预约配置
     */
    //@PreAuthorize("@ss.hasPermi('biz:config:remove')")
    @Log(title = "设计师量房预约配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除设计师量房预约配置")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizArchitectAppointConfigService.deleteBizArchitectAppointConfigByIds(ids));
    }
}
