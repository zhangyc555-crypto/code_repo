package com.soft863.web.controller.system;

import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.system.domain.SysMessageSettings;
import com.soft863.system.service.ISysMessageSettingsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 消息设置Controller
 *
 * @author tianyakun
 * @date 2025-04-21
 */
@RestController
@RequestMapping("/system/messageSettings")
@Api(tags = "PC端_消息配置")
    public class SysMessageSettingsController extends BaseController {
    @Autowired
    private ISysMessageSettingsService sysMessageSettingsService;

    /**
     * 查询消息设置列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "消息设置列表")
    public TableDataInfo list(SysMessageSettings sysMessageSettings) {
        startPage();
        List<SysMessageSettings> list = sysMessageSettingsService.selectSysMessageSettingsList(sysMessageSettings);
        return getDataTable(list);
    }


    /**
     * 获取消息设置详细信息
     */
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "消息设置详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(sysMessageSettingsService.selectSysMessageSettingsById(id));
    }

    /**
     * 新增消息设置
     */
    @Log(title = "消息设置", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增消息设置")
    public AjaxResult add(@RequestBody SysMessageSettings sysMessageSettings) {
        return toAjax(sysMessageSettingsService.insertSysMessageSettings(sysMessageSettings));
    }

    /**
     * 修改消息设置
     */
    @Log(title = "消息设置", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改消息设置")
    public AjaxResult edit(@RequestBody SysMessageSettings sysMessageSettings) {
        return toAjax(sysMessageSettingsService.updateSysMessageSettings(sysMessageSettings));
    }

    @PostMapping("/updateStatus")
    @ApiOperation(value = "修改状态")
    public AjaxResult updateStatus(@RequestBody SysMessageSettings sysMessageSettings) {
        return toAjax(sysMessageSettingsService.updateSysMessageSettings(sysMessageSettings));
    }

    /**
     * 删除消息设置
     */
    @Log(title = "消息设置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除消息设置")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(sysMessageSettingsService.deleteSysMessageSettingsByIds(ids));
    }
}
