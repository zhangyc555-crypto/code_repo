package com.soft863.biz.service.impl;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.soft863.biz.domain.WxClientAddress;
import com.soft863.biz.mapper.WxClientAddressMapper;
import com.soft863.biz.service.IWxClientAddressService;
import com.soft863.common.constant.Constants;
import com.soft863.common.enums.AddressDefaultEnum;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.http.HttpUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysRegion;
import com.soft863.system.mapper.SysRegionMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 客户地址Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-07
 */
@Service
public class WxClientAddressServiceImpl implements IWxClientAddressService {
    @Resource
    private WxClientAddressMapper wxClientAddressMapper;

    @Resource
    private SysRegionMapper sysRegionMapper;

    @Value("${region.url:}")
    private String regionUrl;

    @Value("${region.key:}")
    private String regionKey;

    /**
     * 查询客户地址
     *
     * @param id 客户地址主键
     * @return 客户地址
     */
    @Override
    public WxClientAddress selectWxClientAddressById(Long id) {
        return wxClientAddressMapper.selectWxClientAddressById(id);
    }

    /**
     * 查询客户地址列表
     *
     * @param wxClientAddress 客户地址
     * @return 客户地址
     */
    @Override
    public List<WxClientAddress> selectWxClientAddressList(WxClientAddress wxClientAddress) {
        //客户只能看自己的
        wxClientAddress.setClientId(SecurityUtils.getLoginUser().getClientId());
        return wxClientAddressMapper.selectWxClientAddressList(wxClientAddress);
    }

    /**
     * 新增客户地址
     *
     * @param wxClientAddress 客户地址
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertWxClientAddress(WxClientAddress wxClientAddress) {
        wxClientAddress.setClientId(SecurityUtils.getLoginUser().getClientId());
        //地址设为默认,则取消客户其他地址的默认
        if (AddressDefaultEnum.DEFAULT.getCode().equals(wxClientAddress.getDefaultFlag())){
            WxClientAddress updateParam=new WxClientAddress();
            updateParam.setDefaultFlag(AddressDefaultEnum.NOT_DEFAULT.getCode());
            updateParam.setClientId(wxClientAddress.getClientId());
            wxClientAddressMapper.updateByClientId(updateParam);
        }
        EntityUtils.setCreate(wxClientAddress);
        return wxClientAddressMapper.insertWxClientAddress(wxClientAddress);
    }

    /**
     * 修改客户地址
     *
     * @param wxClientAddress 客户地址
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateWxClientAddress(WxClientAddress wxClientAddress) {
        WxClientAddress oldAddress = wxClientAddressMapper.selectWxClientAddressById(wxClientAddress.getId());
        //地址设为默认,则取消客户其他地址的默认
        if (AddressDefaultEnum.NOT_DEFAULT.getCode().equals(oldAddress.getDefaultFlag())&&AddressDefaultEnum.DEFAULT.getCode().equals(wxClientAddress.getDefaultFlag())){
            WxClientAddress updateParam=new WxClientAddress();
            updateParam.setDefaultFlag(AddressDefaultEnum.NOT_DEFAULT.getCode());
            updateParam.setClientId(oldAddress.getClientId());
            wxClientAddressMapper.updateByClientId(updateParam);
        }
        EntityUtils.setUpdate(wxClientAddress);
        return wxClientAddressMapper.updateWxClientAddress(wxClientAddress);
    }

    /**
     * 批量删除客户地址
     *
     * @param ids 需要删除的客户地址主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteWxClientAddressByIds(Long[] ids) {
        return wxClientAddressMapper.deleteWxClientAddressByIds(ids);
    }

    /**
     * 删除客户地址信息
     *
     * @param id 客户地址主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteWxClientAddressById(Long id) {
        return wxClientAddressMapper.deleteWxClientAddressById(id);
    }

    /**
     * 获取地区
     * @param regionCode
     * @return
     */
    @Override
    public List<SysRegion> getRegionList(String regionCode) {
        if (StringUtils.isBlank(regionCode)){
            return getAllRegion();
        }
        return sysRegionMapper.getListByParentCode(regionCode);
    }


    private JSONArray getAllRegionList() {
        String result = HttpUtils.sendGet(regionUrl, "key=" + regionKey + "&keywords=" + StringUtils.EMPTY + "&subdistrict="+String.valueOf(Constants.NUM_THREE));
        return JSONObject.parseObject(result).getJSONArray("districts").getJSONObject(0).getJSONArray("districts");
    }

    /**
     * 地区初始化
     */
    @Override
//    @PostConstruct
    public void initRegion() {
        JSONArray regionList = getAllRegionList();
        List<SysRegion> sysRegionList = new ArrayList<>();
        addRegion(StringUtils.EMPTY,regionList,sysRegionList);
        for (SysRegion sysRegion : sysRegionList) {
            sysRegionMapper.insertSysRegion(sysRegion);
        }
    }


    private void addRegion(String parentCode,JSONArray regionList,List<SysRegion> sysRegionList){
        for (Object o : regionList) {
            JSONObject jsonObject = JSONObject.from(o);
            if (!"province".equals(jsonObject.getString("level"))
                    &&!"city".equals(jsonObject.getString("level"))
                    &&!"district".equals(jsonObject.getString("level"))
            ){
                continue;
            }
            SysRegion region=new SysRegion();
            region.setAdcode(jsonObject.getString("adcode"));
            region.setName(jsonObject.getString("name"));
            region.setCenter(jsonObject.getString("center"));
            region.setLevel(jsonObject.getString("level"));
            region.setParentCode(StringUtils.isBlank(parentCode)?"-1":parentCode);
            region.setDelFlag(StringUtils.isBlank(parentCode)?"-1":parentCode);
            sysRegionList.add(region);
            if (jsonObject.containsKey("districts")){
                addRegion(region.getAdcode(),jsonObject.getJSONArray("districts"),sysRegionList);
            }
        }
    }

    /**
     * 客户获取地址
     * 取默认地址,没有默认地址,获取最新的地址
     * @return
     */
    @Override
    public WxClientAddress getMyAddress() {
        Long clientId = SecurityUtils.getLoginUser().getClientId();
        return getDefaultAddress(clientId);
    }

    /**
     * 获取客户默认地址(没有默认地址获取最新的地址)
     * @param clientId
     * @return
     */
    @Override
    public WxClientAddress getDefaultAddress(Long clientId) {
        WxClientAddress defaultAddress= wxClientAddressMapper.getDefaultAddress(clientId);
        return defaultAddress==null? wxClientAddressMapper.getLatestAddress(clientId):defaultAddress;
    }

    /**
     * 获取全部地区
     * @return
     */
    @Override
    public List<SysRegion> getAllRegion() {
        List<SysRegion> regionList = sysRegionMapper.selectAll();
        if (CollectionUtils.isEmpty(regionList)){
            return regionList;
        }
        return list2tree(regionList);
    }

    private List<SysRegion> list2tree(List<SysRegion> regionList) {
        List<SysRegion> returnList =new ArrayList<>();
        Map<String, SysRegion> regionMap = regionList.stream().collect(Collectors.toMap(SysRegion::getAdcode, p -> p));
        for (SysRegion region : regionList) {
            if ("100000".equals(region.getParentCode())){
                returnList.add(region);
            }
            if (regionMap.containsKey(region.getParentCode())){
                regionMap.get(region.getParentCode()).getDistricts().add(regionMap.get(region.getAdcode()));
            }
        }
        return returnList;
    }
}
