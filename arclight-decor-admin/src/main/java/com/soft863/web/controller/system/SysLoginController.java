package com.soft863.web.controller.system;

import java.util.List;
import java.util.Set;

import com.soft863.common.utils.uuid.PwdUtil;
import com.soft863.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.SysMenu;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.model.LoginBody;
import com.soft863.common.core.domain.model.LoginUser;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.framework.web.service.SysLoginService;
import com.soft863.framework.web.service.SysPermissionService;
import com.soft863.framework.web.service.TokenService;
import com.soft863.system.service.ISysMenuService;

/**
 * 登录验证
 *
 * @author sys
 */
@RestController
public class SysLoginController
{
    @Autowired
    private SysLoginService loginService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private TokenService tokenService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private PwdUtil pwdUtil;
    /**
     * 登录方法
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody)
    {
        AjaxResult ajax = AjaxResult.success();
        String decodePwd = pwdUtil.decodePwd(loginBody.getPassword());
        // 生成令牌
        String token = loginService.login(loginBody.getUsername(), decodePwd, loginBody.getCode(),
                loginBody.getUuid());
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @GetMapping("getInfo")
    public AjaxResult getInfo()
    {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = userService.selectUserById(loginUser.getUser().getUserId());
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);
        if (!loginUser.getPermissions().equals(permissions))
        {
            loginUser.setPermissions(permissions);
            tokenService.refreshToken(loginUser);
        }
        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        return ajax;
    }

    /**
     * 获取路由信息
     *
     * @return 路由信息
     */
    @GetMapping("getRouters")
    public AjaxResult getRouters()
    {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }
}
