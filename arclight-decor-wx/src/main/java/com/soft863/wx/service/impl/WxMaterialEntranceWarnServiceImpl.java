package com.soft863.wx.service.impl;

import java.util.List;

import com.soft863.biz.domain.vo.BizBuildScheduleListVO;
import com.soft863.biz.mapper.BizProjectScheduleMapper;
import com.soft863.biz.mapper.BizSetBuildWorkerMapper;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxMaterialEntranceWarn;
import com.soft863.wx.domain.vo.WxMaterialEntranceWarnVO;
import com.soft863.wx.domain.vo.WxMaterialScheduleWarnVO;
import com.soft863.wx.mapper.WxMaterialEntranceWarnMapper;
import com.soft863.wx.service.IWxMaterialEntranceWarnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 材料进场提醒Service业务层处理
 *
 * @author soft863
 * @date 2025-04-09
 */
@Service
public class WxMaterialEntranceWarnServiceImpl implements IWxMaterialEntranceWarnService
{
    @Autowired
    private WxMaterialEntranceWarnMapper wxMaterialEntranceWarnMapper;
    @Autowired
    private BizProjectScheduleMapper bizProjectScheduleMapper;
    @Autowired
    private BizSetBuildWorkerMapper buildWorkerMapper;

    /**
     * 查询材料进场提醒
     *
     * @param id 材料进场提醒主键
     * @return 材料进场提醒
     */
    @Override
    public WxMaterialEntranceWarn selectWxMaterialEntranceWarnById(Long id)
    {
        return wxMaterialEntranceWarnMapper.selectWxMaterialEntranceWarnById(id);
    }

    /**
     * 查询材料进场提醒列表
     *
     * @param wxMaterialEntranceWarn 材料进场提醒
     * @return 材料进场提醒
     */
    @Override
    public List<WxMaterialEntranceWarn> selectWxMaterialEntranceWarnList(WxMaterialEntranceWarn wxMaterialEntranceWarn)
    {
        return wxMaterialEntranceWarnMapper.selectWxMaterialEntranceWarnList(wxMaterialEntranceWarn);
    }

    /**
     * 新增材料进场提醒
     *
     * @param wxMaterialEntranceWarn 材料进场提醒
     * @return 结果
     */
    @Override
    public int insertWxMaterialEntranceWarn(WxMaterialEntranceWarn wxMaterialEntranceWarn)
    {
        EntityUtils.setCreate(wxMaterialEntranceWarn);
        return wxMaterialEntranceWarnMapper.insertWxMaterialEntranceWarn(wxMaterialEntranceWarn);
    }

    /**
     * 修改材料进场提醒
     *
     * @param wxMaterialEntranceWarn 材料进场提醒
     * @return 结果
     */
    @Override
    public int updateWxMaterialEntranceWarn(WxMaterialEntranceWarn wxMaterialEntranceWarn)
    {
        EntityUtils.setUpdate(wxMaterialEntranceWarn);
        return wxMaterialEntranceWarnMapper.updateWxMaterialEntranceWarn(wxMaterialEntranceWarn);
    }

    /**
     * 批量删除材料进场提醒
     *
     * @param ids 需要删除的材料进场提醒主键
     * @return 结果
     */
    @Override
    public int deleteWxMaterialEntranceWarnByIds(Long[] ids)
    {
        return wxMaterialEntranceWarnMapper.deleteWxMaterialEntranceWarnByIds(ids);
    }

    /**
     * 删除材料进场提醒信息
     *
     * @param id 材料进场提醒主键
     * @return 结果
     */
    @Override
    public int deleteWxMaterialEntranceWarnById(Long id)
    {
        return wxMaterialEntranceWarnMapper.deleteWxMaterialEntranceWarnById(id);
    }

    @Override
    public WxMaterialEntranceWarnVO getEntranceWarn(String projectCode, String item){
        WxMaterialEntranceWarnVO entranceWarnVO = wxMaterialEntranceWarnMapper.getEntranceWarn(projectCode, item);
        if(entranceWarnVO != null){
            /**获取工人、工期等信息**/
            entranceWarnVO.setWorkList(bizProjectScheduleMapper.getWorker(projectCode, item));
        }
        return entranceWarnVO;
    }

    @Override
    public List<WxMaterialScheduleWarnVO> getEntranceWarnList(String projectCode){
        List<WxMaterialScheduleWarnVO> warnVOList = wxMaterialEntranceWarnMapper.getEntranceWarnList(projectCode);
        if(warnVOList.size() > 0){
            warnVOList.stream().forEach(w ->{
                w.setWorkList(buildWorkerMapper.getListByScheduleId(w.getId()));
            });

        }
        return warnVOList;
    }
}
