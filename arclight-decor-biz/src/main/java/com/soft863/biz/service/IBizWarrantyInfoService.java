package com.soft863.biz.service;

import com.soft863.biz.domain.BizWarrantyInfo;
import com.soft863.biz.domain.vo.BizWarrantyInfoVO;

import java.util.List;

/**
 * 项目管理_质保清单Service接口
 * 
 * @author soft863
 * @date 2025-04-16
 */
public interface IBizWarrantyInfoService 
{
    /**
     * 查询项目管理_质保清单
     * 
     * @param id 项目管理_质保清单主键
     * @return 项目管理_质保清单
     */
    public BizWarrantyInfo selectBizWarrantyInfoById(Long id);

    /**
     * 查询项目管理_质保清单列表
     * 
     * @param bizWarrantyInfo 项目管理_质保清单
     * @return 项目管理_质保清单集合
     */
    public List<BizWarrantyInfo> selectBizWarrantyInfoList(BizWarrantyInfo bizWarrantyInfo);

    /**
     * 新增项目管理_质保清单
     * 
     * @param bizWarrantyInfo 项目管理_质保清单
     * @return 结果
     */
    public int insertBizWarrantyInfo(BizWarrantyInfo bizWarrantyInfo);

    /**
     * 修改项目管理_质保清单
     * 
     * @param bizWarrantyInfo 项目管理_质保清单
     * @return 结果
     */
    public int updateBizWarrantyInfo(BizWarrantyInfo bizWarrantyInfo);

    /**确认质保清单**/
    public int editWarranty(BizWarrantyInfo bizWarrantyInfo);

    /**
     * 批量删除项目管理_质保清单
     * 
     * @param ids 需要删除的项目管理_质保清单主键集合
     * @return 结果
     */
    public int deleteBizWarrantyInfoByIds(Long[] ids);

    /**
     * 删除项目管理_质保清单信息
     * 
     * @param id 项目管理_质保清单主键
     * @return 结果
     */
    public int deleteBizWarrantyInfoById(Long id);

    public int deleteWarrantyByProjectId(Long projectId);

   public BizWarrantyInfoVO getWarrantyInfo(Long projectId);
}
