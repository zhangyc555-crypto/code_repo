package com.soft863.biz.service;

import com.soft863.biz.domain.BizDaysInfo;

import java.util.List;

/**
 * 天Service接口
 * 
 * @author soft863
 * @date 2025-04-27
 */
public interface IBizDaysInfoService 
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
     * 批量删除天
     * 
     * @param ids 需要删除的天主键集合
     * @return 结果
     */
    public int deleteBizDaysInfoByIds(Long[] ids);

    /**
     * 删除天信息
     * 
     * @param id 天主键
     * @return 结果
     */
    public int deleteBizDaysInfoById(Long id);

    public BizDaysInfo getDaysInfo(String date);
}
