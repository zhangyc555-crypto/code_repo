package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizMeasureHouseOfferDetail;
import com.soft863.biz.domain.response.BizMeasureHouseOfferDetailVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 量房预约_详细报价Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-02
 */
public interface BizMeasureHouseOfferDetailMapper
{
    /**
     * 查询量房预约_详细报价
     *
     * @param id 量房预约_详细报价主键
     * @return 量房预约_详细报价
     */
    public BizMeasureHouseOfferDetail selectBizMeasureHouseOfferDetailById(Long id);

    /**
     * 查询量房预约_详细报价列表
     *
     * @param bizMeasureHouseOfferDetail 量房预约_详细报价
     * @return 量房预约_详细报价集合
     */
    public List<BizMeasureHouseOfferDetail> selectBizMeasureHouseOfferDetailList(BizMeasureHouseOfferDetail bizMeasureHouseOfferDetail);

    public List<BizMeasureHouseOfferDetail> selectListByAppointId(@Param("appointId") Long appointId);

    /**
     * 新增量房预约_详细报价
     *
     * @param bizMeasureHouseOfferDetail 量房预约_详细报价
     * @return 结果
     */
    public int insertBizMeasureHouseOfferDetail(BizMeasureHouseOfferDetail bizMeasureHouseOfferDetail);

    /**
     * 修改量房预约_详细报价
     *
     * @param bizMeasureHouseOfferDetail 量房预约_详细报价
     * @return 结果
     */
    public int updateBizMeasureHouseOfferDetail(BizMeasureHouseOfferDetail bizMeasureHouseOfferDetail);

    /**
     * 删除量房预约_详细报价
     *
     * @param id 量房预约_详细报价主键
     * @return 结果
     */
    public int deleteBizMeasureHouseOfferDetailById(Long id);

    public int deleteOfferDetailByAppointId(Long appointId);

    /**
     * 批量删除量房预约_详细报价
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizMeasureHouseOfferDetailByIds(Long[] ids);

    /**
     * 详细报价
     * @param appointId
     * @return
     */
    List<BizMeasureHouseOfferDetailVO> selectByAppointId(@Param("appointId") Long appointId);
}
