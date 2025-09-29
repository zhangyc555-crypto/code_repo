package com.soft863.system.mapper;

import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.system.domain.response.ArchitectVO;
import com.soft863.system.domain.response.MajordomoVO;
import com.soft863.system.domain.vo.SysUserInfoVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户表 数据层
 *
 * @author sys
 */
public interface SysUserMapper
{
    /**
     * 根据条件分页查询用户列表
     *
     * @param sysUser 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUser> selectUserList(SysUser sysUser);

    /**
     * 根据条件分页查询已配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUser> selectAllocatedList(SysUser user);

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUser> selectUnallocatedList(SysUser user);

    /**
     * 通过用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象信息
     */
    public SysUser selectUserByUserName(String userName);

    /**
     * 通过用户ID查询用户
     *
     * @param userId 用户ID
     * @return 用户对象信息
     */
    public SysUser selectUserById(Long userId);

    public SysUser getClientInfo(Long clientId);

    public SysUser getClientInfoBuPhone(String phone);

    public SysUser selectUserByUserId(Long userId);
    public List<SysUser> selectUserByUserIdList(@Param("userIdList") List<Long> userIdList);

    /**
     * 新增用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    public int insertUser(SysUser user);

    /**
     * 修改用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    public int updateUser(SysUser user);

    /**
     * 修改用户头像
     *
     * @param userName 用户名
     * @param avatar 头像地址
     * @return 结果
     */
    public int updateUserAvatar(@Param("userName") String userName, @Param("avatar") String avatar);

    /**
     * 重置用户密码
     *
     * @param userName 用户名
     * @param password 密码
     * @return 结果
     */
    public int resetUserPwd(@Param("userName") String userName, @Param("password") String password);

    /**
     * 通过用户ID删除用户
     *
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteUserById(Long userId);

    /**
     * 批量删除用户信息
     *
     * @param userIds 需要删除的用户ID
     * @return 结果
     */
    public int deleteUserByIds(Long[] userIds);

    /**
     * 校验用户名称是否唯一
     *
     * @param userName 用户名称
     * @return 结果
     */
    public SysUser checkUserNameUnique(String userName);

    /**
     * 校验手机号码是否唯一
     *
     * @param phonenumber 手机号码
     * @return 结果
     */
    public SysUser checkPhoneUnique(String phonenumber);

    /**
     * 校验email是否唯一
     *
     * @param email 用户邮箱
     * @return 结果
     */
    public SysUser checkEmailUnique(String email);

    public int updatePwd(@Param("phone") String phone, @Param("password") String password);

    List<SysUser> selectUserListByRoleName(@Param("roleKey") String roleKey,@Param("user") SysUser user);

    List<SysUser> selectLeaderListByRoleName(@Param("roleKey") String roleKey,@Param("user") SysUser user);

    List<SysUser> selectWorkerListByRoleName(@Param("roleKey") String roleKey,@Param("user") SysUser user);

    List<SysUser> getWorkerList(@Param("roleKey") String roleKey,@Param("user") SysUser user);

    List<ArchitectVO> selectArchitectListByRoleName(@Param("roleKey") String roleKey, @Param("clientId") Long clientId, String fitmentStyle);

    /**根据用户真实姓名和角色获取用户信息**/
    SysUser getUserByRoleKey(@Param("roleKey") String roleKey,@Param("nickName") String nickName);

    SysUser getUserByRoleKeyUserName(@Param("roleKey") String roleKey,@Param("userName") String userName);

    ArchitectVO architectInfo(@Param("userId") Long userId,@Param("clientId")Long clientId);

    MajordomoVO majordomoInfo(@Param("userId") Long userId,@Param("clientId")Long clientId);

    List<SysUser> getClientUserByRoleKey(@Param("roleKey") String roleKey,@Param("clientId") Long clientId);

    public SysUser getUserByOpenId(String openId);

    public List<SysUserInfoVO> getWorkList(@Param("roleKey") String roleKey);

    /**收藏的管家列表**/
    List<SysUser> getCollectMajordomoList(@Param("clientId") Long clientId,@Param("type") String type);

    int incrementProjectCount(@Param("userIdList") List<Long> userIdList);

    List<String> selectArchitectCollectAvatarList(@Param("architectUserId") Long architectUserId);
}
