package com.soft863.web.controller.biz;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.common.annotation.RepeatSubmit;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import com.soft863.biz.domain.SysLiabilityExemption;
import com.soft863.biz.service.ISysLiabilityExemptionService;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.core.page.TableDataInfo;

/**
 * 免责Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "PC端_小程序免责声明")
@RequestMapping("/biz/exemption")
public class BizLiabilityExemptionController extends BaseController
{
    @Autowired
    private ISysLiabilityExemptionService sysLiabilityExemptionService;

    /**
     * 导出免责列表
     */
    //@PreAuthorizee("@ss.hasPermi('system:exemption:export')")
    @Log(title = "免责", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysLiabilityExemption sysLiabilityExemption)
    {
        List<SysLiabilityExemption> list = sysLiabilityExemptionService.selectSysLiabilityExemptionList(sysLiabilityExemption);
        ExcelUtil<SysLiabilityExemption> util = new ExcelUtil<SysLiabilityExemption>(SysLiabilityExemption.class);
        util.exportExcel(response, list, "免责数据");
    }

    /**
     * 获取免责详细信息
     */
    //@PreAuthorizee("@ss.hasPermi('system:exemption:query')")
    @ApiOperation(value = "免责详情")
    @GetMapping(value = "/{type}")
    public AjaxResult getInfo(@PathVariable("type") String type)
    {
        return success(sysLiabilityExemptionService.selectSysLiabilityExemptionByType(type));
    }

    /**
     * 新增免责
     */
    //@PreAuthorizee("@ss.hasPermi('system:exemption:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "免责新增")
    @Log(title = "免责", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysLiabilityExemption sysLiabilityExemption)
    {
        return toAjax(sysLiabilityExemptionService.insertSysLiabilityExemption(sysLiabilityExemption));
    }

    /**
     * 修改免责
     */
    //@PreAuthorizee("@ss.hasPermi('system:exemption:edit')")
    @ApiOperation(value = "免责修改")
    @Log(title = "免责", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysLiabilityExemption sysLiabilityExemption)
    {
        return toAjax(sysLiabilityExemptionService.updateSysLiabilityExemption(sysLiabilityExemption));
    }
}
