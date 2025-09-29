package com.soft863.web.controller.biz;

import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.soft863.biz.domain.project.BizProjectOfferDetail;
import com.soft863.biz.service.IBizProjectOfferDetailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.soft863.common.annotation.Log;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.enums.BusinessType;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 项目管理_详细报价Controller
 *
 * @author soft863
 * @date 2025-03-31
 */
@RestController
@Api(tags = "PC端_项目管理_详细报价")
@RequestMapping("/biz/detailOffer")
public class BizProjectOfferDetailController extends BaseController
{
    @Autowired
    private IBizProjectOfferDetailService bizProjectOfferDetailService;

    /**
     * 查询项目管理_详细报价列表
     */
    //@PreAuthorize("@ss.hasPermi('system:detail:list')")
    @ApiOperation(value = "详细报价列表")
    @GetMapping("/list")
    public TableDataInfo list(BizProjectOfferDetail bizProjectOfferDetail)
    {
        startPage();
        List<BizProjectOfferDetail> list = bizProjectOfferDetailService.selectBizProjectOfferDetailList(bizProjectOfferDetail);
        return getDataTable(list);
    }

    /**
     * 获取项目管理_详细报价详细信息
     */
    //@PreAuthorize("@ss.hasPermi('system:detail:query')")
    @ApiOperation(value = "详细报价详情")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bizProjectOfferDetailService.selectBizProjectOfferDetailById(id));
    }

    /**
     * 导入详细报价
     * @return
     */
    @ApiOperation(value = "导入_详细报价")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, @RequestParam("projectCode") String projectCode) throws IOException {
        bizProjectOfferDetailService.deleteOfferDetailByProjectCode(projectCode);
        ExcelUtil<BizProjectOfferDetail> offerDetailExcelUtil = new ExcelUtil<BizProjectOfferDetail>(BizProjectOfferDetail.class);
        List<BizProjectOfferDetail> offerDetailList = offerDetailExcelUtil.importExcel(file.getInputStream(),1);
        return AjaxResult.success(bizProjectOfferDetailService.importDataByImport(offerDetailList,projectCode));
    }


    /**
     * 查询项目管理_详细报价列表
     */
    //@PreAuthorize("@ss.hasPermi('system:detail:list')")
    @ApiOperation(value = "项目管理_根据项目编号详细报价")
    @GetMapping("/getList/{projectCode}")
    public AjaxResult getList(@PathVariable("projectCode") String projectCode)
    {
        BizProjectOfferDetail bizProjectOfferDetail = new BizProjectOfferDetail();
        bizProjectOfferDetail.setProjectCode(projectCode);
        List<BizProjectOfferDetail> list = bizProjectOfferDetailService.selectBizProjectOfferDetailList(bizProjectOfferDetail);
        return AjaxResult.success(list);
    }
}
