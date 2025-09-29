package com.soft863.biz.service;

import com.soft863.biz.domain.BizArchitectCollect;

import java.util.List;

/**
 * 设计师收藏Service接口
 *
 * @author tianyakun
 * @date 2025-04-01
 */
public interface IBizArchitectCollectService
{
    /**
     * 查询设计师收藏
     *
     * @param id 设计师收藏主键
     * @return 设计师收藏
     */
    public BizArchitectCollect selectBizArchitectCollectById(Long id);

    /**
     * 查询设计师收藏列表
     *
     * @param bizArchitectCollect 设计师收藏
     * @return 设计师收藏集合
     */
    public List<BizArchitectCollect> selectBizArchitectCollectList(BizArchitectCollect bizArchitectCollect);

    /**
     * 新增设计师收藏
     *
     * @param bizArchitectCollect 设计师收藏
     * @return 结果
     */
    public int insertBizArchitectCollect(BizArchitectCollect bizArchitectCollect);

    /**
     * 修改设计师收藏
     *
     * @param bizArchitectCollect 设计师收藏
     * @return 结果
     */
    public int updateBizArchitectCollect(BizArchitectCollect bizArchitectCollect);

    /**
     * 批量删除设计师收藏
     *
     * @param ids 需要删除的设计师收藏主键集合
     * @return 结果
     */
    public int deleteBizArchitectCollectByIds(Long[] ids);

    /**
     * 删除设计师收藏信息
     *
     * @param id 设计师收藏主键
     * @return 结果
     */
    public int deleteBizArchitectCollectById(Long id);

    /**
     * 收藏/取消收藏
     * @param bizArchitectCollect
     * @return
     */
    int addOrDelete(BizArchitectCollect bizArchitectCollect);
}
