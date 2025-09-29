package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizMajordomoCase;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * 管家案例Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-17
 */
public interface BizMajordomoCaseMapper {
    /**
     * 查询管家案例
     *
     * @param id 管家案例主键
     * @return 管家案例
     */
    public BizMajordomoCase selectBizMajordomoCaseById(Long id);

    public BizMajordomoCase selectDetail(Long id);

    /**
     * 查询管家案例列表
     *
     * @param bizMajordomoCase 管家案例
     * @return 管家案例集合
     */
    public List<BizMajordomoCase> selectBizMajordomoCaseList(BizMajordomoCase bizMajordomoCase);
    public List<BizMajordomoCase> selectList(BizMajordomoCase bizMajordomoCase);

    /**
     * 新增管家案例
     *
     * @param bizMajordomoCase 管家案例
     * @return 结果
     */
    public int insertBizMajordomoCase(BizMajordomoCase bizMajordomoCase);

    /**
     * 修改管家案例
     *
     * @param bizMajordomoCase 管家案例
     * @return 结果
     */
    public int updateBizMajordomoCase(BizMajordomoCase bizMajordomoCase);

    /**
     * 删除管家案例
     *
     * @param id 管家案例主键
     * @return 结果
     */
    public int deleteBizMajordomoCaseById(Long id);

    /**
     * 批量删除管家案例
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizMajordomoCaseByIds(Long[] ids);

    Long selectCountByData(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

}
