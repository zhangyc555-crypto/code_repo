package com.soft863.wx.service;

import com.soft863.wx.domain.WxWorkAlbum;
import com.soft863.wx.domain.vo.WxWorkAlbumVO;

import java.util.List;

/**
 * 工作相册Service接口
 * 
 * @author soft863
 * @date 2025-04-08
 */
public interface IWxWorkAlbumService 
{
    /**
     * 查询工作相册
     * 
     * @param id 工作相册主键
     * @return 工作相册
     */
    public WxWorkAlbum selectWxWorkAlbumById(Long id);

    /**
     * 查询工作相册列表
     * 
     * @param wxWorkAlbum 工作相册
     * @return 工作相册集合
     */
    public List<WxWorkAlbum> selectWxWorkAlbumList(WxWorkAlbum wxWorkAlbum);

    /**
     * 新增工作相册
     * 
     * @param wxWorkAlbum 工作相册
     * @return 结果
     */
    public int insertWxWorkAlbum(WxWorkAlbum wxWorkAlbum);

    /**
     * 修改工作相册
     * 
     * @param wxWorkAlbum 工作相册
     * @return 结果
     */
    public int updateWxWorkAlbum(WxWorkAlbum wxWorkAlbum);

    /**
     * 批量删除工作相册
     * 
     * @param ids 需要删除的工作相册主键集合
     * @return 结果
     */
    public int deleteWxWorkAlbumByIds(Long[] ids);

    /**
     * 删除工作相册信息
     * 
     * @param id 工作相册主键
     * @return 结果
     */
    public int deleteWxWorkAlbumById(Long id);

    public WxWorkAlbumVO getAlbumList(Long userId);

    public int deleteAlbumById(Long userId);
}
