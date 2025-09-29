package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizFitmentTeam;
import com.soft863.biz.domain.BizFitmentTeamMember;
import com.soft863.biz.domain.response.BizFitmentTeamVO;
import com.soft863.biz.domain.vo.BizClientFitmentTeamVO;
import com.soft863.biz.mapper.BizFitmentTeamMapper;
import com.soft863.biz.mapper.BizFitmentTeamMemberMapper;
import com.soft863.biz.service.IBizFitmentTeamService;
import com.soft863.common.constant.Constants;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 装修团队Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@Service
public class BizFitmentTeamServiceImpl implements IBizFitmentTeamService {
    @Resource
    private BizFitmentTeamMapper bizFitmentTeamMapper;

    @Resource
    private BizFitmentTeamMemberMapper bizFitmentTeamMemberMapper;

    /**
     * 查询装修团队
     *
     * @param id 装修团队主键
     * @return 装修团队
     */
    @Override
    public BizFitmentTeam selectBizFitmentTeamById(Long id) {
        return bizFitmentTeamMapper.selectBizFitmentTeamById(id);
    }


    @Override
    public BizFitmentTeamVO selectBizFitmentTeamVOById(Long id) {
        BizFitmentTeam bizFitmentTeam= new BizFitmentTeam();
        bizFitmentTeam.setId(id);
        return selectBizFitmentTeamVO(bizFitmentTeam);
    }

    @Override
    public BizFitmentTeamVO selectBizFitmentTeamVO(BizFitmentTeam bizFitmentTeam) {
        //装修团队
        BizFitmentTeamVO bizFitmentTeamVO = bizFitmentTeamMapper.selectBizFitmentTeamVO(bizFitmentTeam);
        if (bizFitmentTeamVO==null){
            throw new ServiceException("参数错误,数据不存在");
        }
        //团队成员列表
        List<BizFitmentTeamMember> teamMemberList = bizFitmentTeamMemberMapper.selectByTeamId(bizFitmentTeamVO.getId());
        if (!CollectionUtils.isEmpty(teamMemberList)){
            teamMemberList.forEach(p->p.setProjectCount(bizFitmentTeamVO.getProjectCount()));
            bizFitmentTeamVO.setTeamMemberList(teamMemberList);
        }
        return bizFitmentTeamVO;
    }

    /**
     * 查询装修团队列表
     *
     * @param bizFitmentTeam 装修团队
     * @return 装修团队
     */
    @Override
    public List<BizFitmentTeamVO> selectBizFitmentTeamList(BizFitmentTeam bizFitmentTeam) {
        return bizFitmentTeamMapper.selectBizFitmentTeamVOList(bizFitmentTeam);
    }

    /**
     * 新增装修团队
     *
     * @param bizFitmentTeam 装修团队
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizFitmentTeam(BizFitmentTeam bizFitmentTeam) {
        //重复校验
        verifyRepeat(bizFitmentTeam);
        //保存装修团队信息
        EntityUtils.setCreate(bizFitmentTeam);
        bizFitmentTeam.setMemberCount(CollectionUtils.isEmpty(bizFitmentTeam.getTeamMemberList())? Constants.NUM_ZERO :bizFitmentTeam.getTeamMemberList().size());
        int result = bizFitmentTeamMapper.insertBizFitmentTeam(bizFitmentTeam);
        if (result>0){
            //保存装修团队成员信息
            saveBizFitmentTeamList(bizFitmentTeam);
        }
        return  result;
    }

    /**
     * 重复校验 团队名称不能重复,团队负责人和团队成员不能重复
     * @param bizFitmentTeam
     */
    private void verifyRepeat(BizFitmentTeam bizFitmentTeam){
        List<BizFitmentTeam> bizFitmentTeamList = bizFitmentTeamMapper.getBizFitmentTeamList(bizFitmentTeam);
        if (!CollectionUtils.isEmpty(bizFitmentTeamList)) {
            throw new ServiceException("团队名称/团队负责人不能重复");
        }
        Integer exist = null;
        if(StringUtils.isNotNull(bizFitmentTeam.getId())){
            if(StringUtils.isNotNull(bizFitmentTeam.getTeamMemberList()) && bizFitmentTeam.getTeamMemberList().size() > 0){
                exist = bizFitmentTeamMemberMapper.existByTeamIdAndUserIdList(bizFitmentTeam.getId(), bizFitmentTeam.getTeamMemberList().stream().map(BizFitmentTeamMember::getUserId).collect(Collectors.toList()));
            }
        }else {
            if(StringUtils.isNotNull(bizFitmentTeam.getTeamMemberList()) && bizFitmentTeam.getTeamMemberList().size() > 0){
                exist = bizFitmentTeamMemberMapper.existByTeamIdAndUserIdList(null, bizFitmentTeam.getTeamMemberList().stream().map(BizFitmentTeamMember::getUserId).collect(Collectors.toList()));
            }
        }
        if (exist!=null){
            throw new ServiceException("操作失败,团队成员已在其它团队中");
        }
    }

    /**
     * 修改装修团队
     *
     * @param bizFitmentTeam 装修团队
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizFitmentTeam(BizFitmentTeam bizFitmentTeam) {
        //重复校验
        verifyRepeat(bizFitmentTeam);
        //修改装修团队信息
        EntityUtils.setUpdate(bizFitmentTeam);
        bizFitmentTeam.setMemberCount(CollectionUtils.isEmpty(bizFitmentTeam.getTeamMemberList())? Constants.NUM_ZERO :bizFitmentTeam.getTeamMemberList().size());
        int result = bizFitmentTeamMapper.updateBizFitmentTeam(bizFitmentTeam);
        if (result>0){
            //编辑装修团队成员
            bizFitmentTeamMemberMapper.deleteBizFitmentTeamMemberByTeamId(bizFitmentTeam.getId());
            saveBizFitmentTeamList(bizFitmentTeam);
        }
        return result;
    }

    /**
     * 修改装修团队状态
     * @param bizFitmentTeam
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateStatus(BizFitmentTeam bizFitmentTeam) {
        //修改装修团队信息
        EntityUtils.setUpdate(bizFitmentTeam);
        return bizFitmentTeamMapper.updateBizFitmentTeam(bizFitmentTeam);
    }

    private void saveBizFitmentTeamList(BizFitmentTeam bizFitmentTeam) {
        List<BizFitmentTeamMember> teamMemberList = bizFitmentTeam.getTeamMemberList();
        if (CollectionUtils.isEmpty(teamMemberList)){
            return;
        }
        teamMemberList.forEach(bizFitmentTeamMember->{
            bizFitmentTeamMember.setTeamId(bizFitmentTeam.getId());
            bizFitmentTeamMember.setUserId(bizFitmentTeamMember.getUserId());
            EntityUtils.setCreate(bizFitmentTeamMember);
        });
        bizFitmentTeamMemberMapper.batchInsert(teamMemberList);

    }

    /**
     * 批量删除装修团队
     *
     * @param ids 需要删除的装修团队主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizFitmentTeamByIds(Long[] ids) {
        return bizFitmentTeamMapper.deleteBizFitmentTeamByIds(ids);
    }

    /**
     * 删除装修团队信息
     *
     * @param id 装修团队主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizFitmentTeamById(Long id) {
        return bizFitmentTeamMapper.deleteBizFitmentTeamById(id);
    }

    @Override
    public List<BizClientFitmentTeamVO> getTeamList(){
        return bizFitmentTeamMapper.getTeamList();
    }

    @Override
    public List<BizFitmentTeamVO> getFitmentTeamList(Long clientId) {
        return bizFitmentTeamMapper.getFitmentTeamVOList(clientId);
    }

    @Override
    public BizFitmentTeamVO getFitmentTeamVOById(Long id,Long clientId) {
        //装修团队
        BizFitmentTeamVO bizFitmentTeamVO = bizFitmentTeamMapper.getFitmentTeamVOById(id,clientId);
        if (bizFitmentTeamVO==null){
            throw new ServiceException("参数错误,数据不存在");
        }
        //团队成员列表
        List<BizFitmentTeamMember> teamMemberList = bizFitmentTeamMemberMapper.selectListByTeamId(id);
        if (!CollectionUtils.isEmpty(teamMemberList)){
            teamMemberList.forEach(p->p.setProjectCount(bizFitmentTeamVO.getProjectCount()));
            bizFitmentTeamVO.setTeamMemberList(teamMemberList);
        }
        return bizFitmentTeamVO;
    }

    @Override
    /**收藏的团队列表**/
    public List<BizFitmentTeamVO> getCollectTeamList(Long clientId){
        return bizFitmentTeamMapper.getCollectTeamList(clientId);
    }

}
