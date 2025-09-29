package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.vo.BizBuildAchievementVO;
import com.soft863.biz.mapper.BizBuildEffectDetailRecordMapper;
import com.soft863.biz.mapper.BizBuildRecordMapper;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft863.biz.mapper.BizBuildEffectRecordMapper;
import com.soft863.biz.domain.project.BizBuildEffectRecord;
import com.soft863.biz.service.IBizBuildEffectRecordService;

/**
 * 平台_施工成果记录Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildEffectRecordServiceImpl implements IBizBuildEffectRecordService
{
    @Autowired
    private IBizBuildEffectRecordService bizBuildEffectRecordService;
    @Autowired
    private BizBuildEffectRecordMapper bizBuildEffectRecordMapper;
    @Autowired
    private BizBuildEffectDetailRecordMapper bizBuildEffectDetailRecordMapper;
    @Autowired
    private BizBuildRecordMapper bizBuildRecordMapper;

    /**
     * 查询平台_施工成果记录
     *
     * @param id 平台_施工成果记录主键
     * @return 平台_施工成果记录
     */
    @Override
    public BizBuildEffectRecord selectBizBuildEffectRecordById(Long id)
    {
        return bizBuildEffectRecordMapper.selectBizBuildEffectRecordById(id);
    }

    /**
     * 查询平台_施工成果记录列表
     *
     * @param bizBuildEffectRecord 平台_施工成果记录
     * @return 平台_施工成果记录
     */
    @Override
    public List<BizBuildEffectRecord> selectBizBuildEffectRecordList(BizBuildEffectRecord bizBuildEffectRecord)
    {
        List<BizBuildEffectRecord> recordList = bizBuildEffectRecordMapper.selectBizBuildEffectRecordList(bizBuildEffectRecord);
        if(recordList.size() > 0){
            recordList.stream().forEach(r ->{
                r.setDetailRecordList(bizBuildEffectDetailRecordMapper.getDetailRecordList(r.getId()));
            });
        }
        return recordList;
    }

    /**
     * 新增平台_施工成果记录
     *
     * @param bizBuildEffectRecord 平台_施工成果记录
     * @return 结果
     */
    @Override
    public int insertBizBuildEffectRecord(BizBuildEffectRecord bizBuildEffectRecord)
    {
        EntityUtils.setCreate(bizBuildEffectRecord);
        int res = bizBuildEffectRecordMapper.insertBizBuildEffectRecord(bizBuildEffectRecord);
        if(res > 0){
            if(StringUtils.isNotNull(bizBuildEffectRecord.getDetailRecordList())){
                bizBuildEffectRecord.getDetailRecordList().stream().forEach(e ->{
                    e.setEffectId(bizBuildEffectRecord.getId());
                    EntityUtils.setCreate(e);
                    bizBuildEffectDetailRecordMapper.insertBizBuildEffectDetailRecord(e);
                });
            }
        }
        return res;
    }

    /**
     * 修改平台_施工成果记录
     *
     * @param bizBuildEffectRecord 平台_施工成果记录
     * @return 结果
     */
    @Override
    public int updateBizBuildEffectRecord(BizBuildEffectRecord bizBuildEffectRecord)
    {
        EntityUtils.setUpdate(bizBuildEffectRecord);
        return bizBuildEffectRecordMapper.updateBizBuildEffectRecord(bizBuildEffectRecord);
    }

    /**
     * 批量删除平台_施工成果记录
     *
     * @param ids 需要删除的平台_施工成果记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildEffectRecordByIds(Long[] ids)
    {
        return bizBuildEffectRecordMapper.deleteBizBuildEffectRecordByIds(ids);
    }

    /**
     * 删除平台_施工成果记录信息
     *
     * @param id 平台_施工成果记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildEffectRecordById(Long id)
    {
        return bizBuildEffectRecordMapper.deleteBizBuildEffectRecordById(id);
    }

    @Override
    public BizBuildAchievementVO getBuildAchievement(String item, Long projectId){
        BizBuildAchievementVO achievementVO = bizBuildEffectRecordMapper.getBuildAchievement(item, projectId);
        if(achievementVO != null){
            /**获取工人信息**/
            achievementVO.setWorkList(bizBuildRecordMapper.getWorker(projectId, item));
            /**获取施工成果**/
            BizBuildEffectRecord effectRecord = new BizBuildEffectRecord();
            effectRecord.setItem(item);
            effectRecord.setProjectId(projectId);
            achievementVO.setEffectList(bizBuildEffectRecordMapper.selectBizBuildEffectRecordList(effectRecord));
        }
        return achievementVO;
    }
}
