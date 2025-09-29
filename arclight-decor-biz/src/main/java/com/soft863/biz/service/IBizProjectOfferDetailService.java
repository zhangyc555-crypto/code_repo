package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizProjectOfferDetail;

import java.util.List;

/**
 * 项目管理_详细报价Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizProjectOfferDetailService 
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
     * 批量删除项目管理_详细报价
     * 
     * @param ids 需要删除的项目管理_详细报价主键集合
     * @return 结果
     */
    public int deleteBizProjectOfferDetailByIds(Long[] ids);

    /**
     * 删除项目管理_详细报价信息
     * 
     * @param id 项目管理_详细报价主键
     * @return 结果
     */
    public int deleteBizProjectOfferDetailById(Long id);

    public int deleteOfferDetailByProjectCode(String projectCode);

    /**
     * 导入数据
     * @param offerDetailList
     * @return
     */
    public String importDataByImport(List<BizProjectOfferDetail> offerDetailList,String projectCode);

    /**项目报价总计**/
    public Double getTotalNum(String projectCode);

    /**
     * 获取需要生成订单的材料
     * @param projectCode
     * @return
     */
    public List<BizProjectOfferDetail> getOfferDetailList(String projectCode);

}
