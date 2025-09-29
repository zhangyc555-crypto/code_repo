package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizProjectOfferDetail;
import com.soft863.biz.domain.response.BizProjectOfferTotalVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_详细报价Mapper接口
 *
 * @author soft863
 * @date 2025-03-31
 */
public interface BizProjectOfferDetailMapper
{
    /**
     * 查询项目管理_详细报价
     *
     * @param id 项目管理_详细报价主键
     * @return 项目管理_详细报价
     */
    public BizProjectOfferDetail selectBizProjectOfferDetailById(Long id);

    /**
     * 查询项目管理_详细报价列表
     *
     * @param bizProjectOfferDetail 项目管理_详细报价
     * @return 项目管理_详细报价集合
     */
    public List<BizProjectOfferDetail> selectBizProjectOfferDetailList(BizProjectOfferDetail bizProjectOfferDetail);

    /**
     * 新增项目管理_详细报价
     *
     * @param bizProjectOfferDetail 项目管理_详细报价
     * @return 结果
     */
    public int insertBizProjectOfferDetail(BizProjectOfferDetail bizProjectOfferDetail);

    /**
     * 修改项目管理_详细报价
     *
     * @param bizProjectOfferDetail 项目管理_详细报价
     * @return 结果
     */
    public int updateBizProjectOfferDetail(BizProjectOfferDetail bizProjectOfferDetail);

    /**
     * 删除项目管理_详细报价
     *
     * @param id 项目管理_详细报价主键
     * @return 结果
     */
    public int deleteBizProjectOfferDetailById(Long id);

    public int deleteOfferDetailByProjectCode(String projectCode);

    /**
     * 批量删除项目管理_详细报价
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizProjectOfferDetailByIds(Long[] ids);

    public List<BizProjectOfferDetail> getOfferListByCode(@Param("projectCode") String projectCode);

    /**项目报价总计**/
    public Double getTotalNum(@Param("projectCode") String projectCode);


    public BizProjectOfferTotalVO selectTotalByProjectCode(@Param("projectCode") String projectCode);

    public List<BizProjectOfferDetail> getOfferDetailList(@Param("projectCode") String projectCode);
}
