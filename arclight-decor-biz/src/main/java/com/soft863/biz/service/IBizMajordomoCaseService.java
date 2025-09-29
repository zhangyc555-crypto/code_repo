package com.soft863.biz.service;

import com.soft863.biz.domain.BizMajordomoCase;
import com.soft863.biz.domain.project.BizProjectInfo;

import java.util.List;

/**
 * 管家案例Service接口
 *
 * @author tianyakun
 * @date 2025-04-17
 */
public interface IBizMajordomoCaseService {
    /**
     * 查询管家案例
     *
     * @param id 管家案例主键
     * @return 管家案例
     */
    public BizMajordomoCase selectBizMajordomoCaseById(Long id);

    /**
     * 查询管家案例列表
     *
     * @param bizMajordomoCase 管家案例
     * @return 管家案例集合
     */
    public List<BizMajordomoCase> selectBizMajordomoCaseList(BizMajordomoCase bizMajordomoCase);

    /**
     * 新增管家案例
     *
     * @param bizMajordomoCase 管家案例
     * @return 结果
     */
    public int insertBizMajordomoCase(BizMajordomoCase bizMajordomoCase);

    /**
     * 创建管家案例
     * @param bizProjectInfo
     */
    void createMajordomoCase(BizProjectInfo bizProjectInfo);

    /**
     * 修改管家案例
     *
     * @param bizMajordomoCase 管家案例
     * @return 结果
     */
    public int updateBizMajordomoCase(BizMajordomoCase bizMajordomoCase);

    /**
     * 批量删除管家案例
     *
     * @param ids 需要删除的管家案例主键集合
     * @return 结果
     */
    public int deleteBizMajordomoCaseByIds(Long[] ids);

    /**
     * 删除管家案例信息
     *
     * @param id 管家案例主键
     * @return 结果
     */
    public int deleteBizMajordomoCaseById(Long id);
}
