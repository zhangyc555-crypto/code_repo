package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizMajordomoCase;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.vo.BizBuildScheduleVO;
import com.soft863.biz.mapper.BizMajordomoCaseMapper;
import com.soft863.biz.mapper.BizProjectEffectMapper;
import com.soft863.biz.mapper.BizProjectOfferDetailMapper;
import com.soft863.biz.mapper.BizProjectScheduleMapper;
import com.soft863.biz.service.IBizMajordomoCaseService;
import com.soft863.common.enums.CodeFormatEnum;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.response.MajordomoVO;
import com.soft863.system.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 管家案例Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-17
 */
@Service
public class BizMajordomoCaseServiceImpl implements IBizMajordomoCaseService {
    @Resource
    private BizMajordomoCaseMapper bizMajordomoCaseMapper;
    @Resource
    private BizProjectEffectMapper bizProjectEffectMapper;
    @Resource
    private BizProjectScheduleMapper bizProjectScheduleMapper;
    @Resource
    private BizProjectOfferDetailMapper bizProjectOfferDetailMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    /**
     * 查询管家案例
     *
     * @param id 管家案例主键
     * @return 管家案例
     */
    @Override
    public BizMajordomoCase selectBizMajordomoCaseById(Long id) {
        BizMajordomoCase bizMajordomoCase = bizMajordomoCaseMapper.selectDetail(id);
        //效果图
        bizMajordomoCase.setEffectList(bizProjectEffectMapper.getEffectListByCode(bizMajordomoCase.getProjectCode()));
        //施工排期
        bizMajordomoCase.setScheduleList(bizProjectScheduleMapper.getScheduleListByCode(bizMajordomoCase.getProjectCode()));
        //排期开始时间、排期结束时间
        BizBuildScheduleVO scheduleVO = bizProjectScheduleMapper.getBuildDateByItem(null, bizMajordomoCase.getProjectCode());
        if (scheduleVO != null) {
            bizMajordomoCase.setScheduleStartDate(scheduleVO.getStartDate());
            bizMajordomoCase.setScheduleEndDate(scheduleVO.getEndDate());
        }
        //管家信息
        MajordomoVO majordomoVO = sysUserMapper.majordomoInfo(bizMajordomoCase.getMajordomoUserId(),SecurityUtils.getLoginUser().getClientId());
        bizMajordomoCase.setMajorAvatar(majordomoVO.getAvatar());
        bizMajordomoCase.setNickName(majordomoVO.getNickName());
        bizMajordomoCase.setWorkingYear(majordomoVO.getWorkingYear());
        bizMajordomoCase.setProjectCount(majordomoVO.getProjectCount());
        bizMajordomoCase.setCollectFlag(majordomoVO.getCollectFlag());
        bizMajordomoCase.setCollectCount(majordomoVO.getCollectCount());
        //装修费用
        bizMajordomoCase.setOfferTotalVO(bizProjectOfferDetailMapper.selectTotalByProjectCode(bizMajordomoCase.getProjectCode()));
        return bizMajordomoCase;
    }

    /**
     * 查询管家案例列表
     *
     * @param bizMajordomoCase 管家案例
     * @return 管家案例
     */
    @Override
    public List<BizMajordomoCase> selectBizMajordomoCaseList(BizMajordomoCase bizMajordomoCase) {
        return bizMajordomoCaseMapper.selectList(bizMajordomoCase);
    }

    /**
     * 新增管家案例
     *
     * @param bizMajordomoCase 管家案例
     * @return 结果
     */
    @Override
    public int insertBizMajordomoCase(BizMajordomoCase bizMajordomoCase) {
        bizMajordomoCase.setCreateTime(DateUtils.getNowDate());
        return bizMajordomoCaseMapper.insertBizMajordomoCase(bizMajordomoCase);
    }

    /**
     * 创建管家案例
     * @param bizProjectInfo
     */
    @Override
    public void createMajordomoCase(BizProjectInfo bizProjectInfo) {
        BizMajordomoCase bizMajordomoCase=new BizMajordomoCase();
        bizMajordomoCase.setProjectCode(bizProjectInfo.getProjectCode());
        bizMajordomoCase.setCaseNo(getCode());
        bizMajordomoCase.setCaseName(bizProjectInfo.getProjectName());
        bizMajordomoCase.setMajordomoUserId(bizProjectInfo.getUserId());
        bizMajordomoCaseMapper.insertBizMajordomoCase(bizMajordomoCase);
    }

    /**
     * 生成案例号
     *
     * @return
     */
    private String getCode() {
        Long count=bizMajordomoCaseMapper.selectCountByData(LocalDate.now(),LocalDate.now().plusDays(1));
        return String.format(CodeFormatEnum.MAJORDOMO_CASE_NO.getCode(), LocalDate.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYYMMDD)), count+1);
    }

    /**
     * 修改管家案例
     *
     * @param bizMajordomoCase 管家案例
     * @return 结果
     */
    @Override
    public int updateBizMajordomoCase(BizMajordomoCase bizMajordomoCase) {
        BizMajordomoCase updateParam=new BizMajordomoCase();
        updateParam.setId(bizMajordomoCase.getId());
        updateParam.setCaseName(bizMajordomoCase.getCaseName());
        EntityUtils.setUpdate(bizMajordomoCase);
        return bizMajordomoCaseMapper.updateBizMajordomoCase(bizMajordomoCase);
    }

    /**
     * 批量删除管家案例
     *
     * @param ids 需要删除的管家案例主键
     * @return 结果
     */
    @Override
    public int deleteBizMajordomoCaseByIds(Long[] ids) {
        return bizMajordomoCaseMapper.deleteBizMajordomoCaseByIds(ids);
    }

    /**
     * 删除管家案例信息
     *
     * @param id 管家案例主键
     * @return 结果
     */
    @Override
    public int deleteBizMajordomoCaseById(Long id) {
        return bizMajordomoCaseMapper.deleteBizMajordomoCaseById(id);
    }
}
