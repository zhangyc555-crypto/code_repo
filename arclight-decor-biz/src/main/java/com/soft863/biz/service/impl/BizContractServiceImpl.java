package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizContract;
import com.soft863.biz.domain.BizContractFile;
import com.soft863.biz.domain.response.BizContractVO;
import com.soft863.biz.mapper.BizContractFileMapper;
import com.soft863.biz.mapper.BizContractMapper;
import com.soft863.biz.service.IBizContractService;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 平台-合同管理Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-24
 */
@Service
public class BizContractServiceImpl implements IBizContractService {
    @Resource
    private BizContractMapper bizContractMapper;
    @Resource
    private BizContractFileMapper bizContractFileMapper;

    /**
     * 查询平台-合同管理
     *
     * @param id 平台-合同管理主键
     * @return 平台-合同管理
     */
    @Override
    public BizContractVO selectBizContractById(Long id) {
        return bizContractMapper.selectBizContractDetail(id);
    }

    /**
     * 查询平台-合同管理列表
     *
     * @param bizContract 平台-合同管理
     * @return 平台-合同管理
     */
    @Override
    public List<BizContractVO> selectBizContractList(BizContract bizContract) {
        //获取合同列表
        List<BizContractVO> list = bizContractMapper.selectBizContractList(bizContract);
        //获取合同附件
        return getContractFile(list);
    }

    /**
     * 获取合同附件
     * @param list
     * @return
     */
    private List<BizContractVO> getContractFile(List<BizContractVO> list) {
        if (CollectionUtils.isEmpty(list)) {
            return list;
        }
        List<BizContractFile> bizContractFileList = bizContractFileMapper.selectBizContractFileByContractIdList(list.stream().map(BizContractVO::getId).collect(Collectors.toList()));
        if (!CollectionUtils.isEmpty(bizContractFileList)) {
            Map<Long, List<BizContractFile>> map = bizContractFileList.stream().collect(Collectors.groupingBy(BizContractFile::getContractId));
            list.forEach(item -> {
                List<BizContractFile> bizContractFileList1 = map.get(item.getId());
                if (!CollectionUtils.isEmpty(bizContractFileList1)) {
                    item.setBizContractFileList(bizContractFileList1);
                }
            });
        }
        return list;
    }

    /**
     * 新增平台-合同管理
     *
     * @param bizContract 平台-合同管理
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizContract(BizContract bizContract) {
        //校验重复
        verifyRepeat(bizContract);
        //保存合同信息
        EntityUtils.setCreate(bizContract);
        int result = bizContractMapper.insertBizContract(bizContract);
        if (result > 0) {
            //保存合同附件信息
            saveContractFileList(bizContract);
        }
        return result;
    }

    /**
     * 校验重复
     *
     * @param bizContract
     */
    private void verifyRepeat(BizContract bizContract) {
        List<BizContract> bizContractList = bizContractMapper.getBizContractList(bizContract);
        if (CollectionUtils.isEmpty(bizContractList)) {
            return;
        }
        throw new ServiceException("合同编号已存在");
    }

    /**
     * 保存合同附件信息
     *
     * @param bizContract
     */
    private void saveContractFileList(BizContract bizContract) {
        List<BizContractFile> bizContractFileList = bizContract.getBizContractFileList();
        for (BizContractFile bizContractFile : bizContractFileList) {
            bizContractFile.setContractId(bizContract.getId());
            EntityUtils.setCreate(bizContractFile);
            bizContractFileMapper.insertBizContractFile(bizContractFile);
        }
    }

    /**
     * 修改平台-合同管理
     *
     * @param bizContract 平台-合同管理
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizContract(BizContract bizContract) {
        //校验重复
        verifyRepeat(bizContract);
        //编辑合同
        EntityUtils.setUpdate(bizContract);
        int result = bizContractMapper.updateBizContract(bizContract);
        if (result > 0) {
            //编辑合同附件
            bizContractFileMapper.deleteBizContractFileByContractId(bizContract.getId());
            saveContractFileList(bizContract);
        }
        return result;
    }

    /**
     * 批量删除平台-合同管理
     *
     * @param ids 需要删除的平台-合同管理主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizContractByIds(Long[] ids) {
        //删除合同
        int result = bizContractMapper.deleteBizContractByIds(ids);
        if (result>0){
            //删除合同附件
            bizContractFileMapper.deleteBizContractFileByContractIdList(ids);
        }
        return result;
    }

    /**
     * 删除平台-合同管理信息
     *
     * @param id 平台-合同管理主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizContractById(Long id) {
        return bizContractMapper.deleteBizContractById(id);
    }

    /**
     * 根据客户id获取合同列表
     * @return
     */
    @Override
    public List<BizContractVO> getListByClientId(BizContract bizContract) {
        List<BizContractVO> list = bizContractMapper.getListByClientId(bizContract);
        //获取合同附件
        return getContractFile(list);
    }

    /**
     * 设置合同表的项目id
     * @param projectId
     * @param contractId
     */
    @Override
    public void updateProjectId(Long projectId, String contractId) {
        if(StringUtils.isNotNull(contractId)){
            bizContractMapper.updateProjectId(projectId, Arrays.stream(contractId.split(",")).mapToLong(Long::parseLong).boxed().collect(Collectors.toList()));
        }else {
            throw new RuntimeException("合同编号不能为空！");
        }
    }

    /**
     * 删除合同表的项目id
     * @param projectIdList
     */
    @Override
    public void deleteProjectId(List<Long> projectIdList) {
        bizContractMapper.deleteProjectId(projectIdList);
    }
}
