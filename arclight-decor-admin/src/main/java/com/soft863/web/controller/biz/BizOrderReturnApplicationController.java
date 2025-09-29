package com.soft863.web.controller.biz;

import com.soft863.biz.domain.BizOrderReturnApplication;
import com.soft863.biz.domain.request.BizOrderReturnApplicationDisposeVO;
import com.soft863.biz.domain.request.BizOrderReturnApplicationQueryVo;
import com.soft863.biz.service.IBizOrderReturnApplicationService;
import com.soft863.biz.service.IWxClientAddressService;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单退货申请Controller
 *
 * @author tianyakun
 * @date 2025-04-14
 */
@RestController
@RequestMapping("/biz/returnApplication")
@Api(tags = "PC端_退货申请")
public class BizOrderReturnApplicationController extends BaseController {
    @Autowired
    private IBizOrderReturnApplicationService bizOrderReturnApplicationService;

    @Autowired
    private IWxClientAddressService wxClientAddressService;

    @GetMapping("/list")
    @ApiOperation(value = "退货申请列表")
    public TableDataInfo list(BizOrderReturnApplicationQueryVo queryVo) {
        startPage();
        List<BizOrderReturnApplication> list = bizOrderReturnApplicationService.selectBizOrderReturnApplicationList(queryVo);
        return getDataTable(list);
    }

    @GetMapping("/statistics")
    @ApiOperation(value = "退货申请统计")
    public AjaxResult statistics(BizOrderReturnApplicationQueryVo queryVo) {
        return success(bizOrderReturnApplicationService.statistics(queryVo));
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

    @GetMapping("/{id}")
    @ApiOperation(value = "退货申请详细信息")
    public AjaxResult getInfo(@PathVariable Long id) {
        return success(bizOrderReturnApplicationService.returnApplicationDetail(id));
    }

    @PostMapping("/dispose")
    @ApiOperation(value = "处理")
    public AjaxResult dispose(@RequestBody BizOrderReturnApplicationDisposeVO disposeVO) {
        return toAjax(bizOrderReturnApplicationService.dispose(disposeVO));
    }

    @PostMapping("/confirmReceipt")
    @ApiOperation(value = "确认收货")
    public AjaxResult confirmReceipt(@RequestBody BizOrderReturnApplicationDisposeVO disposeVO) {
        return toAjax(bizOrderReturnApplicationService.confirmReceipt(disposeVO));
    }

}
