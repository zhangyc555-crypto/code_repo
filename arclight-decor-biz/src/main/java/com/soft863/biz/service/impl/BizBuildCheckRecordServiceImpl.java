package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.vo.BizBuildCheckVO;
import com.soft863.biz.mapper.BizBuildCheckFileMapper;
import com.soft863.biz.mapper.BizBuildCheckRecordDetailMapper;
import com.soft863.biz.mapper.BizBuildRecordMapper;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft863.biz.mapper.BizBuildCheckRecordMapper;
import com.soft863.biz.domain.project.BizBuildCheckRecord;
import com.soft863.biz.service.IBizBuildCheckRecordService;

/**
 * 项目管理_验收记录Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildCheckRecordServiceImpl implements IBizBuildCheckRecordService
{
    @Autowired
    private BizBuildCheckRecordMapper bizBuildCheckRecordMapper;
    @Autowired
    private BizBuildRecordMapper bizBuildRecordMapper;

    /**
     * 查询项目管理_验收记录
     *
     * @param id 项目管理_验收记录主键
     * @return 项目管理_验收记录
     */
    @Override
    public BizBuildCheckRecord selectBizBuildCheckRecordById(Long id)
    {
        return bizBuildCheckRecordMapper.selectBizBuildCheckRecordById(id);
    }

    /**
     * 查询项目管理_验收记录列表
     *
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 项目管理_验收记录
     */
    @Override
    public List<BizBuildCheckRecord> selectBizBuildCheckRecordList(BizBuildCheckRecord bizBuildCheckRecord)
    {
        return bizBuildCheckRecordMapper.selectBizBuildCheckRecordList(bizBuildCheckRecord);
    }

    /**
     * 新增项目管理_验收记录
     *
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 结果
     */
    @Override
    public int insertBizBuildCheckRecord(BizBuildCheckRecord bizBuildCheckRecord)
    {
        EntityUtils.setCreate(bizBuildCheckRecord);
        return bizBuildCheckRecordMapper.insertBizBuildCheckRecord(bizBuildCheckRecord);
    }

    /**
     * 修改项目管理_验收记录
     *
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 结果
     */
    @Override
    public int updateBizBuildCheckRecord(BizBuildCheckRecord bizBuildCheckRecord)
    {
        EntityUtils.setUpdate(bizBuildCheckRecord);
        return bizBuildCheckRecordMapper.updateBizBuildCheckRecord(bizBuildCheckRecord);
    }

    /**
     * 批量删除项目管理_验收记录
     *
     * @param ids 需要删除的项目管理_验收记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildCheckRecordByIds(Long[] ids)
    {
        return bizBuildCheckRecordMapper.deleteBizBuildCheckRecordByIds(ids);
    }

    /**
     * 删除项目管理_验收记录信息
     *
     * @param id 项目管理_验收记录主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildCheckRecordById(Long id)
    {
        return bizBuildCheckRecordMapper.deleteBizBuildCheckRecordById(id);
    }

    @Override
    public BizBuildCheckVO getBuildCheckInfo(Long projectId, String type){
        BizBuildCheckVO bizBuildCheckVO = bizBuildCheckRecordMapper.getBuildCheckInfo(projectId, type);
        if(bizBuildCheckVO != null){
            /**获取工人信息**/
            bizBuildCheckVO.setWorkList(bizBuildRecordMapper.getWorker(projectId, type));
            /**验收记录**/
            bizBuildCheckVO.setCheckList(bizBuildCheckRecordMapper.getBuildCheckRecordList(projectId, type));
        }
        return bizBuildCheckVO;
    }

    public List<BizBuildCheckRecord> getCheckInfoStatus(Long projectId,String type){
        return bizBuildCheckRecordMapper.getCheckInfoStatus(projectId, type);
    }
}
