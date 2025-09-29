package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizBuildProblemFeedbackAudit;

import java.util.List;

/**
 * 平台项目关联_问题反馈审核Mapper接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface BizBuildProblemFeedbackAuditMapper 
{
    /**
     * 查询平台项目关联_问题反馈审核
     * 
     * @param id 平台项目关联_问题反馈审核主键
     * @return 平台项目关联_问题反馈审核
     */
    public BizBuildProblemFeedbackAudit selectBizBuildProblemFeedbackAuditById(Long id);

    /**
     * 查询平台项目关联_问题反馈审核列表
     * 
     * @param bizBuildProblemFeedbackAudit 平台项目关联_问题反馈审核
     * @return 平台项目关联_问题反馈审核集合
     */
    public List<BizBuildProblemFeedbackAudit> selectBizBuildProblemFeedbackAuditList(BizBuildProblemFeedbackAudit bizBuildProblemFeedbackAudit);

    /**
     * 新增平台项目关联_问题反馈审核
     * 
     * @param bizBuildProblemFeedbackAudit 平台项目关联_问题反馈审核
     * @return 结果
     */
    public int insertBizBuildProblemFeedbackAudit(BizBuildProblemFeedbackAudit bizBuildProblemFeedbackAudit);

    /**
     * 修改平台项目关联_问题反馈审核
     * 
     * @param bizBuildProblemFeedbackAudit 平台项目关联_问题反馈审核
     * @return 结果
     */
    public int updateBizBuildProblemFeedbackAudit(BizBuildProblemFeedbackAudit bizBuildProblemFeedbackAudit);

    /**
     * 删除平台项目关联_问题反馈审核
     * 
     * @param id 平台项目关联_问题反馈审核主键
     * @return 结果
     */
    public int deleteBizBuildProblemFeedbackAuditById(Long id);

    /**
     * 批量删除平台项目关联_问题反馈审核
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBuildProblemFeedbackAuditByIds(Long[] ids);
}
