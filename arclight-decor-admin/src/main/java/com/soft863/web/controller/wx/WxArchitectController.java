package com.soft863.web.controller.wx;

import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 设计师案例Controller
 *
 * @author tianyakun
 * @date 2025-03-31
 */
@RestController
@RequestMapping("/wx/architect")
@Api(tags = "wx_设计师")
public class WxArchitectController extends BaseController {

    @Autowired
    private ISysUserService sysUserService;

    @GetMapping("/list")
    @ApiOperation(value = "设计师列表")
    public AjaxResult list(String fitmentStyle) {
        return success(sysUserService.architectList(fitmentStyle));
    }


    @GetMapping(value = "/{userId}")
    @ApiOperation(value = "设计师详细信息")
    public AjaxResult architectInfo(@PathVariable("userId") Long userId) {
        return success(sysUserService.architectInfo(userId));
    }

    @GetMapping(value = "getArchitectList")
    @ApiOperation(value = "启用的设计师详列表")
    public TableDataInfo getArchitectList() {
        startPage();
        SysUser user = new SysUser();
        user.setStatus("0");
        user.setRoleKey("architect");
        return getDataTable(sysUserService.selectUserList(user));
    }

}
