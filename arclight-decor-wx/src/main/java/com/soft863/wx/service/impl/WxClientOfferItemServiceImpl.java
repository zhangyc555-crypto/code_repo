package com.soft863.wx.service.impl;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.soft863.biz.domain.BizOfferRuleRate;
import com.soft863.biz.domain.vo.BizOfferItemSetVO;
import com.soft863.biz.mapper.BizOfferItemSetMapper;
import com.soft863.biz.mapper.BizOfferRuleRateMapper;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxClientOfferItem;
import com.soft863.wx.domain.WxClientOfferItemDetail;
import com.soft863.wx.domain.WxFitmentOffer;
import com.soft863.wx.domain.vo.SectionConfig;
import com.soft863.wx.domain.vo.WxClientOfferItemVO;
import com.soft863.wx.mapper.WxClientOfferItemDetailMapper;
import com.soft863.wx.mapper.WxClientOfferItemMapper;
import com.soft863.wx.mapper.WxFitmentOfferMapper;
import com.soft863.wx.service.IWxClientOfferItemService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;

/**
 * 小程序_客户获取报价记录Service业务层处理
 *
 * @author soft863
 * @date 2025-03-25
 */
@Service
public class WxClientOfferItemServiceImpl implements IWxClientOfferItemService
{
    @Autowired
    private WxClientOfferItemMapper wxClientOfferItemMapper;

    @Autowired
    private WxClientOfferItemDetailMapper offerItemDetailMapper;

    @Autowired
    private WxFitmentOfferMapper wxFitmentOfferMapper;

    @Autowired
    private BizOfferRuleRateMapper ruleRateMapper;

    @Autowired
    private BizOfferItemSetMapper offerItemSetMapper;

    @Value("${export.template.basePath}")
    private String filePath;

    /**
     * 查询小程序_客户获取报价记录
     *
     * @param id 小程序_客户获取报价记录主键
     * @return 小程序_客户获取报价记录
     */
    @Override
    public WxClientOfferItem selectWxClientOfferItemById(Long id)
    {
        return wxClientOfferItemMapper.selectWxClientOfferItemById(id);
    }

    /**
     * 查询小程序_客户获取报价记录列表
     *
     * @param wxClientOfferItem 小程序_客户获取报价记录
     * @return 小程序_客户获取报价记录
     */
    @Override
    public List<WxClientOfferItem> selectWxClientOfferItemList(WxClientOfferItem wxClientOfferItem)
    {
        return wxClientOfferItemMapper.selectWxClientOfferItemList(wxClientOfferItem);
    }

    /**
     * 新增小程序_客户获取报价记录
     *
     * @param wxClientOfferItem 小程序_客户获取报价记录
     * @return 结果
     */
    @Override
    public int insertWxClientOfferItem(WxClientOfferItem wxClientOfferItem)
    {
        EntityUtils.setCreate(wxClientOfferItem);
        return wxClientOfferItemMapper.insertWxClientOfferItem(wxClientOfferItem);
    }

    /**
     * 修改小程序_客户获取报价记录
     *
     * @param wxClientOfferItem 小程序_客户获取报价记录
     * @return 结果
     */
    @Override
    public int updateWxClientOfferItem(WxClientOfferItem wxClientOfferItem)
    {
        EntityUtils.setUpdate(wxClientOfferItem);
        return wxClientOfferItemMapper.updateWxClientOfferItem(wxClientOfferItem);
    }

    /**
     * 批量删除小程序_客户获取报价记录
     *
     * @param ids 需要删除的小程序_客户获取报价记录主键
     * @return 结果
     */
    @Override
    public int deleteWxClientOfferItemByIds(Long[] ids)
    {
        return wxClientOfferItemMapper.deleteWxClientOfferItemByIds(ids);
    }

    /**
     * 删除小程序_客户获取报价记录信息
     *
     * @param id 小程序_客户获取报价记录主键
     * @return 结果
     */
    @Override
    public int deleteWxClientOfferItemById(Long id)
    {
        return wxClientOfferItemMapper.deleteWxClientOfferItemById(id);
    }

    @Override
    public Long getUserOfferId(WxFitmentOffer wxFitmentOffer){
        WxFitmentOffer fitmentOffer = wxFitmentOfferMapper.getClientOfferItem(wxFitmentOffer);
        if(fitmentOffer != null){
            return fitmentOffer.getId();
        }else {
            Date date = new Date();
            wxFitmentOffer.setCreateTime(date);
            wxFitmentOffer.setUpdateTime(date);
            wxFitmentOfferMapper.insertWxFitmentOffer(wxFitmentOffer);
            return wxFitmentOffer.getId();
        }
    }

    /**查询各类目的人工、主材、辅材的统计**/
    @Override
    public List<WxClientOfferItem> getUserOfferInfo(Long offerId){
        List<WxClientOfferItem> itemList = null;
        Double sums = wxClientOfferItemMapper.getAllSum(offerId);
        if(sums != 0){
            /**查询报价记录**/
            itemList = wxClientOfferItemMapper.getItemRecordList(offerId);
        }
        if(itemList != null){
            return itemList;
        }else {
            WxFitmentOffer wxFitmentOffer = wxFitmentOfferMapper.selectWxFitmentOfferById(offerId);
            /**返回报价统计信息**/
            return getOfferSumList(wxFitmentOffer,offerId);
        }
    }

    /**获取客户报价的统计信息**/
    public List<WxClientOfferItem> getOfferSumList(WxFitmentOffer wxFitmentOffer,Long offerId){
        Date date = new Date();
        /**装修类型**/
        String fitmentType = wxFitmentOffer.getFitmentType();
        /**是否电梯房**/
        String elevator = wxFitmentOffer.getIsElevator();
        /**户型**/
        String houseType = wxFitmentOffer.getHouseType();
        /**卧室数量**/
        Integer bedroomNum = Integer.parseInt(houseType.substring(0,1));
        /**卫生间数量**/
        Integer restNum = Integer.parseInt(houseType.substring(3,4));
        /**阳台数量**/
        Integer balconyNum = Integer.parseInt(houseType.substring(4,5));
        /**房屋面积**/
        Double houseArea = wxFitmentOffer.getHouseArea();
        /**客餐厅**/
        Long guestSetId;
        /**厨房**/
        Long kitchenSetId;
        /**前期准备**/
        Long prepareId;
        /**备选**/
        Long reserveId;
        Double rate = 0D;
        /**根据是否电梯房计算得房率**/
        BizOfferRuleRate ruleRate = ruleRateMapper.selectBizOfferRuleRateList(new BizOfferRuleRate());
        if(ruleRate != null){
            if(elevator.equals("2")){
                /**楼梯房得房率**/
                rate = houseArea * ruleRate.getStaircaseRate()/100;
            }else {
                /**电梯房得房率**/
                rate = houseArea * ruleRate.getElevatorRate()/100;
            }
        }
        String houseIds = null;
        List<Long> list = new ArrayList<>();
        /**获取套内面积、房间数量等适配的粗报价信息**/
        List<BizOfferItemSetVO> itemSetList = offerItemSetMapper.getItemSetDetailList(rate,fitmentType,bedroomNum,restNum,balconyNum,null);
        if(itemSetList.size() > 0){
            guestSetId = itemSetList.get(0).getGuestSetId();
            kitchenSetId = itemSetList.get(0).getKitchenSetId();
            prepareId = itemSetList.get(0).getPrepareId();
            reserveId = itemSetList.get(0).getReserveId();
            if(StringUtils.isNotNull(guestSetId)){
                list.add(guestSetId);
            } if(StringUtils.isNotNull(kitchenSetId)){
                list.add(kitchenSetId);
            } if(StringUtils.isNotNull(prepareId)){
                list.add(prepareId);
            } if(StringUtils.isNotNull(reserveId)){
                list.add(reserveId);
            }
            houseIds = list.stream().map(String::valueOf).collect(Collectors.joining(","));
            List<BizOfferItemSetVO> addItemSetList = offerItemSetMapper.getItemSetDetailList(rate,fitmentType,bedroomNum,restNum,balconyNum,houseIds);
            if(addItemSetList.size() > 0){
                List<WxClientOfferItemDetail> itemDetailList = new ArrayList<>();
                /**保存详情信息**/
                addItemSetList.stream().forEach(itemSet -> {
                    WxClientOfferItemDetail detail = new WxClientOfferItemDetail();
                    detail.setItem(itemSet.getItem());
                    detail.setIsMain(itemSet.getIsMain());
                    detail.setMaterials(itemSet.getMaterials());
                    detail.setPrice(itemSet.getPrice());
                    detail.setUnit(itemSet.getUnit());
                    detail.setSpecification(itemSet.getSpecification());
                    detail.setManualPrediction(itemSet.getManualPrediction());
                    detail.setManualPrice(itemSet.getManualPrice());
                    detail.setMaterialPrediction(itemSet.getMaterialPrediction());
                    detail.setMaterialPrice(itemSet.getMaterialPrice());
                    detail.setOfferId(wxFitmentOffer.getId());
                    detail.setCreateTime(date);
                    detail.setUpdateTime(date);
                    itemDetailList.add(detail);
                });
                offerItemDetailMapper.addBatchItemDetail(itemDetailList);
            }
        }else {
            throw new RuntimeException("非常抱歉！未匹配到该房屋类型的报价");
        }
        /**保存统计信息**/
        //List<WxClientOfferItemVO> itemVOList = wxClientOfferItemMapper.getItemSetSumList(rate,fitmentType,bedroomNum,restNum,balconyNum,houseIds);
        List<WxClientOfferItemVO> itemVOList = wxClientOfferItemMapper.getOfferItemSumList(offerId);
        if(itemVOList.size() > 0){
            List<WxClientOfferItem> itemList = new ArrayList<>();
            itemVOList.stream().forEach(item ->{
                WxClientOfferItem offerItem = new WxClientOfferItem();
                offerItem.setAuxiliaryQuantity(item.getAuxiliaryQuantity());
                offerItem.setLabourQuantity(item.getLabourQuantity());
                offerItem.setMainQuantity(item.getMainQuantity());
                offerItem.setItem(item.getItem());
                offerItem.setOfferId(wxFitmentOffer.getId());
                offerItem.setCreateTime(date);
                offerItem.setUpdateTime(date);
                itemList.add(offerItem);
            });
            wxClientOfferItemMapper.addBatchItem(itemList);
            return itemList;
        }else {
            throw new RuntimeException("非常抱歉！未匹配到该房屋类型的报价");
        }
    }

    @Override
    public List<WxClientOfferItemDetail> getUserOfferDetail(String item,Long offerId,String detailIds){
        return offerItemDetailMapper.getUserOfferDetail(item, offerId,detailIds);
    }

    /**下载报价**/
    @Override
    public void downOfferExcel(HttpServletResponse response, String item, Long offerId,String detailIds) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export.xlsx");
        String templatePath = filePath + "fitmentOffer.xlsx";

        try (Workbook workbook = WorkbookFactory.create(new FileInputStream(templatePath));
             OutputStream outputStream = response.getOutputStream()) {

            Sheet sheet = workbook.getSheetAt(0);
            WxFitmentOffer wxFitmentOffer = wxFitmentOfferMapper.selectWxFitmentOfferById(offerId);
            if(wxFitmentOffer != null){
                workbook.setSheetName(0,wxFitmentOffer.getHouseTypeName());
            }
            /**获取客户报价详情**/
            List<WxClientOfferItemDetail> itemDetailList = offerItemDetailMapper.getUserOfferDetail(item, offerId,detailIds);

            if (!itemDetailList.isEmpty()) {
                // ================== 使用配置化数据结构 ==================
                List<SectionConfig> sections = Arrays.asList(
                        new SectionConfig("0", 3),   // 前期准备
                        new SectionConfig("1", 154),  // 水工程
                        new SectionConfig("2", 155),  // 电工工程
                        new SectionConfig("3", 306),  // 水电工程
                        new SectionConfig("4", 458),  // 木工工程
                        new SectionConfig("5", 592),  // 油漆工程
                        new SectionConfig("6", 742)   // 备选
                );

                /**设置房子类型信息**/
                Row titleRow = Optional.ofNullable(sheet.getRow(1))
                        .orElseGet(() -> sheet.createRow(1));

                setCellValueSafely(titleRow, 5, sheet.getSheetName());

                // ================== 统一数据处理逻辑 ==================
                Map<String, List<Integer>> filledRowsMap = sections.stream()
                        .collect(Collectors.toMap(
                                SectionConfig::getItemCode,
                                config -> processSection(sheet, itemDetailList, config)
                        ));

                // ================== 安全删除空白行 ==================
                sections.forEach(config -> {
                    List<Integer> rows = filledRowsMap.get(config.getItemCode());
                    if (!rows.isEmpty()) {
                        removeEmptyRowsSafely(sheet, rows);
                    }
                });

                mergeFirstColumnCells(sheet);
            }

            workbook.write(outputStream);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("导出失败: " + e.getMessage());
        }
    }

    private List<Integer> processSection(Sheet sheet,
                                         List<WxClientOfferItemDetail> details,
                                         SectionConfig config) {
        List<Integer> filledRows = new ArrayList<>();
        AtomicInteger rowCounter = new AtomicInteger(config.getStartRow());

        details.stream()
                .filter(detail -> config.getItemCode().equals(detail.getItem()))
                .forEach(detail -> {
                    int currentRow = rowCounter.getAndIncrement();
                    createOrUpdateRow(sheet, currentRow, detail);
                    filledRows.add(currentRow);
                });

        return filledRows;
    }

    // ================== 行创建/更新方法 ==================
    private void createOrUpdateRow(Sheet sheet, int rowNum, WxClientOfferItemDetail detail) {
        // 获取或创建行
        Row row = Optional.ofNullable(sheet.getRow(rowNum))
                .orElseGet(() -> sheet.createRow(rowNum));

        // 初始化所有单元格（0-8列）
        IntStream.rangeClosed(0, 8).forEach(i ->
                Optional.ofNullable(row.getCell(i))
                        .orElseGet(() -> row.createCell(i))
        );

        // 安全设置单元格值
        setCellValueSafely(row, 1, detail.getMaterials());
        setNumericCellValue(row, 2, detail.getPrice());
        setCellValueSafely(row, 3, detail.getUnit());
        setCellValueSafely(row, 4, detail.getSpecification());
        setLongCellValue(row, 5, detail.getMaterialPrediction());
        setNumericCellValue(row, 6, detail.getMaterialPrice());
        setLongCellValue(row, 7, detail.getManualPrediction());
        setNumericCellValue(row, 8, detail.getManualPrice());
    }

    // ================== 工具方法 ==================
    private void setCellValueSafely(Row row, int column, String value) {
        Cell cell = row.getCell(column);
        if (cell == null) return;

        if (value != null && !value.isEmpty()) {
            cell.setCellValue(value);
        } else {
            cell.setCellValue(""); // 防止空值导致格式错误
        }
    }

    private void setNumericCellValue(Row row, int column, Double value) {
        Cell cell = row.getCell(column);
        if (cell == null) return;

        cell.setCellValue(Optional.ofNullable(value).orElse(0.0));
        cell.setCellType(CellType.NUMERIC);
    }

    private void setLongCellValue(Row row, int column, Double value) {
        Cell cell = row.getCell(column);
        if (cell == null) return;

        cell.setCellValue(Optional.ofNullable(value).orElse(0D));
        cell.setCellType(CellType.NUMERIC);
    }

    //处理首页合并
    private void mergeFirstColumnCells(Sheet sheet) {
        List<CellRangeAddress> mergedRegions = new ArrayList<>();
        int lastRowNum = sheet.getLastRowNum();
        int prevNonEmptyRow = -1;

        for (int rowNum = 0; rowNum <= lastRowNum; rowNum++) {
            Row row = sheet.getRow(rowNum);
            if (row == null) continue;

            Cell cell = row.getCell(0); // 首列为第1列（索引0）
            boolean isEmpty = cell == null || cell.getCellType() == CellType.BLANK;

            if (!isEmpty) {
                // 发现非空行，处理之前的空行区域
                if (prevNonEmptyRow != -1 && rowNum > prevNonEmptyRow + 1) {
                    mergedRegions.add(new CellRangeAddress(prevNonEmptyRow, rowNum - 1, 0, 0));
                }
                prevNonEmptyRow = rowNum;
            }
        }
        // 处理末尾可能的空行区域
        if (prevNonEmptyRow != -1 && prevNonEmptyRow < lastRowNum) {
            mergedRegions.add(new CellRangeAddress(prevNonEmptyRow, lastRowNum, 0, 0));
        }

        // 移除原有的首列合并区域
        List<CellRangeAddress> existingRegions = sheet.getMergedRegions();
        List<CellRangeAddress> toRemove = new ArrayList<>();
        for (CellRangeAddress region : existingRegions) {
            if (region.getFirstColumn() == 0 && region.getLastColumn() == 0) {
                toRemove.add(region);
            }
        }
        for (CellRangeAddress region : toRemove) {
            sheet.removeMergedRegion(existingRegions.indexOf(region));
        }
        // 添加新合并区域并验证有效性
        for (CellRangeAddress region : mergedRegions) {
            if (isValidMergedRegion(region, sheet)) {
                sheet.addMergedRegion(region);
            }
        }
    }


        // 安全删除空白行（改进版）
    private void removeEmptyRowsSafely(Sheet sheet, List<Integer> protectedRows) {
        List<CellRangeAddress> allMergedRegions = new ArrayList<>(sheet.getMergedRegions());
        int lastRowNum = sheet.getLastRowNum();

        // 倒序处理避免索引错位
        for (int rowNum = lastRowNum; rowNum >= 0; rowNum--) {
            if (protectedRows.contains(rowNum)) continue;

            Row row = sheet.getRow(rowNum);
            if (areOtherColumnsEmpty(row)) {
                // 获取受影响合并区域
                int finalRowNum = rowNum;
                List<CellRangeAddress> affectedRegions = allMergedRegions.stream()
                        .filter(region -> region.getFirstRow() <= finalRowNum && region.getLastRow() >= finalRowNum)
                        .collect(Collectors.toList());

                // 删除前移除相关合并区域
                affectedRegions.forEach(region -> sheet.removeMergedRegion(sheet.getMergedRegions().indexOf(region)));

                // 执行行删除
                sheet.removeRow(row);
                if (rowNum < sheet.getLastRowNum()) {
                    int lastRow = Math.min(sheet.getLastRowNum(), rowNum + 1000); // 分段处理
                    sheet.shiftRows(rowNum + 1, lastRow, -1);
                }

                // 调整合并区域坐标
                if (allMergedRegions != null && affectedRegions != null) {
                    allMergedRegions.removeAll(affectedRegions);
                }

                if (rowNum >= 0 && rowNum <= sheet.getLastRowNum()) {
                    int finalRowNum1 = rowNum;
                    affectedRegions.forEach(region -> {
                        try {
                            if (region != null) {
                                CellRangeAddress adjusted = adjustMergedRegion(region, finalRowNum1);
                                if (adjusted != null && isValidMergedRegion(adjusted, sheet)) {
                                    sheet.addMergedRegion(adjusted);
                                }
                            }
                        } catch (Exception e) {
                            System.err.println("Failed to adjust merged region: " + e.getMessage());
                        }
                    });
                }
            }
        }
    }

    // 合并区域调整方法
    private CellRangeAddress adjustMergedRegion(CellRangeAddress region, int deletedRow) {
        int newFirstRow = (region.getFirstRow() > deletedRow) ? region.getFirstRow() -1 : region.getFirstRow();
        int newLastRow = (region.getLastRow() >= deletedRow) ? region.getLastRow() -1 : region.getLastRow();

        // 处理跨行删除后的区域分割
        if(newFirstRow > newLastRow) {
            return null; // 无效区域直接返回
        }

        // 列范围有效性检查
        int maxColumn = 255; // Excel最大列数
        return new CellRangeAddress(
                Math.max(newFirstRow, 0),
                Math.max(newLastRow, 0),
                Math.min(region.getFirstColumn(), maxColumn),
                Math.min(region.getLastColumn(), maxColumn)
        );
    }

    // 增强有效性校验
    private boolean isValidMergedRegion(CellRangeAddress region, Sheet sheet) {
        return region != null
                && region.getFirstRow() >= 0
                && region.getLastRow() <= sheet.getLastRowNum()
                && region.getFirstColumn() >= 0
                && region.getLastColumn() <= 255
                && region.getFirstRow() <= region.getLastRow()
                && region.getFirstColumn() <= region.getLastColumn();
    }

    //其他列空白验证方法
    private boolean areOtherColumnsEmpty(Row row) {
        if (row == null) return true;
        return IntStream.range(1, row.getLastCellNum()) // 从第二列开始检查
                .allMatch(c -> {
                    Cell cell = row.getCell(c);
                    return cell == null ||
                            (cell.getCellType() == CellType.BLANK);
                });
    }
}
