package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizWarrantyInfo;
import com.soft863.biz.domain.vo.BizWarrantyInfoVO;
import com.soft863.biz.mapper.BizWarrantyInfoMapper;
import com.soft863.biz.service.IBizWarrantyInfoService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 项目管理_质保清单Service业务层处理
 *
 * @author soft863
 * @date 2025-04-16
 */
@Service
public class BizWarrantyInfoServiceImpl implements IBizWarrantyInfoService
{
    @Autowired
    private BizWarrantyInfoMapper bizWarrantyInfoMapper;

    /**
     * 查询项目管理_质保清单
     *
     * @param id 项目管理_质保清单主键
     * @return 项目管理_质保清单
     */
    @Override
    public BizWarrantyInfo selectBizWarrantyInfoById(Long id)
    {
        return bizWarrantyInfoMapper.selectBizWarrantyInfoById(id);
    }

    /**
     * 查询项目管理_质保清单列表
     *
     * @param bizWarrantyInfo 项目管理_质保清单
     * @return 项目管理_质保清单
     */
    @Override
    public List<BizWarrantyInfo> selectBizWarrantyInfoList(BizWarrantyInfo bizWarrantyInfo)
    {
        return bizWarrantyInfoMapper.selectBizWarrantyInfoList(bizWarrantyInfo);
    }

    /**
     * 新增项目管理_质保清单
     *
     * @param bizWarrantyInfo 项目管理_质保清单
     * @return 结果
     */
    @Override
    public int insertBizWarrantyInfo(BizWarrantyInfo bizWarrantyInfo)
    {
        EntityUtils.setCreate(bizWarrantyInfo);
        return bizWarrantyInfoMapper.insertBizWarrantyInfo(bizWarrantyInfo);
    }

    /**
     * 修改项目管理_质保清单
     *
     * @param bizWarrantyInfo 项目管理_质保清单
     * @return 结果
     */
    @Override
    public int updateBizWarrantyInfo(BizWarrantyInfo bizWarrantyInfo)
    {
        EntityUtils.setUpdate(bizWarrantyInfo);
        return bizWarrantyInfoMapper.updateBizWarrantyInfo(bizWarrantyInfo);
    }

    @Override
    /**确认质保清单**/
    public int editWarranty(BizWarrantyInfo bizWarrantyInfo){
        EntityUtils.setUpdate(bizWarrantyInfo);
        return bizWarrantyInfoMapper.editWarranty(bizWarrantyInfo);
    }

    /**
     * 批量删除项目管理_质保清单
     *
     * @param ids 需要删除的项目管理_质保清单主键
     * @return 结果
     */
    @Override
    public int deleteBizWarrantyInfoByIds(Long[] ids)
    {
        return bizWarrantyInfoMapper.deleteBizWarrantyInfoByIds(ids);
    }

    /**
     * 删除项目管理_质保清单信息
     *
     * @param id 项目管理_质保清单主键
     * @return 结果
     */
    @Override
    public int deleteBizWarrantyInfoById(Long id)
    {
        return bizWarrantyInfoMapper.deleteBizWarrantyInfoById(id);
    }

    @Override
    public int deleteWarrantyByProjectId(Long projectId){
        return bizWarrantyInfoMapper.deleteWarrantyByProjectId(projectId);
    }

    @Override
    public BizWarrantyInfoVO getWarrantyInfo(Long projectId){
        BizWarrantyInfoVO warrantyInfoVO = bizWarrantyInfoMapper.getWarrantyInfo(projectId);
        if(warrantyInfoVO != null){
            /**获取质保清单**/
            BizWarrantyInfo warrantyInfo = new BizWarrantyInfo();
            warrantyInfo.setProjectId(projectId);
            warrantyInfoVO.setInfoList(bizWarrantyInfoMapper.selectBizWarrantyInfoList(warrantyInfo));
        }
        return warrantyInfoVO;
    }
}
