package com.soft863.biz.service;

import com.soft863.biz.domain.BizArchitectAppointConfig;
import com.soft863.biz.domain.BizMeasureHouseAppoint;
import com.soft863.biz.domain.BizMeasureHouseAppointConfig;
import com.soft863.biz.domain.response.BizMeasureHouseOfferDetailVO;
import com.soft863.biz.domain.vo.WxArchitectTaskListVO;

import java.util.List;

/**
 * 量房预约Service接口
 *
 * @author tianyakun
 * @date 2025-04-02
 */
public interface IBizMeasureHouseAppointService {
    /**
     * 查询量房预约
     *
     * @param id 量房预约主键
     * @return 量房预约
     */
    public BizMeasureHouseAppoint selectBizMeasureHouseAppointById(Long id);

    /**
     * 查询量房预约列表
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 量房预约集合
     */
    public List<BizMeasureHouseAppoint> selectBizMeasureHouseAppointList(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    /**
     * 客户获取量房预约列表
     * @return
     */
    public List<BizMeasureHouseAppoint> clientGetList();

    /**
     * 新增量房预约
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 结果
     */
    public int insertBizMeasureHouseAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    /**
     * 修改量房预约
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 结果
     */
    public int updateBizMeasureHouseAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    List<BizArchitectAppointConfig> architectAppointList(Long architectUserId);

    /**
     * 获取量房预约时间段
     * @param bizMeasureHouseAppoint
     * @return
     */
    List<BizMeasureHouseAppointConfig> configList(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    /**
     * 上传详细报价
     * @return
     */
    int uploadOfferDetail(BizMeasureHouseAppoint bizMeasureHouseAppoint) throws Exception;

    /**
     * 上传合同
     * @param bizMeasureHouseAppoint
     * @return
     */
    int uploadContract(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    /**
     * 取消预约
     * @param bizMeasureHouseAppoint
     * @return
     */
    int cancelAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    /**
     * 设计师任务列表
     * @return
     */
    WxArchitectTaskListVO taskList(Long userId,String status);

    /**
     * 详细报价
     * @param appointId
     * @return
     */
    List<BizMeasureHouseOfferDetailVO> detailOffer(Long appointId);
}
