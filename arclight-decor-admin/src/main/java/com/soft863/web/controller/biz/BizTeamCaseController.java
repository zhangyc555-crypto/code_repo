package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizTeamCase;
import com.soft863.biz.service.IBizTeamCaseService;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 团队案例Controller
 *
 * @author tianyakun
 * @date 2025-04-17
 */
@RestController
@RequestMapping("/biz/teamCase")
@Api(tags = "PC端_团队案例")
public class BizTeamCaseController extends BaseController {
    @Autowired
    private IBizTeamCaseService bizTeamCaseService;

    /**
     * 查询团队案例列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "案例列表")
    public TableDataInfo list(BizTeamCase bizTeamCase) {
        startPage();
        List<BizTeamCase> list = bizTeamCaseService.selectBizTeamCaseList(bizTeamCase);
        return getDataTable(list);
    }

    /**
     * 获取团队案例详细信息
     */
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "案例详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizTeamCaseService.selectBizTeamCaseById(id));
    }

    /**
     * 修改团队案例
     */
    @Log(title = "团队案例", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改团队案例")
    public AjaxResult edit(@RequestBody BizTeamCase bizTeamCase) {
        return toAjax(bizTeamCaseService.updateBizTeamCase(bizTeamCase));
    }

}
