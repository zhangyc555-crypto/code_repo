package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizTeamCase;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * 团队案例Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-17
 */
public interface BizTeamCaseMapper {
    /**
     * 查询团队案例
     *
     * @param id 团队案例主键
     * @return 团队案例
     */
    public BizTeamCase selectBizTeamCaseById(Long id);
    public BizTeamCase selectDetail(Long id);

    /**
     * 查询团队案例列表
     *
     * @param bizTeamCase 团队案例
     * @return 团队案例集合
     */
    public List<BizTeamCase> selectBizTeamCaseList(BizTeamCase bizTeamCase);

    public List<BizTeamCase> selectList(BizTeamCase bizTeamCase);

    /**
     * 新增团队案例
     *
     * @param bizTeamCase 团队案例
     * @return 结果
     */
    public int insertBizTeamCase(BizTeamCase bizTeamCase);

    /**
     * 修改团队案例
     *
     * @param bizTeamCase 团队案例
     * @return 结果
     */
    public int updateBizTeamCase(BizTeamCase bizTeamCase);

    /**
     * 删除团队案例
     *
     * @param id 团队案例主键
     * @return 结果
     */
    public int deleteBizTeamCaseById(Long id);

    /**
     * 批量删除团队案例
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizTeamCaseByIds(Long[] ids);

    Long selectCountByData(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

}
