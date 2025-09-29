package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizBuildProblemFeedback;

import java.util.List;

/**
 * 平台项目关联_问题反馈Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizBuildProblemFeedbackService 
{
    /**
     * 查询平台项目关联_问题反馈
     * 
     * @param id 平台项目关联_问题反馈主键
     * @return 平台项目关联_问题反馈
     */
    public BizBuildProblemFeedback selectBizBuildProblemFeedbackById(Long id);

    /**
     * 查询平台项目关联_问题反馈列表
     * 
     * @param bizBuildProblemFeedback 平台项目关联_问题反馈
     * @return 平台项目关联_问题反馈集合
     */
    public List<BizBuildProblemFeedback> selectBizBuildProblemFeedbackList(BizBuildProblemFeedback bizBuildProblemFeedback);

    /**
     * 新增平台项目关联_问题反馈
     * 
     * @param bizBuildProblemFeedback 平台项目关联_问题反馈
     * @return 结果
     */
    public int insertBizBuildProblemFeedback(BizBuildProblemFeedback bizBuildProblemFeedback);

    /**
     * 修改平台项目关联_问题反馈
     * 
     * @param bizBuildProblemFeedback 平台项目关联_问题反馈
     * @return 结果
     */
    public int updateBizBuildProblemFeedback(BizBuildProblemFeedback bizBuildProblemFeedback);

    /**
     * 批量删除平台项目关联_问题反馈
     * 
     * @param ids 需要删除的平台项目关联_问题反馈主键集合
     * @return 结果
     */
    public int deleteBizBuildProblemFeedbackByIds(Long[] ids);

    /**
     * 删除平台项目关联_问题反馈信息
     * 
     * @param id 平台项目关联_问题反馈主键
     * @return 结果
     */
    public int deleteBizBuildProblemFeedbackById(Long id);
}
