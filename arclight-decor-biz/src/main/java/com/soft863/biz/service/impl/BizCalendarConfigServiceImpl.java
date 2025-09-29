package com.soft863.biz.service.impl;

import java.text.SimpleDateFormat;
import java.util.List;

import com.soft863.biz.domain.BizCalendarConfig;
import com.soft863.biz.mapper.BizCalendarConfigMapper;
import com.soft863.biz.service.IBizCalendarConfigService;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 日历配置Service业务层处理
 *
 * @author soft863
 * @date 2025-04-14
 */
@Service
public class BizCalendarConfigServiceImpl implements IBizCalendarConfigService
{
    @Autowired
    private BizCalendarConfigMapper bizCalendarConfigMapper;

    /**
     * 查询日历配置
     *
     * @param id 日历配置主键
     * @return 日历配置
     */
    @Override
    public BizCalendarConfig selectBizCalendarConfigById(Long id)
    {
        return bizCalendarConfigMapper.selectBizCalendarConfigById(id);
    }

    /**
     * 查询日历配置列表
     *
     * @param bizCalendarConfig 日历配置
     * @return 日历配置
     */
    @Override
    public List<BizCalendarConfig> selectBizCalendarConfigList(BizCalendarConfig bizCalendarConfig)
    {
        return bizCalendarConfigMapper.selectBizCalendarConfigList(bizCalendarConfig);
    }

    /**
     * 新增日历配置
     *
     * @param bizCalendarConfig 日历配置
     * @return 结果
     */
    @Override
    public int insertBizCalendarConfig(BizCalendarConfig bizCalendarConfig)
    {
        bizCalendarConfig.setCreateTime(DateUtils.getNowDate());
        return bizCalendarConfigMapper.insertBizCalendarConfig(bizCalendarConfig);
    }

    @Override
    public AjaxResult importCalendar(List<BizCalendarConfig> exList){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if (StringUtils.isNull(exList) || exList.size() == 0) {
            return AjaxResult.error("导入数据不能为空！");
        }
        for (BizCalendarConfig report : exList) {
            /**判断需要导入的数据是否已经存在**/
            BizCalendarConfig bizCalendarConfig = bizCalendarConfigMapper.getCalendarInfo(sdf.format(report.getSetDate()),report.getYear());
            if(bizCalendarConfig != null){
                /**存在先删除，再导入**/
                bizCalendarConfigMapper.deleteBizCalendarConfigById(bizCalendarConfig.getId());
            }
            EntityUtils.setCreate(report);
            bizCalendarConfigMapper.insertBizCalendarConfig(report);
        }
        return AjaxResult.success("导入成功");
    }

    /**
     * 修改日历配置
     *
     * @param bizCalendarConfig 日历配置
     * @return 结果
     */
    @Override
    public int updateBizCalendarConfig(BizCalendarConfig bizCalendarConfig)
    {
        bizCalendarConfig.setUpdateTime(DateUtils.getNowDate());
        return bizCalendarConfigMapper.updateBizCalendarConfig(bizCalendarConfig);
    }

    /**
     * 批量删除日历配置
     *
     * @param ids 需要删除的日历配置主键
     * @return 结果
     */
    @Override
    public int deleteBizCalendarConfigByIds(Long[] ids)
    {
        return bizCalendarConfigMapper.deleteBizCalendarConfigByIds(ids);
    }

    /**
     * 删除日历配置信息
     *
     * @param id 日历配置主键
     * @return 结果
     */
    @Override
    public int deleteBizCalendarConfigById(Long id)
    {
        return bizCalendarConfigMapper.deleteBizCalendarConfigById(id);
    }
}
