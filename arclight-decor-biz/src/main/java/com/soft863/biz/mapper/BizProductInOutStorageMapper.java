package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizProductInOutStorage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品出入库Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-06
 */
public interface BizProductInOutStorageMapper {
    /**
     * 查询商品出入库
     *
     * @param id 商品出入库主键
     * @return 商品出入库
     */
    public BizProductInOutStorage selectBizProductInOutStorageById(Long id);

    /**
     * 查询商品出入库列表
     *
     * @param bizProductInOutStorage 商品出入库
     * @return 商品出入库集合
     */
    public List<BizProductInOutStorage> selectBizProductInOutStorageList(BizProductInOutStorage bizProductInOutStorage);

    /**
     * 新增商品出入库
     *
     * @param bizProductInOutStorage 商品出入库
     * @return 结果
     */
    public int insertBizProductInOutStorage(BizProductInOutStorage bizProductInOutStorage);

    public int batchInsertBizProductInOutStorage(@Param("list") List<BizProductInOutStorage> list);

    /**
     * 修改商品出入库
     *
     * @param bizProductInOutStorage 商品出入库
     * @return 结果
     */
    public int updateBizProductInOutStorage(BizProductInOutStorage bizProductInOutStorage);

    /**
     * 删除商品出入库
     *
     * @param id 商品出入库主键
     * @return 结果
     */
    public int deleteBizProductInOutStorageById(Long id);

    /**
     * 批量删除商品出入库
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizProductInOutStorageByIds(Long[] ids);
}
