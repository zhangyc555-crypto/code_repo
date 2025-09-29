package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizMeasureHouseContractFile;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 预约量房项目合同Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-02
 */
public interface BizMeasureHouseContractFileMapper {
    /**
     * 查询预约量房项目合同
     *
     * @param id 预约量房项目合同主键
     * @return 预约量房项目合同
     */
    public BizMeasureHouseContractFile selectBizMeasureHouseContractFileById(Long id);

    /**
     * 查询预约量房项目合同列表
     *
     * @param bizMeasureHouseContractFile 预约量房项目合同
     * @return 预约量房项目合同集合
     */
    public List<BizMeasureHouseContractFile> selectBizMeasureHouseContractFileList(BizMeasureHouseContractFile bizMeasureHouseContractFile);

    public List<BizMeasureHouseContractFile> selectListByAppointId(@Param("appointId") Long appointId);
    public List<BizMeasureHouseContractFile> selectListByAppointIdList(@Param("appointIdList") List<Long> appointIdList);

    /**
     * 新增预约量房项目合同
     *
     * @param bizMeasureHouseContractFile 预约量房项目合同
     * @return 结果
     */
    public int insertBizMeasureHouseContractFile(BizMeasureHouseContractFile bizMeasureHouseContractFile);

    /**
     * 修改预约量房项目合同
     *
     * @param bizMeasureHouseContractFile 预约量房项目合同
     * @return 结果
     */
    public int updateBizMeasureHouseContractFile(BizMeasureHouseContractFile bizMeasureHouseContractFile);

    /**
     * 删除预约量房项目合同
     *
     * @param id 预约量房项目合同主键
     * @return 结果
     */
    public int deleteBizMeasureHouseContractFileById(Long id);

    public int deleteByAppointId(@Param("appointId") Long appointId);

    /**
     * 批量删除预约量房项目合同
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizMeasureHouseContractFileByIds(Long[] ids);

    int batchInsert(@Param("list") List<BizMeasureHouseContractFile> contractFileList);
}
