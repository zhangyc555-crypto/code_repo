package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizShoppingCart;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 购物车Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-09
 */
public interface BizShoppingCartMapper {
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

    public List<BizShoppingCart> selectListByIdList(@Param("idList") List<Long> idList);


    public List<BizShoppingCart> getList(BizShoppingCart bizShoppingCart);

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
     * 删除购物车
     *
     * @param id 购物车主键
     * @return 结果
     */
    public int deleteBizShoppingCartById(Long id);

    /**
     * 批量删除购物车
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizShoppingCartByIds(Long[] ids);

    Long selectShoppingCartProductCount(@Param("clientId") Long clientId);

}
