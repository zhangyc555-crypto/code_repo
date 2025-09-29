package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizProjectPlane;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_平面图Mapper接口
 * 
 * @author soft863
 * @date 2025-03-28
 */
public interface BizProjectPlaneMapper 
{
    /**
     * 查询项目管理_平面图
     * 
     * @param id 项目管理_平面图主键
     * @return 项目管理_平面图
     */
    public BizProjectPlane selectBizProjectPlaneById(Long id);

    /**
     * 查询项目管理_平面图列表
     * 
     * @param bizProjectPlane 项目管理_平面图
     * @return 项目管理_平面图集合
     */
    public List<BizProjectPlane> selectBizProjectPlaneList(BizProjectPlane bizProjectPlane);

    /**
     * 新增项目管理_平面图
     * 
     * @param bizProjectPlane 项目管理_平面图
     * @return 结果
     */
    public int insertBizProjectPlane(BizProjectPlane bizProjectPlane);

    /**
     * 修改项目管理_平面图
     * 
     * @param bizProjectPlane 项目管理_平面图
     * @return 结果
     */
    public int updateBizProjectPlane(BizProjectPlane bizProjectPlane);

    /**
     * 删除项目管理_平面图
     * 
     * @param id 项目管理_平面图主键
     * @return 结果
     */
    public int deleteBizProjectPlaneById(Long id);

    /**
     * 批量删除项目管理_平面图
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizProjectPlaneByIds(Long[] ids);

    public int deletePlaneByCode(String code);

    public List<BizProjectPlane> getPlaneListByCode(@Param("projectCode") String projectCode);
}
