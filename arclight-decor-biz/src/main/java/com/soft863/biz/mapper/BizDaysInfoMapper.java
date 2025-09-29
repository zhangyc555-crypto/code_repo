package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizDaysInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 天Mapper接口
 * 
 * @author soft863
 * @date 2025-04-27
 */
public interface BizDaysInfoMapper 
{
    /**
     * 查询天
     * 
     * @param id 天主键
     * @return 天
     */
    public BizDaysInfo selectBizDaysInfoById(Long id);

    /**
     * 查询天列表
     * 
     * @param bizDaysInfo 天
     * @return 天集合
     */
    public List<BizDaysInfo> selectBizDaysInfoList(BizDaysInfo bizDaysInfo);

    /**
     * 新增天
     * 
     * @param bizDaysInfo 天
     * @return 结果
     */
    public int insertBizDaysInfo(BizDaysInfo bizDaysInfo);

    /**
     * 修改天
     * 
     * @param bizDaysInfo 天
     * @return 结果
     */
    public int updateBizDaysInfo(BizDaysInfo bizDaysInfo);

    /**
     * 删除天
     * 
     * @param id 天主键
     * @return 结果
     */
    public int deleteBizDaysInfoById(Long id);

    /**
     * 批量删除天
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizDaysInfoByIds(Long[] ids);

    public BizDaysInfo getDaysInfo(@Param("date") String date);
}
