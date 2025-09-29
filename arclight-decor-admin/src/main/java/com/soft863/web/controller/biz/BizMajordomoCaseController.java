package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizMajordomoCase;
import com.soft863.biz.service.IBizMajordomoCaseService;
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
 * 管家案例Controller
 *
 * @author tianyakun
 * @date 2025-04-17
 */
@RestController
@RequestMapping("/biz/majordomoCase")
@Api(tags = "PC端_管家案例")
public class BizMajordomoCaseController extends BaseController {
    @Autowired
    private IBizMajordomoCaseService bizMajordomoCaseService;

    /**
     * 查询管家案例列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "案例列表")
    public TableDataInfo list(BizMajordomoCase bizMajordomoCase) {
        startPage();
        List<BizMajordomoCase> list = bizMajordomoCaseService.selectBizMajordomoCaseList(bizMajordomoCase);
        return getDataTable(list);
    }

    /**
     * 获取管家案例详细信息
     */
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "案例详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bizMajordomoCaseService.selectBizMajordomoCaseById(id));
    }

    /**
     * 修改管家案例
     */
    @Log(title = "管家案例", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改管家案例")
    public AjaxResult edit(@RequestBody BizMajordomoCase bizMajordomoCase) {
        return toAjax(bizMajordomoCaseService.updateBizMajordomoCase(bizMajordomoCase));
    }

}
