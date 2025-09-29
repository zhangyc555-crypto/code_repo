package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizArchitectCase;
import com.soft863.biz.domain.request.BizArchitectCaseListQueryVO;
import com.soft863.biz.service.IBizArchitectCaseService;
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
 * 设计师案例Controller
 *
 * @author tianyakun
 * @date 2025-03-27
 */
@RestController
@RequestMapping("/wx/case")
@Api(tags = "wx_设计师案例")
public class WxArchitectCaseController extends BaseController {

    @Autowired
    private IBizArchitectCaseService bizArchitectCaseService;

    @GetMapping("/myCaseList")
    @ApiOperation(value = "设计师获取我的案例列表")
    public TableDataInfo myCaseList(@RequestParam(value = "showFlag",required = false) String showFlag) {
        startPage();
        List<BizArchitectCase> list = bizArchitectCaseService.myCaseList(showFlag);
        return getDataTable(list);
    }

    @GetMapping("/myCaseStatistics")
    @ApiOperation(value = "设计师获取案例统计")
    public AjaxResult myCaseStatistics() {
        return success(bizArchitectCaseService.myCaseStatistics());
    }


    @GetMapping(value = "/myCaseDetail")
    @ApiOperation(value = "设计师获取案例详细信息")
    public AjaxResult myCaseDetail(@RequestParam("id") Long id) {
        return success(bizArchitectCaseService.myCaseDetail(id));
    }

    /**
     * 新增设计师案例
     */
    @Log(title = "设计师案例", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增设计师案例")
    public AjaxResult add(@RequestBody BizArchitectCase bizArchitectCase) {
        return toAjax(bizArchitectCaseService.insertBizArchitectCase(bizArchitectCase));
    }

    /**
     * 修改设计师案例
     */
    @Log(title = "设计师案例", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改设计师案例")
    public AjaxResult edit(@RequestBody BizArchitectCase bizArchitectCase) {
        return toAjax(bizArchitectCaseService.updateBizArchitectCase(bizArchitectCase));
    }

    @GetMapping("/caseList")
    @ApiOperation(value = "用户获取设计师案例列表")
    public TableDataInfo caseList(@RequestParam("architectUserId") Long architectUserId) {
        startPage();
        List<BizArchitectCase> list = bizArchitectCaseService.caseList(architectUserId);
        return getDataTable(list);
    }

    @GetMapping(value = "/caseDetail")
    @ApiOperation(value = "用户获取设计师案例详细信息")
    public AjaxResult caseDetail(@RequestParam("id") Long id) {
        return success(bizArchitectCaseService.caseDetail(id));
    }

    @GetMapping("/fitmentCaseList")
    @ApiOperation(value = "装修案例列表")
    public TableDataInfo fitmentCaseList(BizArchitectCaseListQueryVO queryVO) {
        startPage();
        List<BizArchitectCase> list = bizArchitectCaseService.fitmentCaseList(queryVO);
        return getDataTable(list);
    }
}
