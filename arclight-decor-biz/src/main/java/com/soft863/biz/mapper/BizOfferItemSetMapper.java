package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizOfferItemSet;
import com.soft863.biz.domain.vo.BizOfferItemSetVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 平台_智能报价-类目信息Mapper接口
 * 
 * @author soft863
 * @date 2025-03-22
 */
public interface BizOfferItemSetMapper 
{
    /**
     * 查询平台_智能报价-类目信息
     * 
     * @param id 平台_智能报价-类目信息主键
     * @return 平台_智能报价-类目信息
     */
    public BizOfferItemSet selectBizOfferItemSetById(Long id);

    /**
     * 查询平台_智能报价-类目信息列表
     * 
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 平台_智能报价-类目信息集合
     */
    public List<BizOfferItemSet> selectBizOfferItemSetList(BizOfferItemSet bizOfferItemSet);

    /**
     * 新增平台_智能报价-类目信息
     * 
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 结果
     */
    public int insertBizOfferItemSet(BizOfferItemSet bizOfferItemSet);

    /**
     * 修改平台_智能报价-类目信息
     * 
     * @param bizOfferItemSet 平台_智能报价-类目信息
     * @return 结果
     */
    public int updateBizOfferItemSet(BizOfferItemSet bizOfferItemSet);

    /**
     * 删除平台_智能报价-类目信息
     * 
     * @param id 平台_智能报价-类目信息主键
     * @return 结果
     */
    public int deleteBizOfferItemSetById(Long id);

    /**
     * 批量删除平台_智能报价-类目信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizOfferItemSetByIds(Long[] ids);

    public List<BizOfferItemSet> getItemSetListByHouseId(@Param("houseId") Long houseId);

    public int batchAdd(List<BizOfferItemSet> list);

    /**查询各类目的人工、主材、辅材的统计**/
    public List<BizOfferItemSetVO> getItemSetDetailList(@Param("tate") Double rate,
                                                        @Param("fitmentType") String fitmentType,
                                                        @Param("bedroomNum") int bedroomNum,
                                                        @Param("restNum") int restNum,
                                                        @Param("balconyNum") int balconyNum,
                                                        @Param("houseIds") String houseIds);
}
