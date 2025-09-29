package com.soft863.wx.service.impl;

import java.util.List;

import com.soft863.biz.mapper.BizBuildRecordMapper;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxBuildClockIn;
import com.soft863.wx.domain.vo.WxClockRecordVO;
import com.soft863.wx.mapper.WxBuildClockInMapper;
import com.soft863.wx.service.IWxBuildClockInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 施工打卡Service业务层处理
 *
 * @author soft863
 * @date 2025-04-03
 */
@Service
public class WxBuildClockInServiceImpl implements IWxBuildClockInService
{
    @Autowired
    private WxBuildClockInMapper wxBuildClockInMapper;
    @Autowired
    private BizBuildRecordMapper bizBuildRecordMapper;

    /**
     * 查询施工打卡
     *
     * @param id 施工打卡主键
     * @return 施工打卡
     */
    @Override
    public WxBuildClockIn selectWxBuildClockInById(Long id)
    {
        return wxBuildClockInMapper.selectWxBuildClockInById(id);
    }

    /**
     * 查询施工打卡列表
     *
     * @param wxBuildClockIn 施工打卡
     * @return 施工打卡
     */
    @Override
    public List<WxBuildClockIn> selectWxBuildClockInList(WxBuildClockIn wxBuildClockIn)
    {
        return wxBuildClockInMapper.selectWxBuildClockInList(wxBuildClockIn);
    }

    /**
     * 新增施工打卡
     *
     * @param wxBuildClockIn 施工打卡
     * @return 结果
     */
    @Override
    public int insertWxBuildClockIn(WxBuildClockIn wxBuildClockIn)
    {
        EntityUtils.setCreate(wxBuildClockIn);
        return wxBuildClockInMapper.insertWxBuildClockIn(wxBuildClockIn);
    }

    /**
     * 修改施工打卡
     *
     * @param wxBuildClockIn 施工打卡
     * @return 结果
     */
    @Override
    public int updateWxBuildClockIn(WxBuildClockIn wxBuildClockIn)
    {
        EntityUtils.setCreate(wxBuildClockIn);
        return wxBuildClockInMapper.updateWxBuildClockIn(wxBuildClockIn);
    }

    /**
     * 批量删除施工打卡
     *
     * @param ids 需要删除的施工打卡主键
     * @return 结果
     */
    @Override
    public int deleteWxBuildClockInByIds(Long[] ids)
    {
        return wxBuildClockInMapper.deleteWxBuildClockInByIds(ids);
    }

    /**
     * 删除施工打卡信息
     *
     * @param id 施工打卡主键
     * @return 结果
     */
    @Override
    public int deleteWxBuildClockInById(Long id)
    {
        return wxBuildClockInMapper.deleteWxBuildClockInById(id);
    }

    @Override
    public WxClockRecordVO getClockInfo(String item, Long projectId){
        WxClockRecordVO clockRecordVO = wxBuildClockInMapper.getClockInfo(item,projectId);
        if(clockRecordVO != null){
            /**获取施工打卡记录**/
            clockRecordVO.setClockInList(wxBuildClockInMapper.getBuildClockInList(item,projectId));
            /**获取工人信息**/
            clockRecordVO.setWorkList(bizBuildRecordMapper.getWorker(projectId, item));
        }
        return clockRecordVO;
    }
}
