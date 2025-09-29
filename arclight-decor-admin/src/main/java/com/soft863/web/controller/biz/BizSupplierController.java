package com.soft863.web.controller.biz;

import com.soft863.biz.domain.SysSupplier;
import com.soft863.biz.service.IBizSupplierAuditService;
import com.soft863.biz.service.ISysSupplierService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 供应商Controller
 *
 * @author soft863
 * @date 2025-03-21
 */
@RestController
@Api(tags = "供应商信息")
@RequestMapping("/biz/supplier")
public class BizSupplierController extends BaseController
{
    @Autowired
    private ISysSupplierService sysSupplierService;

    @Autowired
    private ISysUserService userService;

    /**
     * 查询供应商列表
     */
    //@PreAuthorize("@ss.hasPermi('system:supplier:list')")
    @ApiOperation(value = "供应商列表")
    @GetMapping("/list")
    public TableDataInfo list(SysSupplier sysSupplier)
    {
        startPage();
        List<SysSupplier> list = sysSupplierService.selectSysSupplierList(sysSupplier);
        return getDataTable(list);
    }

    @ApiOperation(value = "获取供应商列表")
    @GetMapping("/getList")
    public AjaxResult getList(SysSupplier sysSupplier)
    {
        return success(sysSupplierService.selectSysSupplierList(sysSupplier));
    }

    /**
     * 导出供应商列表
     */
    //@PreAuthorize("@ss.hasPermi('system:supplier:export')")
    @ApiOperation(value = "导出_供应商信息列表")
    @Log(title = "供应商", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysSupplier sysSupplier)
    {
        List<SysSupplier> list = sysSupplierService.selectSysSupplierList(sysSupplier);
        ExcelUtil<SysSupplier> util = new ExcelUtil<SysSupplier>(SysSupplier.class);
        util.exportExcel(response, list, "供应商数据");
    }

    /**
     * 获取供应商详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:supplier:query')")
    @ApiOperation(value = "供应商信息详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(sysSupplierService.selectSysSupplierById(id));
    }

    @ApiOperation(value = "通过供应商登录人获取供应商信息详情")
    @GetMapping(value = "/getSupplierByUserId")
    public AjaxResult getSupplierByUserId()
    {
        return success(sysSupplierService.getSupplierByUserId(SecurityUtils.getUserId()));
    }

    /**
     * 新增供应商
     */
    //@PreAuthorize("@ss.hasPermi('system:supplier:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "新增_供应商信息")
    @Log(title = "供应商", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysSupplier sysSupplier)
    {
        int res = sysSupplierService.insertSysSupplier(sysSupplier);
        if(res == -1){
            return AjaxResult.error("供应商联系电话不能为空！");
        }
        if(res == -2){
            return AjaxResult.error("供应商电话号码是否已经存在！");
        }else {
            return toAjax(res);
        }
    }

    /**
     * 修改供应商
     */
    //@PreAuthorize("@ss.hasPermi('system:supplier:edit')")
    @ApiOperation(value = "修改_供应商信息")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysSupplier sysSupplier)
    {
        int res = sysSupplierService.updateSysSupplier(sysSupplier);
        if(res == -1){
            return AjaxResult.error("暂不能修改审核中的数据！");
        }
        return toAjax(res);
    }

    /**
     * 启用/禁用_供应商信息
     */
    //@PreAuthorize("@ss.hasPermi('system:supplier:edit')")
    @ApiOperation(value = "启用/禁用_供应商信息")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/editEnable")
    public AjaxResult editEnable(@RequestBody SysSupplier sysSupplier)
    {
        int res = sysSupplierService.editEnable(sysSupplier);
        return toAjax(res);
    }

    /**
     * 删除供应商
     */
    //@PreAuthorize("@ss.hasPermi('system:supplier:remove')")
    @ApiOperation(value = "删除_供应商信息")
    @Log(title = "供应商", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sysSupplierService.deleteSysSupplierByIds(ids));
    }

    @ApiOperation(value = "审核_供应商信息")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/audit")
    public AjaxResult audit(@RequestBody SysSupplier sysSupplier)
    {
        return toAjax(sysSupplierService.auditSupplier(sysSupplier));
    }

    @ApiOperation(value = "重置密码")
    @Log(title = "供应商", businessType = BusinessType.UPDATE)
    @PostMapping("/updatePwd/{phone}")
    public AjaxResult updatePwd(@PathVariable("phone") String phone)
    {
        /**重置密码**/
        String password = phone.substring(phone.length()-6);
        return toAjax(userService.updatePwd(phone, SecurityUtils.encryptPassword(password)));
    }

}
