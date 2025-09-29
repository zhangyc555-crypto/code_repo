package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.project.BizBuildRecord;
import com.soft863.biz.domain.vo.BizBuildRecordDateVO;
import com.soft863.biz.domain.vo.BizBuildRecordVO;
import com.soft863.biz.mapper.BizBuildRecordMapper;
import com.soft863.biz.service.IBizBuildRecordService;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 平台_施工记录Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildRecordServiceImpl implements IBizBuildRecordService
{
    @Autowired
    private BizBuildRecordMapper bizBuildRecordMapper;

    /**
     * 查询平台_施工记录
     *
     * @param id 平台_施工记录主键
     * @return 平台_施工记录
     */
    @Override
    public BizBuildRecord selectBizBuildRecordById(Long id)
    {
        return bizBuildRecordMapper.selectBizBuildRecordById(id);
    }

    /**
     * 查询平台_施工记录列表
     *
     * @param bizBuildRecord 平台_施工记录
     * @return 平台_施工记录
     */
    @Override
    public List<BizBuildRecord> selectBizBuildRecordList(BizBuildRecord bizBuildRecord)
    {
        return bizBuildRecordMapper.selectBizBuildRecordList(bizBuildRecord);
    }

    /**
     * 新增平台_施工记录
     *
     * @param bizBuildRecord 平台_施工记录
     * @return 结果
     */
    @Override
    public int insertBizBuildRecord(BizBuildRecord bizBuildRecord)
    {
        EntityUtils.setCreate(bizBuildRecord);
        return bizBuildRecordMapper.insertBizBuildRecord(bizBuildRecord);
    }

    /**
     * 修改平台_施工记录
     *
     * @param bizBuildRecord 平台_施工记录
     * @return 结果
     */
    @Override
    public int updateBizBuildRecord(BizBuildRecord bizBuildRecord)
    {
        EntityUtils.setUpdate(bizBuildRecord);
        return bizBuildRecordMapper.updateBizBuildRecord(bizBuildRecord);
    }

    /**
     * 批量删除平台_施工记录
     *
     * @param ids 需要删除的平台_施工记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildRecordByIds(Long[] ids)
    {
        return bizBuildRecordMapper.deleteBizBuildRecordByIds(ids);
    }

    /**
     * 删除平台_施工记录信息
     *
     * @param id 平台_施工记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildRecordById(Long id)
    {
        return bizBuildRecordMapper.deleteBizBuildRecordById(id);
    }

    @Override
    public BizBuildRecordVO getWorkBuildRecord(Long projectId, String type){
        BizBuildRecordVO buildRecordVO = bizBuildRecordMapper.getWorkBuildRecord(projectId, type);
        if(buildRecordVO != null){
            /**获取施工打卡记录**/
            List<BizBuildRecordDateVO> dateVOList = bizBuildRecordMapper.getWorkBuildDate(projectId, type);
            if(dateVOList.size() > 0){
                dateVOList.stream().forEach(list ->{
                    list.setBuildRecordList(bizBuildRecordMapper.getWorkBuildRecordList(projectId,type,list.getBuildDate()));
                });
            }
            buildRecordVO.setDateVOList(dateVOList);
            /**获取工人信息**/
            buildRecordVO.setWorkList(bizBuildRecordMapper.getWorker(projectId, type));
        }
        return buildRecordVO;
    }
}
