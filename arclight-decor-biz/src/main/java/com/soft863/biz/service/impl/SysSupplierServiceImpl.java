package com.soft863.biz.service.impl;

import com.soft863.biz.domain.SysSupplier;
import com.soft863.biz.mapper.SysSupplierMapper;
import com.soft863.biz.service.ISysSupplierService;
import com.soft863.common.core.domain.entity.SysRole;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.domain.vo.SysUserInfoVO;
import com.soft863.system.mapper.SysRoleMapper;
import com.soft863.system.service.ISysMessageService;
import com.soft863.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * 供应商Service业务层处理
 *
 * @author soft863
 * @date 2025-03-21
 */
@Service
public class SysSupplierServiceImpl implements ISysSupplierService
{
    @Autowired
    private SysSupplierMapper sysSupplierMapper;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private SysRoleMapper roleMapper;
    @Autowired
    private ISysMessageService messageService;
    /**
     * 查询供应商
     *
     * @param id 供应商主键
     * @return 供应商
     */
    @Override
    public SysSupplier selectSysSupplierById(Long id)
    {
        return sysSupplierMapper.selectSysSupplierById(id);
    }

    @Override
    public SysSupplier getSupplierByUserId(Long userId){
        return sysSupplierMapper.getSupplierByUserId(userId);
    }

    /**
     * 查询供应商列表
     *
     * @param sysSupplier 供应商
     * @return 供应商
     */
    @Override
    public List<SysSupplier> selectSysSupplierList(SysSupplier sysSupplier)
    {
        return sysSupplierMapper.selectSysSupplierList(sysSupplier);
    }

    /**
     * 新增供应商
     *
     * @param sysSupplier 供应商
     * @return 结果
     */
    @Override
    public int insertSysSupplier(SysSupplier sysSupplier)
    {
        /**供应商联系电话不能为空**/
        if(StringUtils.isNull(sysSupplier.getContactPhone())){
            return -1;
        }
        /**供应商电话号码是否已经存在**/
        SysSupplier supplier = new SysSupplier();
        String phone = sysSupplier.getContactPhone();
        supplier.setContactPhone(phone);
        List<SysSupplier> supplierList = sysSupplierMapper.selectSysSupplierList(supplier);
        if(supplierList.size() > 0){
            return -2;
        }
        EntityUtils.setCreate(sysSupplier);
        int res = sysSupplierMapper.insertSysSupplier(sysSupplier);
        if(res > 0){
            /**给供应商设置默认角色**/
            SysRole role = roleMapper.checkRoleKeyUnique("supplier");
            SysUser sysUser = new SysUser();
            Long[] roleIds = new Long[1];
            roleIds[0] = role.getRoleId();
            sysUser.setRoleIds(roleIds);
            sysUser.setUserName(phone);
            sysUser.setSupplierId(sysSupplier.getId());
            sysUser.setNickName(sysSupplier.getCompany());
            /**供应商登录默认密码**/
            String password = phone.substring(phone.length()-6);
            sysUser.setPassword(SecurityUtils.encryptPassword(password));
            /**用户类型**/
            sysUser.setUserType("01");
            sysUser.setPhonenumber(sysSupplier.getContactPhone());
            userService.insertUser(sysUser);
        }
        return res;
    }

    /**
     * 修改供应商
     *
     * @param sysSupplier 供应商
     * @return 结果
     */
    @Override
    public int updateSysSupplier(SysSupplier sysSupplier)
    {
        SysSupplier supplier = sysSupplierMapper.selectSysSupplierById(sysSupplier.getId());
        /**审核中的供应商不能二次修改**/
        if(supplier != null && supplier.getAuditStatus().equals("1")){
            return -1;
        }
        EntityUtils.setUpdate(sysSupplier);
        sysSupplier.setAuditStatus("1");
        int res = sysSupplierMapper.updateSysSupplier(sysSupplier);
        if(res > 0){
            /**提醒平台运营有待审核的供应商**/
            List<SysUserInfoVO> userList = userService.getWorkList("operate");
            if(userList.size() > 0){
                userList.stream().forEach(u ->{
                    SysMessage message = new SysMessage();
                    message.setSender(0L);
                    message.setTitle("供应商资质审核提醒");
                    message.setContent("您有个供应商修改了供应商资质，请及时审核！公司名称："+supplier.getCompany());
                    message.setType("6");
                    message.setProjectCode(supplier.getCompany());
                    message.setReceiverId(u.getUserId());
                    messageService.insertSysMessage(message);
                });
            }
        }
        return res;
    }

    @Override
    public int editEnable(SysSupplier sysSupplier){
        EntityUtils.setUpdate(sysSupplier);
        return sysSupplierMapper.updateSysSupplier(sysSupplier);
    }

    /**
     * 批量删除供应商
     *
     * @param ids 需要删除的供应商主键
     * @return 结果
     */
    @Override
    public int deleteSysSupplierByIds(Long[] ids)
    {
        return sysSupplierMapper.deleteSysSupplierByIds(ids);
    }

    /**
     * 删除供应商信息
     *
     * @param id 供应商主键
     * @return 结果
     */
    @Override
    public int deleteSysSupplierById(Long id)
    {
        return sysSupplierMapper.deleteSysSupplierById(id);
    }

    @Override
    public int auditSupplier(SysSupplier sysSupplier){
        EntityUtils.setUpdate(sysSupplier);
        return sysSupplierMapper.auditSupplier(sysSupplier);
    }

    /**
     * 根据手机号获取供应商信息
     * @param phoneNumber
     * @return
     */
    @Override
    public SysSupplier getSupplierByPhoneNumber(String phoneNumber) {
        SysSupplier supplier = new SysSupplier();
        supplier.setContactPhone(phoneNumber);
        List<SysSupplier> supplierList = sysSupplierMapper.selectSysSupplierList(supplier);
        if (CollectionUtils.isEmpty(supplierList)){
            throw new ServiceException("供应商不存在");
        }
        return supplierList.get(0);
    }
}
