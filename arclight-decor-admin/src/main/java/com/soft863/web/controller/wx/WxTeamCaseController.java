package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizMajordomoCase;
import com.soft863.biz.domain.BizTeamCase;
import com.soft863.biz.service.IBizTeamCaseService;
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
 * 团队案例Controller
 *
 * @author tianyakun
 * @date 2025-04-17
 */
@RestController
@RequestMapping("/wx/teamCase")
@Api(tags = "wx_团队案例")
public class WxTeamCaseController extends BaseController {
    @Autowired
    private IBizTeamCaseService bizTeamCaseService;
    @Autowired
    private ISysUserService userService;

    @GetMapping("/clientGetList")
    @ApiOperation(value = "案例列表")
    public TableDataInfo clientGetList(@RequestParam Long teamId) {
        startPage();
        BizTeamCase bizTeamCase= new BizTeamCase();
        bizTeamCase.setTeamId(teamId);
        List<BizTeamCase> list = bizTeamCaseService.selectBizTeamCaseList(bizTeamCase);
        return getDataTable(list);
    }

    @GetMapping(value = "/clientGetDetail")
    @ApiOperation(value = "客户获取案例详细信息")
    public AjaxResult clientGetDetail(@RequestParam Long id) {
        return success(bizTeamCaseService.selectBizTeamCaseById(id));
    }

    @GetMapping(value = "/leaderGetDetail")
    @ApiOperation(value = "团队负责人获取案例详细信息")
    public AjaxResult teamGetDetail(@RequestParam Long id) {
        return success(bizTeamCaseService.selectBizTeamCaseById(id));
    }

    @GetMapping(value = "/editTeamCase")
    @ApiOperation(value = "编辑_团队案例")
    public AjaxResult editTeamCase(@RequestParam("id") Long id,
                                        @RequestParam("caseName") String caseName) {
        BizTeamCase bizTeamCase = new BizTeamCase();
        bizTeamCase.setId(id);
        bizTeamCase.setCaseName(caseName);
        return success(bizTeamCaseService.updateBizTeamCase(bizTeamCase));
    }

    @GetMapping("/myCaseList")
    @ApiOperation(value = "团队负责人获取案例列表")
    public TableDataInfo myCaseList() {
        startPage();
        List<BizTeamCase> list = null;
        BizTeamCase bizTeamCase= new BizTeamCase();
        /**获取当前登录人信息**/
        SysUser user = userService.selectUserById(SecurityUtils.getUserId());
        if(user != null){
            /**超级管理员和平台运营可看所有**/
            if(user.getRoleKey().equals("admin") || user.getRoleKey().equals("operate")){
                list = bizTeamCaseService.selectBizTeamCaseList(bizTeamCase);
            }
            /**负责人只能看自己的**/
            if(user.getRoleKey().equals("foreman")){
                bizTeamCase.setLeaderId(user.getUserId());
                list = bizTeamCaseService.selectBizTeamCaseList(bizTeamCase);
            }
        }
        return getDataTable(list);
    }

    @GetMapping("/workerGetList")
    @ApiOperation(value = "工人获取案例列表")
    public TableDataInfo workerGetList() {
        startPage();
        List<BizTeamCase> list = null;
        BizTeamCase bizTeamCase= new BizTeamCase();
        /**获取当前登录人信息**/
        SysUser user = userService.selectUserById(SecurityUtils.getUserId());
        if(user != null){
            /**超级管理员和平台运营可看所有**/
            if(user.getRoleKey().equals("admin") || user.getRoleKey().equals("operate")){
                list = bizTeamCaseService.selectBizTeamCaseList(bizTeamCase);
            }
            /**工人只能看自己的**/
            if(user.getRoleKey().equals("worker")){
                bizTeamCase.setWorkerId(user.getUserId());
                list = bizTeamCaseService.selectBizTeamCaseList(bizTeamCase);
            }
        }
        if(list != null){
            return getDataTable(list);
        }else {
            return null;
        }
    }
}
