package com.soft863.biz.service;

import com.soft863.biz.domain.BizShoppingCart;
import com.soft863.biz.domain.request.BizShoppingCartCreateOrderVo;

import java.util.List;

/**
 * 购物车Service接口
 *
 * @author tianyakun
 * @date 2025-04-09
 */
public interface IBizShoppingCartService {
    /**
     * 查询购物车
     *
     * @param id 购物车主键
     * @return 购物车
     */
    public BizShoppingCart selectBizShoppingCartById(Long id);

    /**
     * 查询购物车列表
     *
     * @param bizShoppingCart 购物车
     * @return 购物车集合
     */
    public List<BizShoppingCart> selectBizShoppingCartList(BizShoppingCart bizShoppingCart);

    /**
     * 新增购物车
     *
     * @param bizShoppingCart 购物车
     * @return 结果
     */
    public int insertBizShoppingCart(BizShoppingCart bizShoppingCart);

    /**
     * 修改购物车
     *
     * @param bizShoppingCart 购物车
     * @return 结果
     */
    public int updateBizShoppingCart(BizShoppingCart bizShoppingCart);

    /**
     * 批量删除购物车
     *
     * @param ids 需要删除的购物车主键集合
     * @return 结果
     */
    public int deleteBizShoppingCartByIds(Long[] ids);

    /**
     * 删除购物车信息
     *
     * @param id 购物车主键
     * @return 结果
     */
    public int deleteBizShoppingCartById(Long id);

    /**
     * 查询购物车商品数量
     * @return
     */
    Long getProductCount();

    /**
     * 下单
     * @param createVo
     * @return
     */
    int createOrder(BizShoppingCartCreateOrderVo createVo);
}
