package com.soft863.web.controller.system;

import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.service.ISysMessageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 消息Controller
 *
 * @author soft863
 * @date 2025-04-01
 */
@RestController
@Api(tags = "PC端_消息通知")
@RequestMapping("/system/message")
public class SysMessageController extends BaseController {
    @Autowired
    private ISysMessageService sysMessageService;

    /**
     * 查询消息列表
     */
    //@PreAuthorize("@ss.hasPermi('system:message:list')")
    @ApiOperation(value = "获取消息列表")
    @GetMapping("/list")
    public TableDataInfo list(SysMessage sysMessage) {
        startPage();
        List<SysMessage> list = sysMessageService.selectList(sysMessage);
        return getDataTable(list);
    }

    /**
     * 获取消息详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:message:query')")
    @ApiOperation(value = "获取消息详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(sysMessageService.selectSysMessageById(id));
    }

    @ApiOperation(value = "获取未读消息数量")
    @GetMapping(value = "/getUnreadCount")
    public AjaxResult getUnreadCount() {
        return success(sysMessageService.getUnreadCount());
    }

    /**
     * 新增消息
     */
    //@PreAuthorize("@ss.hasPermi('system:message:add')")
    @ApiOperation(value = "新增_消息")
    @Log(title = "消息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysMessage sysMessage) {
        return toAjax(sysMessageService.insertSysMessage(sysMessage));
    }

    /**
     * 修改消息
     */
    //@PreAuthorize("@ss.hasPermi('system:message:edit')")
    @ApiOperation(value = "编辑_消息")
    @Log(title = "消息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysMessage sysMessage) {
        return toAjax(sysMessageService.updateSysMessage(sysMessage));
    }

    /**
     * 删除消息
     */
    //@PreAuthorize("@ss.hasPermi('system:message:remove')")
    @ApiOperation(value = "删除_消息")
    @Log(title = "消息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(sysMessageService.deleteSysMessageByIds(ids));
    }
}
