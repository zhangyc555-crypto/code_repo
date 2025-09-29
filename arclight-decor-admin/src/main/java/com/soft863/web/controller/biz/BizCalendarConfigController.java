package com.soft863.web.controller.biz;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.BizCalendarConfig;
import com.soft863.biz.service.IBizCalendarConfigService;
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
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 日历配置Controller
 *
 * @author soft863
 * @date 2025-04-14
 */
@RestController
@Api(tags = "PC端_日历配置")
@RequestMapping("/calendar/config")
public class BizCalendarConfigController extends BaseController
{
    @Autowired
    private IBizCalendarConfigService bizCalendarConfigService;

    /**
     * 查询日历配置列表
     */
    //@PreAuthorize("@ss.hasPermi('system:config:list')")
    @ApiOperation(value = "日历配置列表")
    @GetMapping("/list")
    public TableDataInfo list(BizCalendarConfig bizCalendarConfig)
    {
        startPage();
        List<BizCalendarConfig> list = bizCalendarConfigService.selectBizCalendarConfigList(bizCalendarConfig);
        return getDataTable(list);
    }

    /**
     * 导出日历配置列表
     */
    //@PreAuthorize("@ss.hasPermi('system:config:export')")
    @Log(title = "日历配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizCalendarConfig bizCalendarConfig)
    {
        List<BizCalendarConfig> list = bizCalendarConfigService.selectBizCalendarConfigList(bizCalendarConfig);
        ExcelUtil<BizCalendarConfig> util = new ExcelUtil<BizCalendarConfig>(BizCalendarConfig.class);
        util.exportExcel(response, list, "日历配置数据");
    }

    /**
     * 获取日历配置详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:config:query')")
    @ApiOperation(value = "日历配置详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bizCalendarConfigService.selectBizCalendarConfigById(id));
    }

    /**
     * 新增日历配置
     */
    //@PreAuthorize("@ss.hasPermi('system:config:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @ApiOperation(value = "新增_日历配置")
    @Log(title = "日历配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizCalendarConfig bizCalendarConfig)
    {
        return toAjax(bizCalendarConfigService.insertBizCalendarConfig(bizCalendarConfig));
    }

    /**
     * 修改日历配置
     */
    //@PreAuthorize("@ss.hasPermi('system:config:edit')")
    @ApiOperation(value = "编辑_日历配置")
    @Log(title = "日历配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizCalendarConfig bizCalendarConfig)
    {
        return toAjax(bizCalendarConfigService.updateBizCalendarConfig(bizCalendarConfig));
    }

    /**
     * 删除日历配置
     */
    //@PreAuthorize("@ss.hasPermi('system:config:remove')")
    @ApiOperation(value = "删除_日历配置")
    @Log(title = "日历配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bizCalendarConfigService.deleteBizCalendarConfigByIds(ids));
    }

    @ApiOperation(value = "模版下载_日历配置")
    @Log(title = "日历配置", businessType = BusinessType.INSERT)
    @PostMapping("/downloadCalendar")
    public void downloadCalendar(HttpServletResponse response)
    {
        List<BizCalendarConfig> list = new ArrayList<>();
        ExcelUtil<BizCalendarConfig> util = new ExcelUtil<BizCalendarConfig>(BizCalendarConfig.class);
        util.exportExcel(response, list, "日历配置数据");
    }

    @ApiOperation(value = "导入_日历配置")
    @Log(title = "日历配置", businessType = BusinessType.INSERT)
    @PostMapping("/importCalendar")
    public AjaxResult importCalendar(MultipartFile file) throws Exception
    {
        if (file == null) {
            return AjaxResult.error("文件不可为空");
        }
        ExcelUtil<BizCalendarConfig> util = new ExcelUtil<>(BizCalendarConfig.class);
        List<BizCalendarConfig> exList = util.importExcel(file.getInputStream());
        return bizCalendarConfigService.importCalendar(exList);
    }
}
