package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizOrderReturnApplication;
import com.soft863.biz.service.IBizOrderReturnApplicationService;
import com.soft863.common.annotation.Log;
import com.soft863.common.annotation.RepeatSubmit;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 订单退货申请Controller
 *
 * @author tianyakun
 * @date 2025-04-14
 */
@RestController
@RequestMapping("/wx/returnApplication")
@Api(tags = "wx_退货申请")
public class WxOrderReturnApplicationController extends BaseController {
    @Autowired
    private IBizOrderReturnApplicationService bizOrderReturnApplicationService;

    /**
     * 新增订单退货申请
     */
    @RepeatSubmit(interval = 1000, message = "请求过于频繁")
    @Log(title = "订单退货申请", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增订单退货申请")
    public AjaxResult add(@RequestBody BizOrderReturnApplication bizOrderReturnApplication) {
        return toAjax(bizOrderReturnApplicationService.insertBizOrderReturnApplication(bizOrderReturnApplication));
    }

}
