package com.soft863.biz.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.soft863.biz.domain.BizAuxiliaryMaterial;
import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.domain.SysSupplier;
import com.soft863.biz.domain.project.BizProjectOfferDetail;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.IBizProjectOfferDetailService;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.mapper.SysDictDataMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 项目管理_详细报价Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizProjectOfferDetailServiceImpl implements IBizProjectOfferDetailService
{
    @Autowired
    private BizProjectOfferDetailMapper bizProjectOfferDetailMapper;
    @Autowired
    private IBizProjectOfferDetailService bizProjectOfferDetailService;
    @Autowired
    private SysDictDataMapper dictDataMapper;
    @Autowired
    private SysSupplierMapper supplierMapper;
    @Autowired
    private BizProductMapper bizProductMapper;
    @Autowired
    private BizAuxiliaryMaterialMapper bizAuxiliaryMaterialMapper;

    /**
     * 查询项目管理_详细报价
     *
     * @param id 项目管理_详细报价主键
     * @return 项目管理_详细报价
     */
    @Override
    public BizProjectOfferDetail selectBizProjectOfferDetailById(Long id)
    {
        return bizProjectOfferDetailMapper.selectBizProjectOfferDetailById(id);
    }

    /**
     * 查询项目管理_详细报价列表
     *
     * @param bizProjectOfferDetail 项目管理_详细报价
     * @return 项目管理_详细报价
     */
    @Override
    public List<BizProjectOfferDetail> selectBizProjectOfferDetailList(BizProjectOfferDetail bizProjectOfferDetail)
    {
        return bizProjectOfferDetailMapper.selectBizProjectOfferDetailList(bizProjectOfferDetail);
    }

    /**
     * 新增项目管理_详细报价
     *
     * @param bizProjectOfferDetail 项目管理_详细报价
     * @return 结果
     */
    @Override
    public int insertBizProjectOfferDetail(BizProjectOfferDetail bizProjectOfferDetail)
    {
        EntityUtils.setCreate(bizProjectOfferDetail);
        return bizProjectOfferDetailMapper.insertBizProjectOfferDetail(bizProjectOfferDetail);
    }

    /**
     * 修改项目管理_详细报价
     *
     * @param bizProjectOfferDetail 项目管理_详细报价
     * @return 结果
     */
    @Override
    public int updateBizProjectOfferDetail(BizProjectOfferDetail bizProjectOfferDetail)
    {
        EntityUtils.setUpdate(bizProjectOfferDetail);
        return bizProjectOfferDetailMapper.updateBizProjectOfferDetail(bizProjectOfferDetail);
    }

    /**
     * 批量删除项目管理_详细报价
     *
     * @param ids 需要删除的项目管理_详细报价主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectOfferDetailByIds(Long[] ids)
    {
        return bizProjectOfferDetailMapper.deleteBizProjectOfferDetailByIds(ids);
    }

    /**
     * 删除项目管理_详细报价信息
     *
     * @param id 项目管理_详细报价主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectOfferDetailById(Long id)
    {
        return bizProjectOfferDetailMapper.deleteBizProjectOfferDetailById(id);
    }

    @Override
    public int deleteOfferDetailByProjectCode(String projectCode)
    {
        return bizProjectOfferDetailMapper.deleteOfferDetailByProjectCode(projectCode);
    }

    /**
     * 导入详细报价
     * @param offerDetailList
     * @return
     */
    @Override
    @Transactional
    public String importDataByImport(List<BizProjectOfferDetail> offerDetailList,String projectCode){
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        if (StringUtils.isNull(offerDetailList) || offerDetailList.size() == 0)
        {
            throw new RuntimeException("导入数据不能为空！");
        }
        /**数据验证**/
        List<BizProjectOfferDetail> userListImport = checkDataImport(offerDetailList);
        for (BizProjectOfferDetail offerDetail : userListImport) {
            if (StringUtils.isNotEmpty(offerDetail.getMsg())){
                failureNum++;
                String msg = null;
                if (StringUtils.isNotEmpty(offerDetail.getMaterials())) {
                    msg = "<br/>" + failureNum + "、材料： " + offerDetail.getMaterials() + " 导入失败：" + offerDetail.getMsg();
                }
                failureMsg.append(msg);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！");
            return failureMsg.toString();
        } else {
            bizProjectOfferDetailService.deleteOfferDetailByProjectCode(projectCode);
            for (BizProjectOfferDetail offerDetail : userListImport) {
                if (StringUtils.isEmpty(offerDetail.getMsg())){
                    successNum++;
                    EntityUtils.setCreate(offerDetail);
                    offerDetail.setProjectCode(projectCode);
                    bizProjectOfferDetailMapper.insertBizProjectOfferDetail(offerDetail);
                }
            }
            successMsg.insert(0, "恭喜您，数据已全部导入成功，共" + successNum + "条！");
            return successMsg.toString();
        }
    }

    /***
     * 数据验证
     * @param offerDetailList
     * @return
     */
    private List<BizProjectOfferDetail> checkDataImport(List<BizProjectOfferDetail> offerDetailList) {
        String item = null;
        List<BizProjectOfferDetail> detailListImport = new ArrayList<>();
        for (BizProjectOfferDetail offerDetail : offerDetailList) {
            /**获取类目**/
            if(StringUtils.isNotEmpty(offerDetail.getItem()) && !offerDetail.getItem().contains("小计") && !offerDetail.getItem().contains("合计")){
                item = offerDetail.getItem();
                /**根据类目名称获取类目id**/
                String dictValue = dictDataMapper.selectDictValue("offer_item",item);
                if(dictValue != null){
                    item = dictValue;
                }else {
                    offerDetail.setMsg("类目不存在，请检查之后再导入！");
                }
            }
            if(offerDetail.getItem().contains("小计") || offerDetail.getItem().contains("合计")){
                item = null;
            }
            /**设置类目**/
            if(item != null){
                offerDetail.setItem(item);
                if(StringUtils.isNotEmpty(offerDetail.getIsMain())){
                    /**根据属性名称获取属性code**/
                    String dictValue = dictDataMapper.selectDictValue("argument_type",offerDetail.getIsMain());
                    if(dictValue != null){
                        offerDetail.setIsMain(dictValue);
                        /**根据供应商名称查询id**/
                        if(StringUtils.isNotEmpty(offerDetail.getSupplierName())){
                            SysSupplier supplier = supplierMapper.getSupplier(offerDetail.getSupplierName(),null);
                            if(supplier != null){
                                /**判断供应商和对应的材料是否匹配**/
                                if(dictValue.equals("0")){
                                    /**辅材**/
                                    BizAuxiliaryMaterial auxiliaryMaterial = bizAuxiliaryMaterialMapper.getAuxiliaryInfo(supplier.getId(),offerDetail.getMaterials());
                                    if(auxiliaryMaterial == null){
                                        offerDetail.setMsg("供应商对应的材料不存在，请检查之后再导入！");
                                    }
                                }if(dictValue.equals("1")){
                                    /**主材**/
                                    BizProduct product = bizProductMapper.getProductInfo(supplier.getId(),offerDetail.getMaterials());
                                    if(product == null){
                                        offerDetail.setMsg("供应商对应的材料不存在，请检查之后再导入！");
                                    }
                                }
                                offerDetail.setSupplierId(supplier.getId());
                            }else {
                                offerDetail.setMsg("供应商不存在，请检查之后再导入！");
                            }
                        }
                    }else {
                        offerDetail.setMsg("属性不存在，请检查之后再导入！");
                    }
                }else {
                    offerDetail.setMsg("属性不能为空，请检查之后再导入！");
                }
                detailListImport.add(offerDetail);
            }
        }
        return detailListImport;
    }

    @Override
    /**项目报价总计**/
    public Double getTotalNum(String projectCode){
        return bizProjectOfferDetailMapper.getTotalNum(projectCode);
    }

    @Override
    public List<BizProjectOfferDetail> getOfferDetailList(String projectCode){
        return bizProjectOfferDetailMapper.getOfferDetailList(projectCode);
    }

}
