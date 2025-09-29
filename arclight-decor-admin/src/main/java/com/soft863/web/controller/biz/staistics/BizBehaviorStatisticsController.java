package com.soft863.web.controller.biz.staistics;

import com.soft863.biz.mapper.BizOrderProductMapper;
import com.soft863.biz.service.*;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.system.service.ISysUserService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;


/**
 *
 * @author soft863
 * @date 2025-03-25
 */
@RestController
@Api(tags = "PC_用户行为统计")
@RequestMapping("/biz/statistics")
public class BizBehaviorStatisticsController extends BaseController
{
    /**用户活跃量**/
    @Autowired
    private IBizBehaviorClientActiveStaisticsService bizBehaviorClientActiveStaisticsService;
    /**热门功能使用量**/
    @Autowired
    private IBizBehaviorHotStaisticsService bizBehaviorHotStaisticsService;
    /**装修报价下载量和分享量**/
    @Autowired
    private IBizBehaviorOfferDsStaisticsService bizBehaviorOfferDsStaisticsService;
    /**装修案例浏览量和分享量**/
    @Autowired
    private IBizBehaviorCaseVsStaisticsService bizBehaviorCaseVsStaisticsService;
    /**商品下单量**/
    @Autowired
    private BizOrderProductMapper orderProductMapper;
    @Autowired
    private ISysUserService userService;

    @GetMapping("/getStatistics")
    public AjaxResult getStatistics(@RequestParam(value = "startDate",required = false)Date startDate,
                                    @RequestParam(value = "endDate",required = false) Date endDate,
                                    @RequestParam(value = "type",required = false) String type,
                                    @RequestParam(value = "dateType",required = false) String dateType)
    {
        /**用户活跃量**/
        if(type.equals("0")){
            return AjaxResult.success(bizBehaviorClientActiveStaisticsService.getClientActiveStatistic());
        }
        /**热门功能使用量**/
        if(type.equals("1")){
            return AjaxResult.success(bizBehaviorHotStaisticsService.getHotStatistics(startDate, endDate));
        }
        /**装修报价使用量**/
        if(type.equals("2")){
            return AjaxResult.success(bizBehaviorHotStaisticsService.getOfferStatistics(startDate, endDate,dateType));
        }
        /**装修报价下载量和分享量**/
        if(type.equals("3")){
            return AjaxResult.success(bizBehaviorOfferDsStaisticsService.getDownAShare(startDate, endDate,dateType));
        }
        /**装修案例浏览量和分享量**/
        if(type.equals("4")){
            return AjaxResult.success(bizBehaviorCaseVsStaisticsService.getCaseStatistics(startDate, endDate));
        }
        /**商品下单量**/
        if(type.equals("5")){
            /**供应商登录时**/
            SysUser user = userService.selectUserById(SecurityUtils.getUserId());
            if(user.getRoleKey().equals("supplier")){
                return AjaxResult.success(orderProductMapper.getOderNum(startDate, endDate, dateType,user.getSupplierId()));
            }else {
                /**非供应商登录**/
                return AjaxResult.success(orderProductMapper.getOderNum(startDate, endDate, dateType,null));
            }
        }
        /**商品成交金额**/
        if(type.equals("6")){
            /**供应商登录时**/
            SysUser user = userService.selectUserById(SecurityUtils.getUserId());
            if(user.getRoleKey().equals("supplier")){
                return AjaxResult.success(orderProductMapper.getOderAmount(startDate, endDate, dateType,user.getSupplierId()));
            }else {
                /**非供应商登录**/
                return AjaxResult.success(orderProductMapper.getOderAmount(startDate, endDate, dateType,null));
            }
        }
        return AjaxResult.success();
    }
}
