package com.soft863.biz.service.impl;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.alibaba.fastjson2.JSON;
import com.soft863.biz.domain.BizAuxiliaryMaterial;
import com.soft863.biz.domain.BizContractFile;
import com.soft863.biz.domain.BizOrderProduct;
import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.project.BizProjectOfferDetail;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.vo.BizBuildScheduleVO;
import com.soft863.biz.domain.vo.BizProjectInfoVO;
import com.soft863.biz.domain.vo.BizProjectOfferVO;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.*;
import com.soft863.common.constant.Constants;
import com.soft863.common.constant.HttpStatus;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.page.PageDomain;
import com.soft863.common.core.page.TableDataInfo;
import com.soft863.common.core.page.TableSupport;
import com.soft863.common.enums.*;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.bean.BeanUtils;
import com.soft863.common.utils.poi.ExcelUtil;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.service.IPush;
import com.soft863.system.service.ISysMessageService;
import com.soft863.system.service.ISysUserService;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.http.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 项目管理Service业务层处理
 *
 * @author soft863
 * @date 2025-03-28
 */
@Service
public class BizProjectInfoServiceImpl implements IBizProjectInfoService
{
    public static final Logger logger = LoggerFactory.getLogger(BizProjectInfoServiceImpl.class);

    @Resource
    private BizProjectInfoMapper bizProjectInfoMapper;

    @Resource
    private BizProjectPlaneMapper bizProjectPlaneMapper;

    @Resource
    private BizProjectBuildMapper bizProjectBuildMapper;

    @Resource
    private BizProjectEffectMapper bizProjectEffectMapper;

    @Resource
    private BizProjectBuildHandbookMapper bizProjectBuildHandbookMapper;

    @Resource
    private BizContractFileMapper bizContractFileMapper;

    @Resource
    private IBizContractService bizContractService;

    @Resource
    private BizProjectScheduleMapper bizProjectScheduleMapper;

    @Resource
    private BizAuxiliaryMaterialMapper bizAuxiliaryMaterialMapper;
    @Resource
    private BizProductMapper bizProductMapper;

    @Autowired
    private IBizProjectOfferDetailService bizProjectOfferDetailService;

    @Autowired
    private IBizProjectScheduleService bizProjectScheduleService;
    @Autowired
    private IBizOrderService bizOrderService;
    @Autowired
    private ISysMessageService messageService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private IPush push;

    @Value("${minio.endpoint}")
    private String minioPoint;

    @Value("${minio.accessKey}")
    private String accessKey;

    @Value("${minio.secretKey}")
    private String secretKey;

    @Value("${minio.bucketName}")
    private String bucketName;

    /**
     * 查询项目管理
     *
     * @param id 项目管理主键
     * @return 项目管理
     */
    @Override
    public BizProjectInfo selectBizProjectInfoById(Long id)
    {
        BizProjectInfo projectInfo = bizProjectInfoMapper.selectBizProjectInfoById(id);
        if(projectInfo != null){
            /**获取项目平面图**/
            projectInfo.setPlaneList(bizProjectPlaneMapper.getPlaneListByCode(projectInfo.getProjectCode()));
            /**获取项目施工图**/
            projectInfo.setBuildList(bizProjectBuildMapper.getBuildListByCode(projectInfo.getProjectCode()));
            /**获取项目效果图**/
            projectInfo.setEffectList(bizProjectEffectMapper.getEffectListByCode(projectInfo.getProjectCode()));
            /**获取项目签订的合同信息**/
            if(StringUtils.isNotNull(projectInfo.getContractId())){
                List<BizContractFile> fileList = new ArrayList<>();
                String[] contract = projectInfo.getContractId().split(",");
                for (String contractId : contract) {
                    BizContractFile contractFile = new BizContractFile();
                    contractFile.setContractId(Long.parseLong(contractId));
                    fileList.addAll(bizContractFileMapper.selectBizContractFileList(contractFile));
                }
                projectInfo.setContractList(fileList);
            }
            /**获取施工手册**/
            projectInfo.setHandbookList(bizProjectBuildHandbookMapper.getHandbookListByCode(projectInfo.getProjectCode()));
            /**装修材料**/
            //projectInfo.setOfferDetailList(bizProjectOfferDetailMapper.getOfferListByCode(projectInfo.getProjectCode()));
            projectInfo.setProjectOfferVO(bizProjectInfoMapper.getProjectByButler(id));
            /**施工排期**/
            projectInfo.setScheduleList(bizProjectScheduleMapper.getScheduleListByCode(projectInfo.getProjectCode()));
            /**排期开始时间、排期结束时间**/
            BizBuildScheduleVO scheduleVO = bizProjectScheduleMapper.getBuildDateByItem(null,projectInfo.getProjectCode());
            if(scheduleVO != null){
                projectInfo.setScheduleStartDate(scheduleVO.getStartDate());
                projectInfo.setScheduleEndDate(scheduleVO.getEndDate());
            }
        }
        return projectInfo;
    }

    /**
     * 查询项目管理列表
     *
     * @param bizProjectInfo 项目管理
     * @return 项目管理
     */
    @Override
    public List<BizProjectInfo> selectBizProjectInfoList(BizProjectInfo bizProjectInfo)
    {
        return bizProjectInfoMapper.selectBizProjectInfoList(bizProjectInfo);
    }

    /**
     * 新增项目管理
     *
     * @param bizProjectInfo 项目管理
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String insertBizProjectInfo(BizProjectInfo bizProjectInfo) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        String projectCode = "DP";
        String codeStr = "00001";
        /**查询项目是否已经创建**/
        BizProjectInfo projectInfo = bizProjectInfoMapper.findOneProjectInfo(dateStr);
        if(projectInfo == null){
            /**设置项目编号**/
            projectCode = projectCode+dateStr.substring(2)+codeStr;
        }else {
            codeStr = projectInfo.getProjectCode().substring(8);
            /**设置项目编号**/
            projectCode = projectCode+dateStr.substring(2)+incrementStringNumber(codeStr);
        }
        bizProjectInfo.setProjectCode(projectCode);
        EntityUtils.setCreate(bizProjectInfo);
        /**详细报价数据导入**/
        if(StringUtils.isNotNull(bizProjectInfo.getDetailOfferFile())){
            MultipartFile multipartFile = convertUrlToMultipartFile(bizProjectInfo.getDetailOfferFile());
            ExcelUtil<BizProjectOfferDetail> offerDetailExcelUtil = new ExcelUtil<>(BizProjectOfferDetail.class);
            List<BizProjectOfferDetail> offerDetailList = offerDetailExcelUtil.importExcel(multipartFile.getInputStream(),1);
            String msg = bizProjectOfferDetailService.importDataByImport(offerDetailList,projectCode);
            if(msg.contains("抱歉")){
                return msg;
            }
            /**导入报价之后,计算总费用保存至项目管理**/
            bizProjectInfo.setExpense(bizProjectOfferDetailService.getTotalNum(projectCode));
        }
        /**施工排期数据导入**/
        if(StringUtils.isNotNull(bizProjectInfo.getBuildScheduleFile())){
            MultipartFile multipartFile = convertUrlToMultipartFile(bizProjectInfo.getBuildScheduleFile());
            ExcelUtil<BizProjectSchedule> scheduleExcelUtil = new ExcelUtil<>(BizProjectSchedule.class);
            List<BizProjectSchedule> scheduleList = scheduleExcelUtil.importExcel(multipartFile.getInputStream(),1);
            String msg = bizProjectScheduleService.importDataByImport(scheduleList,projectCode);
            if(msg.contains("抱歉")){
                return msg;
            }
        }
        int res = bizProjectInfoMapper.insertBizProjectInfo(bizProjectInfo);
        if(res > 0){
            String finalProjectCode = projectCode;
            /**保存平面图**/
            if(StringUtils.isNotNull(bizProjectInfo.getPlaneList())){
                bizProjectInfo.getPlaneList().stream().forEach(plane ->{
                    plane.setProjectCode(finalProjectCode);
                    EntityUtils.setCreate(plane);
                    bizProjectPlaneMapper.insertBizProjectPlane(plane);
                });
            }
            /**保存施工图**/
            if(StringUtils.isNotNull(bizProjectInfo.getBuildList())){
                bizProjectInfo.getBuildList().stream().forEach(build ->{
                    build.setProjectCode(finalProjectCode);
                    EntityUtils.setCreate(build);
                    bizProjectBuildMapper.insertBizProjectBuild(build);
                });
            }
            /**保存效果图**/
            if(StringUtils.isNotNull(bizProjectInfo.getEffectList())){
                bizProjectInfo.getEffectList().stream().forEach(effect ->{
                    effect.setProjectCode(finalProjectCode);
                    EntityUtils.setCreate(effect);
                    bizProjectEffectMapper.insertBizProjectEffect(effect);
                });
            }

            /**保存施工手册**/
            if(StringUtils.isNotNull(bizProjectInfo.getHandbookList())){
                bizProjectInfo.getHandbookList().stream().forEach(handbook ->{
                    handbook.setProjectCode(finalProjectCode);
                    EntityUtils.setCreate(handbook);
                    bizProjectBuildHandbookMapper.insertBizProjectBuildHandbook(handbook);
                });
            }
            if(StringUtils.isNotNull(bizProjectInfo.getClientId())){
                /**站内信**/
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("项目立项确认通知");
                message.setContent("你的装修项目已创建，请及时确认开工日期、选择管家及装修团队！项目名称："+bizProjectInfo.getProjectName());
                message.setType("0");
                message.setProjectCode(projectCode);
                message.setReceiverId(bizProjectInfo.getClientId());
                messageService.insertSysMessage(message);
                /**微信小程序通知**/
                push.push(getPushVo(bizProjectInfo));
            }
            //设置合同表的项目id
            bizContractService.updateProjectId(bizProjectInfo.getId(),bizProjectInfo.getContractId());
        }
        return "保存成功";
    }

    public static String incrementStringNumber(String str) {
        // 获取原始字符串长度
        int length = str.length();
        // 转换为整数并加1
        int number = Integer.parseInt(str) + 1;
        // 格式化为固定长度补零字符串
        return String.format("%0" + length + "d", number);
    }

    /**
     * 修改项目管理
     *
     * @param bizProjectInfo 项目管理
     * @return 结果
     */
    @Override
    public int updateBizProjectInfo(BizProjectInfo bizProjectInfo) {
        EntityUtils.setUpdate(bizProjectInfo);
        int res = bizProjectInfoMapper.updateBizProjectInfo(bizProjectInfo);
        if(res > 0){
            /**保存平面图**/
            if(StringUtils.isNotNull(bizProjectInfo.getPlaneList())){
                /**删除平面图**/
                bizProjectPlaneMapper.deletePlaneByCode(bizProjectInfo.getProjectCode());
                /**重新新增**/
                bizProjectInfo.getPlaneList().stream().forEach(plane ->{
                    plane.setProjectCode(bizProjectInfo.getProjectCode());
                    EntityUtils.setCreate(plane);
                    bizProjectPlaneMapper.insertBizProjectPlane(plane);
                });
            }
            /**保存施工图**/
            if(StringUtils.isNotNull(bizProjectInfo.getBuildList())){
                /**删除施工图**/
                bizProjectBuildMapper.deleteBuildByCode(bizProjectInfo.getProjectCode());
                /**重新新增**/
                bizProjectInfo.getBuildList().stream().forEach(build ->{
                    build.setProjectCode(bizProjectInfo.getProjectCode());
                    EntityUtils.setCreate(build);
                    bizProjectBuildMapper.insertBizProjectBuild(build);
                });
            }
            /**保存效果图**/
            if(StringUtils.isNotNull(bizProjectInfo.getEffectList())){
                /**删除效果图**/
                bizProjectEffectMapper.deleteEffectByCode(bizProjectInfo.getProjectCode());
                /**重新新增**/
                bizProjectInfo.getEffectList().stream().forEach(effect ->{
                    effect.setProjectCode(bizProjectInfo.getProjectCode());
                    EntityUtils.setCreate(effect);
                    bizProjectEffectMapper.insertBizProjectEffect(effect);
                });
            }
            /**保存施工手册**/
            if(StringUtils.isNotNull(bizProjectInfo.getHandbookList())){
                /**删除施工手册**/
                bizProjectBuildHandbookMapper.deleteHandbookByCode(bizProjectInfo.getProjectCode());
                bizProjectInfo.getHandbookList().stream().forEach(handbook ->{
                    handbook.setProjectCode(bizProjectInfo.getProjectCode());
                    EntityUtils.setCreate(handbook);
                    bizProjectBuildHandbookMapper.insertBizProjectBuildHandbook(handbook);
                });
            }
            //设置合同表中的项目Id
            if (StringUtils.isNotBlank(bizProjectInfo.getContractId())){
                bizContractService.deleteProjectId(Collections.singletonList(bizProjectInfo.getId()));
                bizContractService.updateProjectId(bizProjectInfo.getId(),bizProjectInfo.getContractId());
            }
            //提交项目时创建订单
            if ("1".equals(bizProjectInfo.getStatus())){
                createOrder(bizProjectInfoMapper.selectBizProjectById(bizProjectInfo.getId()));
            }
        }
        return res;
    }

    /**
     * 批量删除项目管理
     *
     * @param ids 需要删除的项目管理主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectInfoByIds(Long[] ids)
    {
        int result = bizProjectInfoMapper.deleteBizProjectInfoByIds(ids);
        bizContractService.deleteProjectId(Arrays.asList(ids));
        return result;
    }

    /**
     * 删除项目管理信息
     *
     * @param id 项目管理主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectInfoById(Long id)
    {
        return bizProjectInfoMapper.deleteBizProjectInfoById(id);
    }

    /**提交项目**/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int submitProject(Long id)
    {
        BizProjectInfo projectInfo = new BizProjectInfo();
        EntityUtils.setUpdate(projectInfo);
        projectInfo.setId(id);
        projectInfo.setStatus("1");
        int result = bizProjectInfoMapper.updateBizProjectInfo(projectInfo);
        if (result>0){
            //创建订单
            createOrder(bizProjectInfoMapper.selectBizProjectById(id));
        }
        return result;
    }

    /**
     * 项目提交后创建订单
     * 根据施工排期每个类目的第一条开始日期(为客户期望到货日期),
     * 然后根据详细报价中材料名称,属性,供应商名称查询对应的商品/辅材,根据项目阶段形成订单进行下单(为平台下单,同一个阶段按照商品分别生成订单)
     */
    private void createOrder(BizProjectInfo projectInfo){
        /**从详细报价中获取材料信息**/
        List<BizProjectOfferDetail> offerDetails = bizProjectOfferDetailService.getOfferDetailList(projectInfo.getProjectCode());
        if (CollectionUtils.isEmpty(offerDetails)){
            return;
        }
        /**创建订单**/
        createOrder(projectInfo, offerDetails);
    }

    /**
     * 根据材料信息和项目信息创建订单
     * @param projectInfo
     * @param offerDetails
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createOrder(BizProjectInfo projectInfo, List<BizProjectOfferDetail> offerDetails) {
        /**订单商品信息列表**/
        List<BizOrderProduct> orderProductList = new ArrayList<>();
        //辅材材料信息
        List<BizProjectOfferDetail> auxiliaryMaterialList = offerDetails.stream().filter(p -> MaterialAttributeEnum.AUXILIARY_MATERIAL.getCode().equals(p.getIsMain()) && StringUtils.isNotNull(p.getMaterialPrediction()) && p.getMaterialPrediction() != 0).collect(Collectors.toList());
        //辅材信息
        List<BizAuxiliaryMaterial> bizAuxiliaryMaterialList = bizAuxiliaryMaterialMapper.selectListByParam(auxiliaryMaterialList);
        if (bizAuxiliaryMaterialList != null){
            /**辅材订单**/
            orderProductList = bizAuxiliaryMaterialList.stream().map(p->{
                BizOrderProduct orderProduct = new BizOrderProduct();
                BeanUtils.copyBeanProp(orderProduct,p);
                orderProduct.setProductType(OrderProductTypeEnum.AUXILIARY_MATERIAL.getCode());
                orderProduct.setProductNo(p.getAuxiliaryMaterialNo());
                orderProduct.setProductName(p.getAuxiliaryMaterialName());
                orderProduct.setCustomFlag(String.valueOf(Constants.NUM_ZERO));
                orderProduct.setInstallFlag(String.valueOf(Constants.NUM_ZERO));
                return orderProduct;
            }).collect(Collectors.toList());
        }

        //主材材料信息
        List<BizProjectOfferDetail> principalMaterialList = offerDetails.stream().filter(p -> MaterialAttributeEnum.PRINCIPAL_MATERIAL.getCode().equals(p.getIsMain()) && StringUtils.isNotNull(p.getMaterialPrediction()) && p.getMaterialPrediction() != 0).collect(Collectors.toList());
        //主材商品信息
        List<BizProduct> productList= bizProductMapper.selectListByParam(principalMaterialList);
        if (productList != null){
            orderProductList.addAll(productList.stream().map(p->{
                BizOrderProduct orderProduct = new BizOrderProduct();
                BeanUtils.copyBeanProp(orderProduct,p);
                orderProduct.setProductType(OrderProductTypeEnum.PRODUCT.getCode());
                return orderProduct;
            }).collect(Collectors.toList()));
        }

        //查询材料所在施工排期类目的第一条的开始日期,作为商品的期望到货日期
        List<BizProjectSchedule> scheduleList= bizProjectScheduleMapper.getMinStartDateByCode(projectInfo.getProjectCode());
        //施工排期类目的第一条的开始日期map key:类目 value:开始日期
        Map<String, Date> startDateMap = scheduleList.stream().collect(Collectors.toMap(BizProjectSchedule::getItem, BizProjectSchedule::getStartDate));
        //订单商品信息map key:商品/辅材名称_供应商id value:订单商品信息
        Map<String, BizOrderProduct> orderProductMap = orderProductList.stream().collect(Collectors.toMap(k -> k.getProductName() + "_" + k.getSupplierId(), v -> v));
        //设置商品数量,金额,期望到货日期
        for (BizProjectOfferDetail projectOfferDetail : offerDetails) {
            if(StringUtils.isNotNull(projectOfferDetail.getMaterialPrediction()) && projectOfferDetail.getMaterialPrediction() != 0L){
                BizOrderProduct bizOrderProduct = orderProductMap.get(projectOfferDetail.getMaterials() + "_" + projectOfferDetail.getSupplierId());
                Date date = startDateMap.get(projectOfferDetail.getItem());
                bizOrderProduct.setProductCount(projectOfferDetail.getMaterialPrediction());
                bizOrderProduct.setProductAmount(bizOrderProduct.getPrice().multiply(BigDecimal.valueOf(bizOrderProduct.getProductCount())));
                bizOrderProduct.setExpectedArrivalDate(date);
            }
        }
        bizOrderService.platformCreateOrder(projectInfo, orderProductList);
    }

    @Override
    public int setMyProject(BizProjectInfo bizProjectInfo){
        bizProjectInfo.setUpdateTime(new Date());
        bizProjectInfo.setUpdateBy("系统");
        int res = bizProjectInfoMapper.updateBizProjectInfo(bizProjectInfo);
        if(res > 0){
            BizProjectInfo projectInfo = bizProjectInfoMapper.selectBizProjectInfoById(bizProjectInfo.getId());
            /**管家入项通知**/
            if(StringUtils.isNotNull(bizProjectInfo.getUserId())){
                SysMessage message = new SysMessage();
                message.setSender(0L);
                message.setTitle("邀请加入装修项目");
                message.setContent("您已被选为管家，项目名称："+projectInfo.getProjectName());
                message.setType("1");
                message.setProjectCode(projectInfo.getProjectCode());
                message.setReceiverId(bizProjectInfo.getUserId());
                messageService.insertSysMessage(message);
                /**微信小程序通知**/
                push.push(getPushMajor(projectInfo));
            }
            /**团队入项通知**/
            if(StringUtils.isNotNull(bizProjectInfo.getTeamId())){
                if(StringUtils.isNotNull(projectInfo.getLeaderId())){
                    SysMessage message = new SysMessage();
                    message.setSender(0L);
                    message.setTitle("邀请加入装修项目");
                    message.setContent("您的团队已被选中，项目名称："+projectInfo.getProjectName());
                    message.setType("2");
                    message.setProjectCode(projectInfo.getProjectCode());
                    message.setReceiverId(Long.parseLong(projectInfo.getLeaderId()));
                    messageService.insertSysMessage(message);
                    /**微信小程序通知**/
                    push.push(getPushTeam(projectInfo));
                }
            }
        }
        return res;
    }

    /**根据URL转换成MultipartFile**/
    @Override
    public MultipartFile convertUrlToMultipartFile(String fileUrl) throws Exception {
        /**初始化MinIo**/
        MinioClient minioClient = MinioClient.builder().endpoint(minioPoint).credentials(accessKey,secretKey).build();
        /**生成预签名URL**/
        String rul = minioClient.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder()
                .method(Method.GET)
                .bucket(bucketName)
                .object(fileUrl.substring(bucketName.length()))
                .expiry(1, TimeUnit.DAYS)
                .build());
        URL url = new URL(rul);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        //检查HTTP响应码
        int responseCode = connection.getResponseCode();
        if(responseCode != HttpURLConnection.HTTP_OK){
            throw new IOException("文件下载失败");
        }
        //获取文件命(从URL路径中提取)
        String fileName = extractFileName(url);
        // 获取内容类型（优先从响应头获取）
        String contentType = connection.getContentType();
        try (InputStream inputStream = connection.getInputStream();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            // 使用缓冲区读取输入流（Java 8 兼容）
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            byte[] bytes = outputStream.toByteArray();

            return new MockMultipartFile(
                    "file",
                    fileName,
                    contentType,
                    bytes
            );
        } finally {
            connection.disconnect(); // 确保释放连接
        }
    }

    // 从 URL 中提取文件名（示例方法）
    private static String extractFileName(URL url) {
        String path = url.getPath();
        return path.substring(path.lastIndexOf('/') + 1);
    }

    @Override
    public List<BizProjectInfo> getProjectListByStatus(String status, String date) {
        return bizProjectInfoMapper.getProjectListByStatus(status,date);
    }

    @Override
    public BizProjectInfo getProjectInfoById(Long id){
        return bizProjectInfoMapper.selectBizProjectInfoById(id);
    }

    @Override
    public BizProjectInfoVO getProjectInfoList(BizProjectInfo bizProjectInfo){
        BizProjectInfoVO infoVO = bizProjectInfoMapper.getProjectInfoList(bizProjectInfo.getClientId());
        if(infoVO != null){
            getPage(bizProjectInfo,infoVO);
        }
        return infoVO;
    }

    @Override
    public BizProjectInfoVO getMajordomoProjectInfoList(BizProjectInfo bizProjectInfo){
        BizProjectInfoVO infoVO = bizProjectInfoMapper.getMajordomoProjectInfoList(bizProjectInfo.getUserId());
        if(infoVO != null){
            getPage(bizProjectInfo,infoVO);
        }
        return infoVO;
    }

    @Override
    public BizProjectInfoVO getFitmentProjectInfoList(BizProjectInfo bizProjectInfo){
        BizProjectInfoVO infoVO = bizProjectInfoMapper.getFitmentProjectInfoList(bizProjectInfo.getTeamId());
        if(infoVO != null){
            getPage(bizProjectInfo,infoVO);
        }
        return infoVO;
    }

    private BizProjectInfoVO getPage(BizProjectInfo bizProjectInfo ,BizProjectInfoVO infoVO){
        List<BizProjectInfo> infoList = bizProjectInfoMapper.selectBizProjectInfoList(bizProjectInfo);
        /**手动分页**/
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        List<BizProjectInfo> resList = infoList.stream().skip((pageNum - 1) * pageSize).limit(pageSize).collect(Collectors.toList());
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setRows(resList);
        rspData.setTotal(infoList.size());
        infoVO.setDataInfo(rspData);
        return infoVO;
    }

    @Override
    public int updateProjectByCode(BizProjectInfo bizProjectInfo){
        return bizProjectInfoMapper.updateProjectByCode(bizProjectInfo);
    }

    @Override
    /**不能删除进行中和已完成的项目**/
    public List<BizProjectInfo> getProjectByDelete(String ids){
        return bizProjectInfoMapper.getProjectByDelete(ids);
    }

    @Override

    /**管家项目管理（材料价格、设计师案例数、被收藏数）**/
    public BizProjectOfferVO getProjectByButler(Long projectId){
        return bizProjectInfoMapper.getProjectByButler(projectId);
    }

    /**
     * 项目立项通知
     * @param projectInfo
     * @return
     */
    private PushVo getPushVo(BizProjectInfo projectInfo) {
        SysUser user = userService.getClientInfo(projectInfo.getClientId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.PROJECT_CONFIRM_CLIENT).senderId(user.getUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing2", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing3", "项目立项确认通知")
                , new WxMaSubscribeMessage.MsgData("thing4", "你的装修项目已创建，请及时确认开工日期、选择管家及装修团队")
                , new WxMaSubscribeMessage.MsgData("time5", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    private PushVo getPushMajor(BizProjectInfo projectInfo) {
        SysUser user = userService.selectUserById(projectInfo.getUserId());
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.INVITE_JOIN_PROJECT_MAJORDOMO).senderId(user.getUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing1", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing2", projectInfo.getAddress())
                , new WxMaSubscribeMessage.MsgData("thing4", "您已被选为该项目管家")
                , new WxMaSubscribeMessage.MsgData("time3", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.MAJORDOMO, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }

    private PushVo getPushTeam(BizProjectInfo projectInfo) {
        SysUser user = null;
        if(StringUtils.isNotNull(projectInfo.getLeaderId())){
            user = userService.selectUserById(Long.parseLong(projectInfo.getLeaderId()));
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.INVITE_JOIN_PROJECT_MAJORDOMO).senderId(user.getUserId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("thing1", projectInfo.getProjectName())
                , new WxMaSubscribeMessage.MsgData("thing2", projectInfo.getAddress())
                , new WxMaSubscribeMessage.MsgData("thing4", "您的团队已被选中")
                , new WxMaSubscribeMessage.MsgData("time3", LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(user.getOpenId(), user.getUserId(), user.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.FOREMAN, Arrays.asList(MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        return pushVo;
    }
}
