package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizMajordomoCase;
import com.soft863.biz.service.IBizMajordomoCaseService;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.system.service.ISysUserService;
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
@RequestMapping("/wx/majordomoCase")
@Api(tags = "wx_管家案例")
public class WxMajordomoCaseController extends BaseController {
    @Autowired
    private IBizMajordomoCaseService bizMajordomoCaseService;
    @Autowired
    private ISysUserService userService;

    /**
     * 查询管家案例列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "客户获取管家案例列表")
    public TableDataInfo list(@RequestParam Long userId) {
        startPage();
        BizMajordomoCase bizMajordomoCase= new BizMajordomoCase();
        bizMajordomoCase.setMajordomoUserId(userId);
        List<BizMajordomoCase> list = bizMajordomoCaseService.selectBizMajordomoCaseList(bizMajordomoCase);
        return getDataTable(list);
    }

    /**
     * 获取管家案例详细信息
     */
    @GetMapping(value = "/clientGetDetail")
    @ApiOperation(value = "客户获取案例详细信息")
    public AjaxResult clientGetDetail(@RequestParam Long id) {
        return success(bizMajordomoCaseService.selectBizMajordomoCaseById(id));
    }

    @GetMapping(value = "/majordomoGetDetail")
    @ApiOperation(value = "管家获取案例详细信息")
    public AjaxResult majordomoGetDetail(@RequestParam Long id) {
        return success(bizMajordomoCaseService.selectBizMajordomoCaseById(id));
    }

    @GetMapping(value = "/editMajordomoCase")
    @ApiOperation(value = "编辑_管家案例")
    public AjaxResult editMajordomoCase(@RequestParam("id") Long id,
                                        @RequestParam("caseName") String caseName) {
        BizMajordomoCase bizMajordomoCase= new BizMajordomoCase();
        bizMajordomoCase.setId(id);
        bizMajordomoCase.setCaseName(caseName);
        return success(bizMajordomoCaseService.updateBizMajordomoCase(bizMajordomoCase));
    }

    @GetMapping("/myCaseList")
    @ApiOperation(value = "管家获取我的案例列表")
    public TableDataInfo myCaseList() {
        startPage();
        List<BizMajordomoCase> list = null;
        BizMajordomoCase bizMajordomoCase= new BizMajordomoCase();
        /**获取当前登录人信息**/
        SysUser user = userService.selectUserById(SecurityUtils.getUserId());
        if(user != null){
            /**超级管理员和平台运营可看所有**/
            if(user.getRoleKey().equals("admin") || user.getRoleKey().equals("operate")){
                list = bizMajordomoCaseService.selectBizMajordomoCaseList(bizMajordomoCase);
            }
            /**管家只能看自己的**/
            if(user.getRoleKey().equals("majordomo")){
                bizMajordomoCase.setMajordomoUserId(SecurityUtils.getUserId());
                list = bizMajordomoCaseService.selectBizMajordomoCaseList(bizMajordomoCase);
            }
        }
        if(list != null){
            return getDataTable(list);
        }else {
            return null;
        }
    }
}
