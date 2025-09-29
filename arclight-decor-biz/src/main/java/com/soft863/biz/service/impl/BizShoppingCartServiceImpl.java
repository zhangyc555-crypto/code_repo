package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizShoppingCart;
import com.soft863.biz.domain.request.BizOrderCreateProductVo;
import com.soft863.biz.domain.request.BizOrderCreateVo;
import com.soft863.biz.domain.request.BizShoppingCartCreateOrderVo;
import com.soft863.biz.mapper.BizShoppingCartMapper;
import com.soft863.biz.service.IBizOrderService;
import com.soft863.biz.service.IBizShoppingCartService;
import com.soft863.common.constant.Constants;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 购物车Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-09
 */
@Service
public class BizShoppingCartServiceImpl implements IBizShoppingCartService {
    @Resource
    private BizShoppingCartMapper bizShoppingCartMapper;

    @Autowired
    private IBizOrderService bizOrderService;

    /**
     * 查询购物车
     *
     * @param id 购物车主键
     * @return 购物车
     */
    @Override
    public BizShoppingCart selectBizShoppingCartById(Long id) {
        return bizShoppingCartMapper.selectBizShoppingCartById(id);
    }

    /**
     * 查询购物车列表
     *
     * @param bizShoppingCart 购物车
     * @return 购物车
     */
    @Override
    public List<BizShoppingCart> selectBizShoppingCartList(BizShoppingCart bizShoppingCart) {
        bizShoppingCart.setClientId(SecurityUtils.getLoginUser().getClientId());
        return bizShoppingCartMapper.selectBizShoppingCartList(bizShoppingCart);
    }

    /**
     * 新增购物车
     *
     * @param bizShoppingCart 购物车
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizShoppingCart(BizShoppingCart bizShoppingCart) {
        BizShoppingCart selectParam=new BizShoppingCart();
        selectParam.setClientId(SecurityUtils.getLoginUser().getClientId());
        selectParam.setProductId(bizShoppingCart.getProductId());
        List<BizShoppingCart> shoppingCartList = bizShoppingCartMapper.getList(selectParam);
        if (bizShoppingCart.getProductCount()==null){
            bizShoppingCart.setProductCount(Constants.NUM_ONE.longValue());
        }
        //加入购物车的商品不在用户的购物车中,新增
        if (CollectionUtils.isEmpty(shoppingCartList)){
            bizShoppingCart.setClientId(SecurityUtils.getLoginUser().getClientId());
            EntityUtils.setCreate(bizShoppingCart);
            return bizShoppingCartMapper.insertBizShoppingCart(bizShoppingCart);
        }
        //已在用户的购物车中,则更新商品数量
        BizShoppingCart shoppingCart = shoppingCartList.get(0);
        shoppingCart.setProductCount(shoppingCart.getProductCount()+bizShoppingCart.getProductCount());
        EntityUtils.setUpdate(shoppingCart);
        return bizShoppingCartMapper.updateBizShoppingCart(shoppingCart);
    }

    /**
     * 修改购物车
     *
     * @param bizShoppingCart 购物车
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizShoppingCart(BizShoppingCart bizShoppingCart) {
        //如果购物车商品数量为0,则删除该商品
        if (bizShoppingCart.getProductCount()!=null&&bizShoppingCart.getProductCount()<=0){
            return bizShoppingCartMapper.deleteBizShoppingCartById(bizShoppingCart.getId());
        }
        EntityUtils.setUpdate(bizShoppingCart);
        return bizShoppingCartMapper.updateBizShoppingCart(bizShoppingCart);
    }

    /**
     * 批量删除购物车
     *
     * @param ids 需要删除的购物车主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizShoppingCartByIds(Long[] ids) {
        return bizShoppingCartMapper.deleteBizShoppingCartByIds(ids);
    }

    /**
     * 删除购物车信息
     *
     * @param id 购物车主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizShoppingCartById(Long id) {
        return bizShoppingCartMapper.deleteBizShoppingCartById(id);
    }

    /**
     * 查询购物车商品数量
     * @return
     */
    @Override
    public Long getProductCount() {
        Long clientId=null;
        try {
            clientId = SecurityUtils.getLoginUser().getClientId();
        } catch (Exception ignored) {
            return Long.valueOf(Constants.NUM_ZERO);
        }
        return bizShoppingCartMapper.selectShoppingCartProductCount(clientId);
    }

    /**
     * 下单
     * @param createVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int createOrder(BizShoppingCartCreateOrderVo createVo) {
        //创建订单
        int result = doCreateOrder(createVo);
        //删除购物车商品
        if (result>0){
            bizShoppingCartMapper.deleteBizShoppingCartByIds(createVo.getIdList().toArray(new Long[0]));
        }
        return result;
    }

    /**
     * 创建订单
     * @param createVo
     */
    private int doCreateOrder(BizShoppingCartCreateOrderVo createVo) {
        List<BizShoppingCart> shoppingCartList = bizShoppingCartMapper.selectListByIdList(createVo.getIdList());
        BizOrderCreateVo orderCreateVo=new BizOrderCreateVo();
        orderCreateVo.setClientAddressId(createVo.getClientAddressId());
        orderCreateVo.setExpectedArrivalDate(createVo.getExpectedArrivalDate());
        List<BizOrderCreateProductVo> productVoList = shoppingCartList.stream().map(shoppingCart -> {
            BizOrderCreateProductVo productVo = new BizOrderCreateProductVo();
            productVo.setProductId(shoppingCart.getProductId());
            productVo.setProductCount(shoppingCart.getProductCount());
            return productVo;
        }).collect(Collectors.toList());
        orderCreateVo.setProductList(productVoList);
        return bizOrderService.createOrder(orderCreateVo);
    }
}
