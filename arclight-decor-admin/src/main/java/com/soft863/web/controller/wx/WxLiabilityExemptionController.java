package com.soft863.web.controller.wx;

import com.soft863.biz.service.ISysLiabilityExemptionService;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 免责Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "wx_小程序免责声明")
@RequestMapping("/wx/exemption")
public class WxLiabilityExemptionController extends BaseController {
    @Autowired
    private ISysLiabilityExemptionService sysLiabilityExemptionService;


    /**
     * 获取免责详细信息
     */
    //@PreAuthorizee("@ss.hasPermi('system:exemption:query')")
    @ApiOperation(value = "免责详情")
    @GetMapping(value = "/{type}")
    public AjaxResult getInfo(@PathVariable("type") String type) {
        return success(sysLiabilityExemptionService.selectSysLiabilityExemptionByType(type));
    }

}
