package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizDaysInfo;
import com.soft863.biz.mapper.BizDaysInfoMapper;
import com.soft863.biz.service.IBizDaysInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 天Service业务层处理
 *
 * @author soft863
 * @date 2025-04-27
 */
@Service
public class BizDaysInfoServiceImpl implements IBizDaysInfoService
{
    @Autowired
    private BizDaysInfoMapper bizDaysInfoMapper;

    /**
     * 查询天
     *
     * @param id 天主键
     * @return 天
     */
    @Override
    public BizDaysInfo selectBizDaysInfoById(Long id)
    {
        return bizDaysInfoMapper.selectBizDaysInfoById(id);
    }

    /**
     * 查询天列表
     *
     * @param bizDaysInfo 天
     * @return 天
     */
    @Override
    public List<BizDaysInfo> selectBizDaysInfoList(BizDaysInfo bizDaysInfo)
    {
        return bizDaysInfoMapper.selectBizDaysInfoList(bizDaysInfo);
    }

    /**
     * 新增天
     *
     * @param bizDaysInfo 天
     * @return 结果
     */
    @Override
    public int insertBizDaysInfo(BizDaysInfo bizDaysInfo)
    {
        return bizDaysInfoMapper.insertBizDaysInfo(bizDaysInfo);
    }

    /**
     * 修改天
     *
     * @param bizDaysInfo 天
     * @return 结果
     */
    @Override
    public int updateBizDaysInfo(BizDaysInfo bizDaysInfo)
    {
        return bizDaysInfoMapper.updateBizDaysInfo(bizDaysInfo);
    }

    /**
     * 批量删除天
     *
     * @param ids 需要删除的天主键
     * @return 结果
     */
    @Override
    public int deleteBizDaysInfoByIds(Long[] ids)
    {
        return bizDaysInfoMapper.deleteBizDaysInfoByIds(ids);
    }

    /**
     * 删除天信息
     *
     * @param id 天主键
     * @return 结果
     */
    @Override
    public int deleteBizDaysInfoById(Long id)
    {
        return bizDaysInfoMapper.deleteBizDaysInfoById(id);
    }


    public BizDaysInfo getDaysInfo(String date){
        return bizDaysInfoMapper.getDaysInfo(date);
    }
}
