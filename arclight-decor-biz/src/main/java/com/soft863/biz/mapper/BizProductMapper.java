package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizOrderProduct;
import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.domain.project.BizProjectOfferDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-06
 */
public interface BizProductMapper {
    /**
     * 查询商品
     *
     * @param id 商品主键
     * @return 商品
     */
    public BizProduct selectBizProductById(Long id);

    public BizProduct selectBizProductDetail(Long id);

    public BizProduct selectProductInfo(@Param("id")Long id,@Param("clientId") Long clientId);

    /**
     * 查询商品列表
     *
     * @param bizProduct 商品
     * @return 商品集合
     */
    public List<BizProduct> selectBizProductList(BizProduct bizProduct);

    public List<BizProduct> selectByIdList(@Param("productIdList") List<Long> productIdList);

    public List<BizProduct> productList(BizProduct bizProduct);

    /**
     * 新增商品
     *
     * @param bizProduct 商品
     * @return 结果
     */
    public int insertBizProduct(BizProduct bizProduct);

    /**
     * 修改商品
     *
     * @param bizProduct 商品
     * @return 结果
     */
    public int updateBizProduct(BizProduct bizProduct);

    /**
     * 删除商品
     *
     * @param id 商品主键
     * @return 结果
     */
    public int deleteBizProductById(Long id);

    /**
     * 批量删除商品
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizProductByIds(Long[] ids);

    Long selectCount();

    int updateByClassification(BizProduct bizProduct);

    List<BizProduct> getProductList(BizProduct bizProduct);

    BizProduct getProductInfo(@Param("supplierId") Long supplierId,
                              @Param("productName") String productName);

    List<BizProduct> supplierList();

    int batchUpdate(@Param("list") List<BizOrderProduct> bizProductList, @Param("updateBy")String updateBy);

    int batchUpdateByParam(@Param("list") List<BizProduct> bizProductList, @Param("updateBy")String updateBy);

    /**收藏的商品列表**/
    public List<BizProduct> getCollectProductList(@Param("clientId") Long clientId);


    List<BizProduct> selectListByParam(@Param("list")List<BizProjectOfferDetail> principalMaterialList);

    List<BizProduct> selectByStocks(@Param("warningStocks")Integer warningStocks);

}
