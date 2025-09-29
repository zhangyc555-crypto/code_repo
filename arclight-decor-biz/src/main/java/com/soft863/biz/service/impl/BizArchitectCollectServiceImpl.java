package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizArchitectCollect;
import com.soft863.biz.mapper.BizArchitectCollectMapper;
import com.soft863.biz.service.IBizArchitectCollectService;
import com.soft863.common.constant.Constants;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 设计师收藏Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-01
 */
@Service
public class BizArchitectCollectServiceImpl implements IBizArchitectCollectService {
    @Resource
    private BizArchitectCollectMapper bizArchitectCollectMapper;

    /**
     * 查询设计师收藏
     *
     * @param id 设计师收藏主键
     * @return 设计师收藏
     */
    @Override
    public BizArchitectCollect selectBizArchitectCollectById(Long id) {
        return bizArchitectCollectMapper.selectBizArchitectCollectById(id);
    }

    /**
     * 查询设计师收藏列表
     *
     * @param bizArchitectCollect 设计师收藏
     * @return 设计师收藏
     */
    @Override
    public List<BizArchitectCollect> selectBizArchitectCollectList(BizArchitectCollect bizArchitectCollect) {
        return bizArchitectCollectMapper.selectBizArchitectCollectList(bizArchitectCollect);
    }

    /**
     * 新增设计师收藏
     *
     * @param bizArchitectCollect 设计师收藏
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizArchitectCollect(BizArchitectCollect bizArchitectCollect) {
        bizArchitectCollect.setCreateTime(DateUtils.getNowDate());
        return bizArchitectCollectMapper.insertBizArchitectCollect(bizArchitectCollect);
    }

    /**
     * 修改设计师收藏
     *
     * @param bizArchitectCollect 设计师收藏
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizArchitectCollect(BizArchitectCollect bizArchitectCollect) {
        bizArchitectCollect.setUpdateTime(DateUtils.getNowDate());
        return bizArchitectCollectMapper.updateBizArchitectCollect(bizArchitectCollect);
    }

    /**
     * 批量删除设计师收藏
     *
     * @param ids 需要删除的设计师收藏主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizArchitectCollectByIds(Long[] ids) {
        return bizArchitectCollectMapper.deleteBizArchitectCollectByIds(ids);
    }

    /**
     * 删除设计师收藏信息
     *
     * @param id 设计师收藏主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizArchitectCollectById(Long id) {
        return bizArchitectCollectMapper.deleteBizArchitectCollectById(id);
    }

    /**
     * 收藏/取消收藏
     * @param bizArchitectCollect
     * @return
     */
    @Override
    public int addOrDelete(BizArchitectCollect bizArchitectCollect) {
        Long clientId = SecurityUtils.getLoginUser().getClientId();
        bizArchitectCollect.setClientId(clientId);
        List<BizArchitectCollect> collectList = bizArchitectCollectMapper.selectBizArchitectCollectList(bizArchitectCollect);
        //收藏
        if (String.valueOf(Constants.NUM_ZERO).equals(bizArchitectCollect.getDelFlag())){
            if (!CollectionUtils.isEmpty(collectList)){
                throw new ServiceException("不能重复收藏");
            }
            EntityUtils.setCreate(bizArchitectCollect);
            return bizArchitectCollectMapper.insertBizArchitectCollect(bizArchitectCollect);
        }else {
            //取消收藏
            if (CollectionUtils.isEmpty(collectList)){
                throw new ServiceException("取消收藏失败,未收藏过这个设计师");
            }
            EntityUtils.setUpdate(bizArchitectCollect);
            return bizArchitectCollectMapper.updateBizArchitectCollect(bizArchitectCollect);
        }
    }
}
