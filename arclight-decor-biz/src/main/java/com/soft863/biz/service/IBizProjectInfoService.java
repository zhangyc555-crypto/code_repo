package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.project.BizProjectOfferDetail;
import com.soft863.biz.domain.vo.BizProjectInfoVO;
import com.soft863.biz.domain.vo.BizProjectOfferVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 项目管理Service接口
 *
 * @author soft863
 * @date 2025-03-28
 */
public interface IBizProjectInfoService
{
    /**
     * 查询项目管理
     *
     * @param id 项目管理主键
     * @return 项目管理
     */
    public BizProjectInfo selectBizProjectInfoById(Long id);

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
    public String insertBizProjectInfo(BizProjectInfo bizProjectInfo) throws Exception;

    /**
     * 修改项目管理
     *
     * @param bizProjectInfo 项目管理
     * @return 结果
     */
    public int updateBizProjectInfo(BizProjectInfo bizProjectInfo);

    /**
     * 批量删除项目管理
     *
     * @param ids 需要删除的项目管理主键集合
     * @return 结果
     */
    public int deleteBizProjectInfoByIds(Long[] ids);

    /**
     * 删除项目管理信息
     *
     * @param id 项目管理主键
     * @return 结果
     */
    public int deleteBizProjectInfoById(Long id);

    /**提交项目**/
    public int submitProject(Long id);

    /**
     * 根据材料信息和项目信息创建订单
     * @param projectInfo
     * @param offerDetails
     */
    void createOrder(BizProjectInfo projectInfo, List<BizProjectOfferDetail> offerDetails);

    /**
     * 仅修改项目主数据
     * @param bizProjectInfo
     * @return
     */
    public int setMyProject(BizProjectInfo bizProjectInfo);

    public MultipartFile convertUrlToMultipartFile(String fileUrl) throws Exception;

    /**
     * 获取所有项目状态为“未开始”，且开工日期大于等于当前日期的项目
     * @param
     * @return
     */
    public List<BizProjectInfo> getProjectListByStatus(String status,String date);

    public BizProjectInfo getProjectInfoById(Long id);

    /**客户项目列表**/
    public BizProjectInfoVO getProjectInfoList(BizProjectInfo bizProjectInfo);

    /**管家项目列表**/
    public BizProjectInfoVO getMajordomoProjectInfoList(BizProjectInfo bizProjectInfo);

    /**装修团队项目列表**/
    public BizProjectInfoVO getFitmentProjectInfoList(BizProjectInfo bizProjectInfo);

    public int updateProjectByCode(BizProjectInfo bizProjectInfo);

    /**不能删除进行中和已完成的项目**/
    public List<BizProjectInfo> getProjectByDelete(String ids);

    /**管家项目管理（材料价格、设计师案例数、被收藏数）**/
    public BizProjectOfferVO getProjectByButler(Long projectId);
}
