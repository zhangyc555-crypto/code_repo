package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.vo.BizBuildScheduleListVO;
import com.soft863.biz.domain.vo.BizBuildScheduleVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_施工排期Mapper接口
 *
 * @author soft863
 * @date 2025-03-31
 */
public interface BizProjectScheduleMapper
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
     * 删除项目管理_施工排期
     *
     * @param id 项目管理_施工排期主键
     * @return 结果
     */
    public int deleteBizProjectScheduleById(Long id);

    /**
     * 批量删除项目管理_施工排期
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizProjectScheduleByIds(Long[] ids);

    public int deleteScheduleByCode(@Param("projectCode") String projectCode);

    public List<BizProjectSchedule> getScheduleListByCode(@Param("projectCode") String projectCode);

    public List<String> getBuildItem(@Param("projectCode") String projectCode);

    /**微信端（客户）查看的施工周期**/
    public BizBuildScheduleVO getBuildDateByItem(@Param("item") String item,@Param("projectCode") String projectCode);

    /**微信端（客户）查看的施工计划**/
    public List<BizProjectSchedule> getBuildPlan(@Param("item") String item,@Param("projectCode") String projectCode,@Param("dateStr") String dateStr);

    /**获取当前阶段任务**/
    public BizProjectSchedule getScheduleList(@Param("projectCode") String projectCode,@Param("dateStr") String dateStr);

    public BizBuildScheduleListVO getDateVOByItem(@Param("projectCode") String projectCode,@Param("item") String item);

    public List<String> getWorker(@Param("projectCode") String projectCode,@Param("item") String item);

    public List<BizProjectSchedule> getScheduleNum(@Param("projectCode") String projectCode);

    /**获取最终的排期类目**/
    public BizProjectSchedule getFinallySchedule(@Param("projectId") Long projectId);

    public List<BizProjectSchedule> getScheduleListByDate(@Param("dateStr") String dateStr);

    public List<BizProjectSchedule> getBizProjectScheduleListByWork(@Param("projectCode") String projectCode,@Param("userId") Long userId,@Param("item") String item);

    /**根据延期记录获取施工排期**/
    public List<BizProjectSchedule> getScheduleListByPostId(@Param("projectId") Long projectId,
                                                            @Param("scheduleId") Long scheduleId,
                                                            @Param("dateStr") String dateStr);

    /**获取当天的施工内容（延期申请使用）**/
    public List<BizProjectSchedule> getScheduleContentList(@Param("projectId") Long projectId,@Param("today") String today);

    List<BizProjectSchedule> getMinStartDateByCode(@Param("projectCode") String projectCode);
}
