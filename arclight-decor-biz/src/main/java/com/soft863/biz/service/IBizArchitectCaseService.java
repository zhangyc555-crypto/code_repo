package com.soft863.biz.service;

import com.soft863.biz.domain.BizArchitectCase;
import com.soft863.biz.domain.request.BizArchitectCaseListQueryVO;
import com.soft863.biz.domain.response.MyArchitectCaseStatistics;

import java.util.List;

/**
 * 设计师案例Service接口
 *
 * @author tianyakun
 * @date 2025-03-27
 */
public interface IBizArchitectCaseService {
    /**
     * 查询设计师案例
     *
     * @param id 设计师案例主键
     * @return 设计师案例
     */
    public BizArchitectCase selectBizArchitectCaseById(Long id);

    /**
     * 查询设计师案例列表
     *
     * @param bizArchitectCase 设计师案例
     * @return 设计师案例集合
     */
    public List<BizArchitectCase> selectBizArchitectCaseList(BizArchitectCase bizArchitectCase);

    /**
     * 案例库设计师案例列表
     * @param bizArchitectCase
     * @return
     */
    public List<BizArchitectCase> getBizArchitectCaseList(BizArchitectCase bizArchitectCase);

    /**
     * 新增设计师案例
     *
     * @param bizArchitectCase 设计师案例
     * @return 结果
     */
    public int insertBizArchitectCase(BizArchitectCase bizArchitectCase);

    /**
     * 修改设计师案例
     *
     * @param bizArchitectCase 设计师案例
     * @return 结果
     */
    public int updateBizArchitectCase(BizArchitectCase bizArchitectCase);

    /**
     * 审核
     * @param bizArchitectCase
     * @return
     */
    public int audit(BizArchitectCase bizArchitectCase);

    /**
     * 批量删除设计师案例
     *
     * @param ids 需要删除的设计师案例主键集合
     * @return 结果
     */
    public int deleteBizArchitectCaseByIds(Long[] ids);

    /**
     * 删除设计师案例信息
     *
     * @param id 设计师案例主键
     * @return 结果
     */
    public int deleteBizArchitectCaseById(Long id);

    /**
     * 修改平台展示状态
     * @param bizArchitectCase
     * @return
     */
    int updatePlatformCaseFlag(BizArchitectCase bizArchitectCase);

    /**
     * 修改展示状态
     * @param bizArchitectCase
     * @return
     */
    int updateShowFlag(BizArchitectCase bizArchitectCase);

    /**
     * 设计师获取我的案例列表
     * @return
     */
    List<BizArchitectCase> myCaseList(String showFlag);

    /**
     * 设计师获取案例统计
     * @return
     */
    MyArchitectCaseStatistics myCaseStatistics();

    /**
     * 设计师获取案例详细信息
     * @param id
     * @return
     */
    BizArchitectCase myCaseDetail(Long id);

    /**
     * 用户获取设计师案例列表
     * @return
     */
    List<BizArchitectCase> caseList(Long architectUserId);

    /**
     * 用户获取设计师案例详细信息
     * @param id
     * @return
     */
    BizArchitectCase caseDetail(Long id);

    /**
     * 装修案例列表
     * @param queryVO
     * @return
     */
    List<BizArchitectCase> fitmentCaseList(BizArchitectCaseListQueryVO queryVO);
}
