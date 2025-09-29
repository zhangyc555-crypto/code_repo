package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizContract;
import com.soft863.biz.domain.response.BizContractVO;
import com.soft863.biz.service.IBizContractService;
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
 * 平台-合同管理Controller
 *
 * @author tianyakun
 * @date 2025-03-24
 */
@RestController
@Api(tags = "PC端_合同管理")
@RequestMapping("/biz/contract")
public class BizContractController extends BaseController {
    @Autowired
    private IBizContractService bizContractService;

    /**
     * 查询平台-合同管理列表
     */
//    @PreAuthorize("@ss.hasPermi('biz:contract:list')")
    @GetMapping("/list")
    @ApiOperation(value = "合同列表")
    public TableDataInfo list(BizContract bizContract) {
        startPage();
        List<BizContractVO> list = bizContractService.selectBizContractList(bizContract);
        return getDataTable(list);
    }

    @GetMapping("/getListByClientId")
    @ApiOperation(value = "根据客户id获取合同列表")
    public TableDataInfo getListByClientId(BizContract bizContract) {
        startPage();
        List<BizContractVO> list = bizContractService.getListByClientId(bizContract);
        return getDataTable(list);
    }

    /**
     * 导出平台-合同管理列表
     */
//    @PreAuthorize("@ss.hasPermi('biz:contract:export')")
    @Log(title = "平台-合同管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizContract bizContract) {
        List<BizContractVO> list = bizContractService.selectBizContractList(bizContract);
        ExcelUtil<BizContractVO> util = new ExcelUtil<>(BizContractVO.class);
        util.exportExcel(response, list, "平台-合同管理数据");
    }

    /**
     * 获取平台-合同管理详细信息
     */
//    @PreAuthorize("@ss.hasPermi('biz:contract:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "合同详情")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizContractService.selectBizContractById(id));
    }

    /**
     * 新增平台-合同管理
     */
//    @PreAuthorize("@ss.hasPermi('biz:contract:add')")
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "平台-合同管理", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增合同")
    public AjaxResult add(@RequestBody BizContract bizContract) {
        return toAjax(bizContractService.insertBizContract(bizContract));
    }

    /**
     * 修改平台-合同管理
     */
//    @PreAuthorize("@ss.hasPermi('biz:contract:edit')")
    @Log(title = "平台-合同管理", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改合同")
    public AjaxResult edit(@RequestBody BizContract bizContract) {
        return toAjax(bizContractService.updateBizContract(bizContract));
    }

    /**
     * 删除平台-合同管理
     */
//    @PreAuthorize("@ss.hasPermi('biz:contract:remove')")
    @Log(title = "平台-合同管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除合同")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bizContractService.deleteBizContractByIds(ids));
    }
}
