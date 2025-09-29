package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizOrderProduct;
import com.soft863.biz.domain.vo.BizOfferActiveVO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 订单商品信息Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-10
 */
public interface BizOrderProductMapper {
    /**
     * 查询订单商品信息
     *
     * @param id 订单商品信息主键
     * @return 订单商品信息
     */
    public BizOrderProduct selectBizOrderProductById(Long id);

    /**
     * 查询订单商品信息列表
     *
     * @param bizOrderProduct 订单商品信息
     * @return 订单商品信息集合
     */
    public List<BizOrderProduct> selectBizOrderProductList(BizOrderProduct bizOrderProduct);

    public List<BizOrderProduct> selectListByOrderNoList(@Param("orderNoList") List<String> orderNoList);

    /**
     * 新增订单商品信息
     *
     * @param bizOrderProduct 订单商品信息
     * @return 结果
     */
    public int insertBizOrderProduct(BizOrderProduct bizOrderProduct);

    /**
     * 修改订单商品信息
     *
     * @param bizOrderProduct 订单商品信息
     * @return 结果
     */
    public int updateBizOrderProduct(BizOrderProduct bizOrderProduct);

    /**
     * 删除订单商品信息
     *
     * @param id 订单商品信息主键
     * @return 结果
     */
    public int deleteBizOrderProductById(Long id);

    /**
     * 批量删除订单商品信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizOrderProductByIds(Long[] ids);

    int batchInsert(@Param("list") List<BizOrderProduct> bizOrderProductList);

    /**统计下单数量**/
    public List<BizOfferActiveVO> getOderNum(@Param("startDate") Date startDate,@Param("endDate") Date endDate,
                                             @Param("dateStr") String dateStr,@Param("supplierId") Long supplierId);

    public List<BizOfferActiveVO> getOderAmount(@Param("startDate") Date startDate,@Param("endDate") Date endDate,
                                                @Param("dateStr") String dateStr,@Param("supplierId") Long supplierId);
}
