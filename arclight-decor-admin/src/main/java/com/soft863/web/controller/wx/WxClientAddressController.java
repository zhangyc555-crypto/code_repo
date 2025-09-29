package com.soft863.web.controller.wx;

import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.enums.BusinessType;
import com.soft863.biz.domain.WxClientAddress;
import com.soft863.biz.service.IWxClientAddressService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 客户地址Controller
 *
 * @author tianyakun
 * @date 2025-04-07
 */
@RestController
@RequestMapping("/wx/clientAddress")
@Api(tags = "wx_地址管理")
public class WxClientAddressController extends BaseController {
    @Autowired
    private IWxClientAddressService wxClientAddressService;

    /**
     * 查询客户地址列表
     */
    //@PreAuthorize("@ss.hasPermi('biz:address:list')")
    @GetMapping("/list")
    @ApiOperation(value = "地址列表")
    public TableDataInfo list(WxClientAddress wxClientAddress) {
        startPage();
        List<WxClientAddress> list = wxClientAddressService.selectWxClientAddressList(wxClientAddress);
        return getDataTable(list);
    }


    /**
     * 获取客户地址详细信息
     */
    //@PreAuthorize("@ss.hasPermi('biz:address:query')")
    @GetMapping(value = "/{id}")
    @ApiOperation(value = "地址详细信息")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(wxClientAddressService.selectWxClientAddressById(id));
    }

    /**
     * 新增客户地址
     */
    //@PreAuthorize("@ss.hasPermi('biz:address:add')")
    @Log(title = "客户地址", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增地址")
    public AjaxResult add(@RequestBody WxClientAddress wxClientAddress) {
        return toAjax(wxClientAddressService.insertWxClientAddress(wxClientAddress));
    }

    /**
     * 修改客户地址
     */
    //@PreAuthorize("@ss.hasPermi('biz:address:edit')")
    @Log(title = "客户地址", businessType = BusinessType.UPDATE)
    @PutMapping
    @ApiOperation(value = "修改地址")
    public AjaxResult edit(@RequestBody WxClientAddress wxClientAddress) {
        return toAjax(wxClientAddressService.updateWxClientAddress(wxClientAddress));
    }

    /**
     * 删除客户地址
     */
    //@PreAuthorize("@ss.hasPermi('biz:address:remove')")
    @Log(title = "客户地址", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    @ApiOperation(value = "删除地址")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(wxClientAddressService.deleteWxClientAddressByIds(ids));
    }

    @GetMapping("/getRegionList")
    @ApiOperation(value = "获取地区")
    public AjaxResult getRegionList(String regionCode) {
        return success(wxClientAddressService.getRegionList(regionCode));
    }

    @GetMapping("/getAllRegion")
    @ApiOperation(value = "获取全部地区")
    public AjaxResult getAllRegion() {
        return success(wxClientAddressService.getAllRegion());
    }

    @GetMapping(value = "/getMyAddress")
    @ApiOperation(value = "客户获取地址")
    public AjaxResult getMyAddress() {
        return success(wxClientAddressService.getMyAddress());
    }
}
