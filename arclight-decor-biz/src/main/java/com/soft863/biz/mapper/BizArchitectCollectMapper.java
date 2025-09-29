package com.soft863.biz.mapper;

import java.util.List;
import com.soft863.biz.domain.BizArchitectCollect;

/**
 * 设计师收藏Mapper接口
 * 
 * @author tianyakun
 * @date 2025-04-01
 */
public interface BizArchitectCollectMapper 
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
     * 删除设计师收藏
     * 
     * @param id 设计师收藏主键
     * @return 结果
     */
    public int deleteBizArchitectCollectById(Long id);

    /**
     * 批量删除设计师收藏
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizArchitectCollectByIds(Long[] ids);
}
