package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizProjectOfferDetail;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.vo.BizBuildScheduleListVO;
import com.soft863.biz.domain.vo.BizBuildScheduleVO;

import java.text.ParseException;
import java.util.List;

/**
 * 项目管理_施工排期Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizProjectScheduleService 
{
    /**
     * 查询项目管理_施工排期
     * 
     * @param id 项目管理_施工排期主键
     * @return 项目管理_施工排期
     */
    public BizProjectSchedule selectBizProjectScheduleById(Long id);

    /**
     * 查询项目管理_施工排期列表
     * 
     * @param bizProjectSchedule 项目管理_施工排期
     * @return 项目管理_施工排期集合
     */
    public List<BizProjectSchedule> selectBizProjectScheduleList(BizProjectSchedule bizProjectSchedule);

    /**
     * 新增项目管理_施工排期
     * 
     * @param bizProjectSchedule 项目管理_施工排期
     * @return 结果
     */
    public int insertBizProjectSchedule(BizProjectSchedule bizProjectSchedule);

    /**
     * 修改项目管理_施工排期
     * 
     * @param bizProjectSchedule 项目管理_施工排期
     * @return 结果
     */
    public int updateBizProjectSchedule(BizProjectSchedule bizProjectSchedule);

    /**
     * 批量删除项目管理_施工排期
     * 
     * @param ids 需要删除的项目管理_施工排期主键集合
     * @return 结果
     */
    public int deleteBizProjectScheduleByIds(Long[] ids);

    /**
     * 删除项目管理_施工排期信息
     * 
     * @param id 项目管理_施工排期主键
     * @return 结果
     */
    public int deleteBizProjectScheduleById(Long id);

    public String importDataByImport(List<BizProjectSchedule> scheduleList,String projectCode) throws Exception;

    public List<String> getBuildItem(String projectCode);

    /**微信端（客户）查看的施工周期**/
    public BizBuildScheduleVO getBuildDateByItem(String item,String projectCode);
    /**微信端（客户）查看的施工计划**/
    public List<BizProjectSchedule> getBuildPlan(String item,String projectCode,String dateStr) throws ParseException;

    /**获取当前阶段任务**/
    public BizProjectSchedule getScheduleList(String projectCode,String dateStr);

    public BizBuildScheduleListVO getScheduleVOList(String projectCode, String item);

    /**获取项目的总阶段数**/
    public List<BizProjectSchedule> getScheduleNum(String projectCode);

    /**根据时间查询排期计划**/
    public List<BizProjectSchedule> getScheduleListByDate(String dateStr);

    public List<BizProjectSchedule> getBizProjectScheduleList(BizProjectSchedule bizProjectSchedule);

    public List<BizProjectSchedule> getBizProjectScheduleListByWork(String projectCode,Long userId,String item);

    /**获取当天的施工内容（延期申请使用）**/
    public List<BizProjectSchedule> getScheduleContentList(Long projectId);

}
