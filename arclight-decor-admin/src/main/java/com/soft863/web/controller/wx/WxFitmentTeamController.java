package com.soft863.web.controller.wx;

import com.soft863.biz.domain.BizFitmentTeam;
import com.soft863.biz.service.IBizFitmentTeamService;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 装修团队Controller
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@RestController
@RequestMapping("/wx/team")
@Api(tags = "wx_装修团队")
public class WxFitmentTeamController extends BaseController {
    @Autowired
    private IBizFitmentTeamService bizFitmentTeamService;

    @GetMapping(value = "/leaderGetDetail")
    @ApiOperation(value = "团队负责人获取装修团队详细信息")
    public AjaxResult leaderGetDetail() {
        BizFitmentTeam bizFitmentTeam= new BizFitmentTeam();
        bizFitmentTeam.setLeaderId(getUserId());
        return success(bizFitmentTeamService.selectBizFitmentTeamVO(bizFitmentTeam));
    }

    @GetMapping(value = "/workerGetDetail")
    @ApiOperation(value = "工人获取装修团队详细信息")
    public AjaxResult workerGetDetail() {
        BizFitmentTeam bizFitmentTeam= new BizFitmentTeam();
        bizFitmentTeam.setWorkerId(getUserId());
        return success(bizFitmentTeamService.selectBizFitmentTeamVO(bizFitmentTeam));
    }
}
