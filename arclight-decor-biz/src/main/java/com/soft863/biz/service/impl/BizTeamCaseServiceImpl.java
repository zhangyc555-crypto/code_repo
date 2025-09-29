package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizTeamCase;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.response.BizFitmentTeamVO;
import com.soft863.biz.domain.vo.BizBuildScheduleVO;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.IBizTeamCaseService;
import com.soft863.common.enums.CodeFormatEnum;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 团队案例Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-17
 */
@Service
public class BizTeamCaseServiceImpl implements IBizTeamCaseService {
    @Resource
    private BizTeamCaseMapper bizTeamCaseMapper;

    @Resource
    private BizProjectEffectMapper bizProjectEffectMapper;
    @Resource
    private BizProjectScheduleMapper bizProjectScheduleMapper;

    @Resource
    private BizFitmentTeamMapper bizFitmentTeamMapper;
    @Resource
    private BizProjectOfferDetailMapper bizProjectOfferDetailMapper;

    /**
     * 查询团队案例
     *
     * @param id 团队案例主键
     * @return 团队案例
     */
    @Override
    public BizTeamCase selectBizTeamCaseById(Long id) {
        BizTeamCase bizTeamCase = bizTeamCaseMapper.selectDetail(id);
        //效果图
        bizTeamCase.setEffectList(bizProjectEffectMapper.getEffectListByCode(bizTeamCase.getProjectCode()));
        //施工排期
        bizTeamCase.setScheduleList(bizProjectScheduleMapper.getScheduleListByCode(bizTeamCase.getProjectCode()));
        //排期开始时间、排期结束时间
        BizBuildScheduleVO scheduleVO = bizProjectScheduleMapper.getBuildDateByItem(null, bizTeamCase.getProjectCode());
        if (scheduleVO != null) {
            bizTeamCase.setScheduleStartDate(scheduleVO.getStartDate());
            bizTeamCase.setScheduleEndDate(scheduleVO.getEndDate());
        }
        //装修团队信息
        BizFitmentTeamVO teamVO = bizFitmentTeamMapper.selectDetailById(bizTeamCase.getTeamId(), SecurityUtils.getLoginUser().getClientId());
        bizTeamCase.setTeamLogo(teamVO.getLogo());
        bizTeamCase.setTeamName(teamVO.getTeamName());
        bizTeamCase.setProjectCount(teamVO.getProjectCount());
        bizTeamCase.setCollectFlag(teamVO.getIsCollect());
        bizTeamCase.setCollectCount(teamVO.getCollectCount());
        //装修费用
        bizTeamCase.setOfferTotalVO(bizProjectOfferDetailMapper.selectTotalByProjectCode(bizTeamCase.getProjectCode()));
        return bizTeamCase;
    }

    /**
     * 查询团队案例列表
     *
     * @param bizTeamCase 团队案例
     * @return 团队案例
     */
    @Override
    public List<BizTeamCase> selectBizTeamCaseList(BizTeamCase bizTeamCase) {
        return bizTeamCaseMapper.selectList(bizTeamCase);
    }

    /**
     * 创建团队案例
     * @param bizProjectInfo
     */
    @Override
    public void createTeamCase(BizProjectInfo bizProjectInfo) {
        BizTeamCase teamCase = new BizTeamCase();
        teamCase.setProjectCode(bizProjectInfo.getProjectCode());
        teamCase.setCaseName(bizProjectInfo.getProjectName());
        teamCase.setCaseNo(getCode());
        teamCase.setTeamId(bizProjectInfo.getTeamId());
        EntityUtils.setCreate(teamCase);
        bizTeamCaseMapper.insertBizTeamCase(teamCase);
    }

    /**
     * 生成案例号
     *
     * @return
     */
    private String getCode() {
        Long count=bizTeamCaseMapper.selectCountByData(LocalDate.now(),LocalDate.now().plusDays(1));
        return String.format(CodeFormatEnum.TEAM_CASE_NO.getCode(), LocalDate.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYYMMDD)), count+1);
    }

    /**
     * 新增团队案例
     *
     * @param bizTeamCase 团队案例
     * @return 结果
     */
    @Override
    public int insertBizTeamCase(BizTeamCase bizTeamCase) {
        bizTeamCase.setCreateTime(DateUtils.getNowDate());
        return bizTeamCaseMapper.insertBizTeamCase(bizTeamCase);
    }

    /**
     * 修改团队案例
     *
     * @param bizTeamCase 团队案例
     * @return 结果
     */
    @Override
    public int updateBizTeamCase(BizTeamCase bizTeamCase) {
        BizTeamCase updateParam = new BizTeamCase();
        updateParam.setId(bizTeamCase.getId());
        updateParam.setCaseName(bizTeamCase.getCaseName());
        EntityUtils.setUpdate(bizTeamCase);
        return bizTeamCaseMapper.updateBizTeamCase(updateParam);
    }

    /**
     * 批量删除团队案例
     *
     * @param ids 需要删除的团队案例主键
     * @return 结果
     */
    @Override
    public int deleteBizTeamCaseByIds(Long[] ids) {
        return bizTeamCaseMapper.deleteBizTeamCaseByIds(ids);
    }

    /**
     * 删除团队案例信息
     *
     * @param id 团队案例主键
     * @return 结果
     */
    @Override
    public int deleteBizTeamCaseById(Long id) {
        return bizTeamCaseMapper.deleteBizTeamCaseById(id);
    }
}
