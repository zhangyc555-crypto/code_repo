package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizOrderReturnApplication;
import com.soft863.biz.domain.request.BizOrderReturnApplicationQueryVo;
import com.soft863.biz.domain.response.BizOrderReturnApplicationStatisticsVo;

import java.util.List;

/**
 * 订单退货申请Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-14
 */
public interface BizOrderReturnApplicationMapper {
    /**
     * 查询订单退货申请
     *
     * @param id 订单退货申请主键
     * @return 订单退货申请
     */
    public BizOrderReturnApplication selectBizOrderReturnApplicationById(Long id);
    public BizOrderReturnApplication selectDetailById(Long id);

    /**
     * 查询订单退货申请列表
     *
     * @param bizOrderReturnApplication 订单退货申请
     * @return 订单退货申请集合
     */
    public List<BizOrderReturnApplication> selectBizOrderReturnApplicationList(BizOrderReturnApplication bizOrderReturnApplication);

    /**
     * 新增订单退货申请
     *
     * @param bizOrderReturnApplication 订单退货申请
     * @return 结果
     */
    public int insertBizOrderReturnApplication(BizOrderReturnApplication bizOrderReturnApplication);

    /**
     * 修改订单退货申请
     *
     * @param bizOrderReturnApplication 订单退货申请
     * @return 结果
     */
    public int updateBizOrderReturnApplication(BizOrderReturnApplication bizOrderReturnApplication);

    /**
     * 删除订单退货申请
     *
     * @param id 订单退货申请主键
     * @return 结果
     */
    public int deleteBizOrderReturnApplicationById(Long id);

    /**
     * 批量删除订单退货申请
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizOrderReturnApplicationByIds(Long[] ids);

    List<BizOrderReturnApplication> selectList(BizOrderReturnApplicationQueryVo queryVo);

    BizOrderReturnApplicationStatisticsVo statistics(BizOrderReturnApplicationQueryVo queryVo);
}
