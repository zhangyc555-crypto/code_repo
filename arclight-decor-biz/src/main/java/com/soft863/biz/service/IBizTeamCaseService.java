package com.soft863.biz.service;

import com.soft863.biz.domain.BizTeamCase;
import com.soft863.biz.domain.project.BizProjectInfo;

import java.util.List;

/**
 * 团队案例Service接口
 *
 * @author tianyakun
 * @date 2025-04-17
 */
public interface IBizTeamCaseService {
    /**
     * 查询团队案例
     *
     * @param id 团队案例主键
     * @return 团队案例
     */
    public BizTeamCase selectBizTeamCaseById(Long id);


    /**
     * 查询团队案例列表
     *
     * @param bizTeamCase 团队案例
     * @return 团队案例集合
     */
    public List<BizTeamCase> selectBizTeamCaseList(BizTeamCase bizTeamCase);

    /**
     * 创建团队案例
     * @param bizProjectInfo
     */
    void createTeamCase(BizProjectInfo bizProjectInfo);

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
     * 批量删除团队案例
     *
     * @param ids 需要删除的团队案例主键集合
     * @return 结果
     */
    public int deleteBizTeamCaseByIds(Long[] ids);

    /**
     * 删除团队案例信息
     *
     * @param id 团队案例主键
     * @return 结果
     */
    public int deleteBizTeamCaseById(Long id);
}
