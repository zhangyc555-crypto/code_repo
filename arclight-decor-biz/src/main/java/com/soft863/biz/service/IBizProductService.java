package com.soft863.biz.service;

import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.domain.request.BizProductInOutStorageSaveVO;

import java.util.List;

/**
 * 商品Service接口
 *
 * @author tianyakun
 * @date 2025-04-06
 */
public interface IBizProductService {
    /**
     * 查询商品
     *
     * @param id 商品主键
     * @return 商品
     */
    public BizProduct selectBizProductById(Long id);

    /**
     * 查询商品列表
     *
     * @param bizProduct 商品
     * @return 商品集合
     */
    public List<BizProduct> selectBizProductList(BizProduct bizProduct);

    public List<BizProduct> getProductList(BizProduct bizProduct);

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
     * 批量删除商品
     *
     * @param ids 需要删除的商品主键集合
     * @return 结果
     */
    public int deleteBizProductByIds(Long[] ids);

    /**
     * 删除商品信息
     *
     * @param id 商品主键
     * @return 结果
     */
    public int deleteBizProductById(Long id);

    /**
     * 供应商查询商品列表
     * @param bizProduct
     * @return
     */
    List<BizProduct> getList(BizProduct bizProduct);

    int saveInOutStorage(BizProductInOutStorageSaveVO bizProductInOutStorageSaveVO);

    /**
     * 商品上下架
     * @param bizProduct
     * @return
     */
    int updateStatus(BizProduct bizProduct);

    /**
     * 客户查询商品列表
     * @param bizProduct
     * @return
     */
    List<BizProduct> productList(BizProduct bizProduct);
    /**
     * 供应商列表
     * @return
     */
    List<BizProduct> supplierList();

    /**
     * 客户获取商品详细信息
     * @param id
     * @return
     */
    BizProduct selectProductInfo(Long id);

    /**收藏的商品列表**/
    public List<BizProduct> getCollectProductList(Long clientId);
}
