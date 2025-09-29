package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizArchitectCollect;
import com.soft863.biz.service.IBizArchitectCollectService;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 设计师案例Controller
 *
 * @author tianyakun
 * @date 2025-03-31
 */
@RestController
@RequestMapping("/wx/architectCollect")
@Api(tags = "wx_设计师收藏")
public class WxArchitectCollectController extends BaseController {

    @Autowired
    private IBizArchitectCollectService bizArchitectCollectService;

    @PostMapping(value = "/addOrDelete")
    @ApiOperation(value = "收藏/取消收藏")
    public AjaxResult addOrDelete(@RequestBody BizArchitectCollect bizArchitectCollect) {
        return success(bizArchitectCollectService.addOrDelete(bizArchitectCollect));
    }

}
