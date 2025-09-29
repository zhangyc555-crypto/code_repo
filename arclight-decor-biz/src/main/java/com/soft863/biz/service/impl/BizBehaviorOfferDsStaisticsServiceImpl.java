package com.soft863.biz.service.impl;

import java.util.Date;
import java.util.List;

import com.soft863.biz.domain.staistics.BizBehaviorOfferDsStaistics;
import com.soft863.biz.domain.vo.BizOfferDownAShareListVO;
import com.soft863.biz.mapper.BizBehaviorOfferDsStaisticsMapper;
import com.soft863.biz.service.IBizBehaviorOfferDsStaisticsService;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户行为统计_装修报价下载量和分享量Service业务层处理
 *
 * @author soft863
 * @date 2025-03-25
 */
@Service
public class BizBehaviorOfferDsStaisticsServiceImpl implements IBizBehaviorOfferDsStaisticsService
{
    @Autowired
    private BizBehaviorOfferDsStaisticsMapper bizBehaviorOfferDsStaisticsMapper;

    /**
     * 查询用户行为统计_装修报价下载量和分享量列表
     *
     * @param bizBehaviorOfferDsStaistics 用户行为统计_装修报价下载量和分享量
     * @return 用户行为统计_装修报价下载量和分享量
     */
    @Override
    public List<BizBehaviorOfferDsStaistics> selectBizBehaviorOfferDsStaisticsList(BizBehaviorOfferDsStaistics bizBehaviorOfferDsStaistics)
    {
        return bizBehaviorOfferDsStaisticsMapper.selectBizBehaviorOfferDsStaisticsList(bizBehaviorOfferDsStaistics);
    }

    /**
     * 新增用户行为统计_装修报价下载量和分享量
     *
     * @param bizBehaviorOfferDsStaistics 用户行为统计_装修报价下载量和分享量
     * @return 结果
     */
    @Override
    public int insertBizBehaviorOfferDsStaistics(BizBehaviorOfferDsStaistics bizBehaviorOfferDsStaistics)
    {
        EntityUtils.setCreate(bizBehaviorOfferDsStaistics);
        return bizBehaviorOfferDsStaisticsMapper.insertBizBehaviorOfferDsStaistics(bizBehaviorOfferDsStaistics);
    }

    /**分享报价**/
    @Override
    public int addShare()
    {
        BizBehaviorOfferDsStaistics bizBehaviorOfferDsStaistics = new BizBehaviorOfferDsStaistics();
        EntityUtils.setCreate(bizBehaviorOfferDsStaistics);
        bizBehaviorOfferDsStaistics.setType("1");
        return bizBehaviorOfferDsStaisticsMapper.insertBizBehaviorOfferDsStaistics(bizBehaviorOfferDsStaistics);
    }

    @Override
    public BizOfferDownAShareListVO getDownAShare(Date startDate, Date endDate, String dateStr){
        BizOfferDownAShareListVO downAShareListVO = new BizOfferDownAShareListVO();
        downAShareListVO.setDownList(bizBehaviorOfferDsStaisticsMapper.getDownAShare(startDate, endDate,dateStr,"1"));
        downAShareListVO.setShareList(bizBehaviorOfferDsStaisticsMapper.getDownAShare(startDate, endDate,dateStr,"1"));
        return downAShareListVO;
    }
}
