package com.soft863.wx.service.impl;

import com.soft863.biz.mapper.BizProjectInfoMapper;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.mapper.SysUserMapper;
import com.soft863.wx.domain.WxWorkAlbum;
import com.soft863.wx.domain.vo.WxWorkAlbumVO;
import com.soft863.wx.mapper.WxWorkAlbumMapper;
import com.soft863.wx.service.IWxWorkAlbumService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 工作相册Service业务层处理
 *
 * @author soft863
 * @date 2025-04-08
 */
@Service
public class WxWorkAlbumServiceImpl implements IWxWorkAlbumService {
    @Resource
    private WxWorkAlbumMapper wxWorkAlbumMapper;
    @Resource
    private SysUserMapper userMapper;
    @Resource
    private BizProjectInfoMapper projectInfoMapper;

    /**
     * 查询工作相册
     *
     * @param id 工作相册主键
     * @return 工作相册
     */
    @Override
    public WxWorkAlbum selectWxWorkAlbumById(Long id) {
        return wxWorkAlbumMapper.selectWxWorkAlbumById(id);
    }

    /**
     * 查询工作相册列表
     *
     * @param wxWorkAlbum 工作相册
     * @return 工作相册
     */
    @Override
    public List<WxWorkAlbum> selectWxWorkAlbumList(WxWorkAlbum wxWorkAlbum) {
        return wxWorkAlbumMapper.selectWxWorkAlbumList(wxWorkAlbum);
    }

    /**
     * 新增工作相册
     *
     * @param wxWorkAlbum 工作相册
     * @return 结果
     */
    @Override
    public int insertWxWorkAlbum(WxWorkAlbum wxWorkAlbum) {
        wxWorkAlbum.setUserId(SecurityUtils.getUserId());
        EntityUtils.setCreate(wxWorkAlbum);
        return wxWorkAlbumMapper.insertWxWorkAlbum(wxWorkAlbum);
    }

    /**
     * 修改工作相册
     *
     * @param wxWorkAlbum 工作相册
     * @return 结果
     */
    @Override
    public int updateWxWorkAlbum(WxWorkAlbum wxWorkAlbum) {
        wxWorkAlbum.setUpdateTime(DateUtils.getNowDate());
        return wxWorkAlbumMapper.updateWxWorkAlbum(wxWorkAlbum);
    }

    /**
     * 批量删除工作相册
     *
     * @param ids 需要删除的工作相册主键
     * @return 结果
     */
    @Override
    public int deleteWxWorkAlbumByIds(Long[] ids) {
        return wxWorkAlbumMapper.deleteWxWorkAlbumByIds(ids);
    }

    /**
     * 删除工作相册信息
     *
     * @param id 工作相册主键
     * @return 结果
     */
    @Override
    public int deleteWxWorkAlbumById(Long id) {
        return wxWorkAlbumMapper.deleteWxWorkAlbumById(id);
    }

    @Override
    public int deleteAlbumById(Long userId){
        return wxWorkAlbumMapper.deleteAlbumById(userId);
    }

    @Override
    public WxWorkAlbumVO getAlbumList(Long userId) {
        WxWorkAlbumVO wxWorkAlbumVO = new WxWorkAlbumVO();
        SysUser user = userMapper.selectUserById(userId);
        if (user != null) {
            wxWorkAlbumVO.setUserId(userId);
            wxWorkAlbumVO.setNickName(user.getNickName());
            wxWorkAlbumVO.setWorkingYear(user.getWorkingYear());
            wxWorkAlbumVO.setAvatar(user.getAvatar());
            wxWorkAlbumVO.setServiceNum(projectInfoMapper.getTeamServiceNum(userId));
            wxWorkAlbumVO.setUrlList(wxWorkAlbumMapper.getAlbumList(userId));
        }
        return wxWorkAlbumVO;
    }
}
