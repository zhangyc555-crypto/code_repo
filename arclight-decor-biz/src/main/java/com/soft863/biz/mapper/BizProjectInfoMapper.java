package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.vo.BizProjectInfoVO;
import com.soft863.biz.domain.vo.BizProjectOfferVO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 项目管理Mapper接口
 *
 * @author soft863
 * @date 2025-03-28
 */
public interface BizProjectInfoMapper
{
    /**
     * 查询项目管理
     *
     * @param id 项目管理主键
     * @return 项目管理
     */
    public BizProjectInfo selectBizProjectInfoById(Long id);

    public BizProjectInfo selectBizProjectById(Long id);
    public BizProjectInfo selectBizProjectByCode(@Param("projectCode") String projectCode);

    /**
     * 查询项目管理列表
     *
     * @param bizProjectInfo 项目管理
     * @return 项目管理集合
     */
    public List<BizProjectInfo> selectBizProjectInfoList(BizProjectInfo bizProjectInfo);

    /**
     * 新增项目管理
     *
     * @param bizProjectInfo 项目管理
     * @return 结果
     */
    public int insertBizProjectInfo(BizProjectInfo bizProjectInfo);

    /**
     * 修改项目管理
     *
     * @param bizProjectInfo 项目管理
     * @return 结果
     */
    public int updateBizProjectInfo(BizProjectInfo bizProjectInfo);

    public int updateProjectByCode(BizProjectInfo bizProjectInfo);

    public int updateProjectEndDate(@Param("projectId") Long projectId,
                                    @Param("endDate") Date endDate);

    /**
     * 删除项目管理
     *
     * @param id 项目管理主键
     * @return 结果
     */
    public int deleteBizProjectInfoById(Long id);

    /**
     * 批量删除项目管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizProjectInfoByIds(Long[] ids);

    /**或者最新的项目编号**/
    public BizProjectInfo findOneProjectInfo(String dateStr);


    public List<BizProjectInfo> getProjectListByStatus(@Param("status") String status, @Param("date") String date);

    public BizProjectInfoVO getProjectInfoList(@Param("clientId") Long clientId);

    public BizProjectInfoVO getMajordomoProjectInfoList(@Param("userId") Long userId);

    public BizProjectInfoVO getFitmentProjectInfoList(@Param("teamId") Long teamId);

    /**不能删除进行中和已完成的项目**/
    public List<BizProjectInfo> getProjectByDelete(@Param("ids") String ids);

    /**管家项目管理（材料价格、设计师案例数、被收藏数）**/
    public BizProjectOfferVO getProjectByButler(@Param("projectId") Long projectId);

    /**团队服务项目数量**/
    public Integer getTeamServiceNum(@Param("userId") Long userId);
}
