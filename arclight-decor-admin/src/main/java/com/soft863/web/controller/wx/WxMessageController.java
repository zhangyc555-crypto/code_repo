package com.soft863.web.controller.wx;

import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.service.ISysMessageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 消息Controller
 *
 * @author soft863
 * @date 2025-04-01
 */
@RestController
@Api(tags = "wx_消息通知")
@RequestMapping("/wx/message")
public class WxMessageController extends BaseController {
    @Autowired
    private ISysMessageService sysMessageService;

    @ApiOperation(value = "客户获取消息列表")
    @GetMapping("/clientGetList")
    public TableDataInfo clientGetList() {
        SysMessage sysMessage=new SysMessage();
        sysMessage.setReceiverId(SecurityUtils.getLoginUser().getClientId());
        startPage();
        List<SysMessage> list = sysMessageService.selectSysMessageList(sysMessage);
        if(list.size() > 0){
            /**更新消息已读**/
            list.stream().forEach(m ->{
                if(m.getStatus().equals("0")){
                    m.setStatus("1");
                    sysMessageService.updateSysMessage(m);
                }
            });
        }
        return getDataTable(list);
    }

    @ApiOperation(value = "服务人员获取消息列表")
    @GetMapping("/serviceStaffGetList")
    public TableDataInfo serviceStaffGetList() {
        SysMessage sysMessage=new SysMessage();
        sysMessage.setReceiverId(SecurityUtils.getUserId());
        startPage();
        List<SysMessage> list = sysMessageService.selectSysMessageList(sysMessage);
        if(list.size() > 0){
            /**更新消息已读**/
            list.stream().forEach(m ->{
                if(m.getStatus().equals("0")){
                    m.setStatus("1");
                    sysMessageService.updateSysMessage(m);
                }
            });
        }
        return getDataTable(list);
    }

    @ApiOperation(value = "获取消息详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(sysMessageService.selectSysMessageById(id));
    }
}
