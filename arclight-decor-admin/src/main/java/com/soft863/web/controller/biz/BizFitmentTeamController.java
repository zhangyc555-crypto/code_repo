package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizFitmentTeam;
import com.soft863.biz.domain.response.BizFitmentTeamVO;
import com.soft863.biz.service.IBizFitmentTeamService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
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
 * 装修团队Controller
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@RestController
@RequestMapping("/biz/team")
@Api(tags = "PC端_装修团队")
public class BizFitmentTeamController extends BaseController {
    @Autowired
    private IBizFitmentTeamService bizFitmentTeamService;

    /**
     * 查询装修团队列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:team:list')")
    @GetMapping("/list")
    @ApiOperation(value = "查询装修团队列表")
    public TableDataInfo list(BizFitmentTeam bizFitmentTeam) {
        startPage();
        List<BizFitmentTeamVO> list = bizFitmentTeamService.selectBizFitmentTeamList(bizFitmentTeam);
        return getDataTable(list);
    }

    /**
     * 导出装修团队列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:team:export')")
    @Log(title = "装修团队", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizFitmentTeam bizFitmentTeam) {
        List<BizFitmentTeamVO> list = bizFitmentTeamService.selectBizFitmentTeamList(bizFitmentTeam);
        ExcelUtil<BizFitmentTeamVO> util = new ExcelUtil<BizFitmentTeamVO>(BizFitmentTeamVO.class);
        util.exportExcel(response, list, "装修团队数据");
    }

    /**
     * 获取装修团队详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:team:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "获取装修团队详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizFitmentTeamService.selectBizFitmentTeamVOById(id));
    }

    /**
     * 新增装修团队
     */
    //@PreAuthorize("@ss.hasPermi('biz:team:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "装修团队", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增装修团队")
    public AjaxResult add(@RequestBody BizFitmentTeam bizFitmentTeam) {
        return toAjax(bizFitmentTeamService.insertBizFitmentTeam(bizFitmentTeam));
    }

    /**
     * 装修团队启用/禁用
     */
    //@PreAuthorize("@ss.hasPermi('biz:team:add')")
    @Log(title = "装修团队启用/禁用", businessType = BusinessType.UPDATE)
    @PostMapping("/updateStatus")
    @ApiOperation(value = "装修团队启用/禁用")
    public AjaxResult updateStatus(@RequestBody BizFitmentTeam bizFitmentTeam) {
        return toAjax(bizFitmentTeamService.updateStatus(bizFitmentTeam));
    }

    /**
     * 修改装修团队
     */
    //@PreAuthorize("@ss.hasPermi('biz:team:edit')")
    @Log(title = "装修团队", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改装修团队")
    public AjaxResult edit(@RequestBody BizFitmentTeam bizFitmentTeam) {
        return toAjax(bizFitmentTeamService.updateBizFitmentTeam(bizFitmentTeam));
    }

    /**
     * 删除装修团队
     */
    //@PreAuthorize("@ss.hasPermi('biz:team:remove')")
    @Log(title = "装修团队", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除装修团队")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizFitmentTeamService.deleteBizFitmentTeamByIds(ids));
    }
}
