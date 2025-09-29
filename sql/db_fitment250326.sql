/*
 Navicat Premium Data Transfer

 Source Server         : 192.168.1.41_3306
 Source Server Type    : MySQL
 Source Server Version : 80041
 Source Host           : 192.168.1.41:3306
 Source Schema         : db_fitment

 Target Server Type    : MySQL
 Target Server Version : 80041
 File Encoding         : 65001

 Date: 27/03/2025 09:26:13
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for biz_auxiliary_material
-- ----------------------------
DROP TABLE IF EXISTS `biz_auxiliary_material`;
CREATE TABLE `biz_auxiliary_material`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `auxiliary_material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '辅材名称',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态 0下架 1上架',
  `auxiliary_material_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '辅材编号',
  `selection_type_id` bigint(0) NULL DEFAULT NULL COMMENT '采购选材id',
  `classification_id` bigint(0) NULL DEFAULT NULL COMMENT '分类id',
  `brand` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '品牌',
  `price` decimal(14, 2) NULL DEFAULT NULL COMMENT '销售价',
  `sales` bigint(0) NULL DEFAULT NULL COMMENT '销量',
  `stocks` bigint(0) NULL DEFAULT NULL COMMENT '库存量',
  `model` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '型号',
  `specification` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格',
  `supplier_id` bigint(0) NULL DEFAULT NULL COMMENT '供应商id',
  `supplier_user_id` bigint(0) NULL DEFAULT NULL COMMENT '供应商userId',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '辅材' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_auxiliary_material_classification
-- ----------------------------
DROP TABLE IF EXISTS `biz_auxiliary_material_classification`;
CREATE TABLE `biz_auxiliary_material_classification`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `level` int(0) NULL DEFAULT 1 COMMENT '层级 默认1',
  `parent_id` bigint(0) NULL DEFAULT -1 COMMENT '父级id 默认-1',
  `classification_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类名称',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态 0正常 1停用',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '辅材分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_auxiliary_material_classification
-- ----------------------------
INSERT INTO `biz_auxiliary_material_classification` VALUES (1, '0', '若依', '2025-03-25 17:23:20', '若依', '2025-03-25 17:23:20', 1, -1, '木材&采购单', '0');
INSERT INTO `biz_auxiliary_material_classification` VALUES (2, '0', '若依', '2025-03-25 17:24:07', '管理员', '2025-03-26 16:26:32', 1, -1, '钢材', '1');
INSERT INTO `biz_auxiliary_material_classification` VALUES (3, '0', '若依', '2025-03-25 17:34:37', '若依', '2025-03-25 17:36:00', 2, 1, '管卡-编辑', '1');
INSERT INTO `biz_auxiliary_material_classification` VALUES (4, '0', '若依', '2025-03-25 17:35:10', '若依', '2025-03-25 17:35:10', 2, 1, '管卡', '0');
INSERT INTO `biz_auxiliary_material_classification` VALUES (5, '0', '管理员', '2025-03-26 16:16:39', '管理员', '2025-03-26 16:16:39', 1, -1, '钢材同级1', '0');
INSERT INTO `biz_auxiliary_material_classification` VALUES (6, '0', '管理员', '2025-03-26 16:17:44', '管理员', '2025-03-26 16:17:44', 1, -1, '钢材同级2', '0');
INSERT INTO `biz_auxiliary_material_classification` VALUES (7, '0', '管理员', '2025-03-26 16:18:29', '管理员', '2025-03-26 16:18:29', 2, 5, '钢材同级1下级1', '0');
INSERT INTO `biz_auxiliary_material_classification` VALUES (8, '0', '管理员', '2025-03-26 16:19:25', '管理员', '2025-03-26 16:19:25', 2, 7, '钢材同级1下级1同级1', '0');
INSERT INTO `biz_auxiliary_material_classification` VALUES (9, '0', '管理员', '2025-03-26 16:20:11', '管理员', '2025-03-26 16:20:11', 2, 5, '钢材同级1下级1同级', '0');

-- ----------------------------
-- Table structure for biz_behavior_case_vs_staistics
-- ----------------------------
DROP TABLE IF EXISTS `biz_behavior_case_vs_staistics`;
CREATE TABLE `biz_behavior_case_vs_staistics`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `use_num` int(0) NULL DEFAULT 1 COMMENT '使用量',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户行为统计_装修案例浏览量和分享量统计' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_behavior_hot_staistics
-- ----------------------------
DROP TABLE IF EXISTS `biz_behavior_hot_staistics`;
CREATE TABLE `biz_behavior_hot_staistics`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `use_num` int(0) NULL DEFAULT 1 COMMENT '使用量',
  `functional_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '功能类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户行为统计_热门功能统计' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_behavior_offer_ds_staistics
-- ----------------------------
DROP TABLE IF EXISTS `biz_behavior_offer_ds_staistics`;
CREATE TABLE `biz_behavior_offer_ds_staistics`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `use_num` int(0) NULL DEFAULT 1 COMMENT '使用量',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户行为统计_装修报价使用量统计' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_behavior_offer_staistics
-- ----------------------------
DROP TABLE IF EXISTS `biz_behavior_offer_staistics`;
CREATE TABLE `biz_behavior_offer_staistics`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `use_num` int(0) NULL DEFAULT 1 COMMENT '使用量',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户行为统计_装修报价使用量统计' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_behavior_product_deal_staistics
-- ----------------------------
DROP TABLE IF EXISTS `biz_behavior_product_deal_staistics`;
CREATE TABLE `biz_behavior_product_deal_staistics`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `deal_quantity` double NULL DEFAULT NULL COMMENT '成交金额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户行为统计_商品成交金额' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_behavior_product_order_staistics
-- ----------------------------
DROP TABLE IF EXISTS `biz_behavior_product_order_staistics`;
CREATE TABLE `biz_behavior_product_order_staistics`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `order_num` int(0) NULL DEFAULT NULL COMMENT '下单量',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户行为统计_商品下单量' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_build_record
-- ----------------------------
DROP TABLE IF EXISTS `biz_build_record`;
CREATE TABLE `biz_build_record`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `update_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `del_flag` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类型',
  `project_id` bigint(0) NULL DEFAULT NULL COMMENT '项目id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '工人id',
  `item` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '施工内容',
  `file` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '施工效果图',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '平台_施工记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_contract
-- ----------------------------
DROP TABLE IF EXISTS `biz_contract`;
CREATE TABLE `biz_contract`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `update_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `del_flag` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志',
  `contract_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '合同编号',
  `contract_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '合同名称',
  `project_id` bigint(0) NULL DEFAULT NULL COMMENT '项目id',
  `sign_date` date NULL DEFAULT NULL COMMENT '签订日期',
  `customer_name` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '客户姓名',
  `contact_phone` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '平台-合同' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_contract
-- ----------------------------
INSERT INTO `biz_contract` VALUES (1, '2025-03-24 18:05:30', '若依', '2025-03-24 18:05:30', '若依', '1', '合同编号', '合同名称', 1, '2025-03-24', '客户名', '15136166666');
INSERT INTO `biz_contract` VALUES (6, '2025-03-25 09:42:06', '若依', '2025-03-25 09:42:06', '若依', '0', '121-22', '合同名称2', NULL, '2025-03-24', '客户2名', '15136162148');
INSERT INTO `biz_contract` VALUES (7, '2025-03-25 09:42:38', '若依', '2025-03-25 09:42:38', '若依', '0', '121-22', '合同名称3', NULL, '2025-03-24', '客户2名', '15136162148');
INSERT INTO `biz_contract` VALUES (8, '2025-03-25 09:42:52', '若依', '2025-03-25 09:42:52', '若依', '0', '121-22', '合同名称4', NULL, '2025-03-24', '客户2名', '15136162148');
INSERT INTO `biz_contract` VALUES (9, '2025-03-25 15:19:01', '管理员', '2025-03-26 13:36:40', '管理员', '0', '1122-xxx', 'zhang女士123', 6, '2025-03-24', 'zhangzhihui', '18838106117');
INSERT INTO `biz_contract` VALUES (10, '2025-03-25 15:25:35', '管理员', '2025-03-25 15:25:35', '管理员', '0', '1-kk-ll', '张的合同', 6, '2025-03-25', '张志华', '18838106117');
INSERT INTO `biz_contract` VALUES (11, '2025-03-26 10:31:40', '管理员', '2025-03-26 10:31:40', '管理员', '0', '3333-xxx', '326-1', 6, '2025-03-26', 'xiaoxiao', '18838106117');
INSERT INTO `biz_contract` VALUES (12, '2025-03-26 10:40:11', '管理员', '2025-03-26 10:40:11', '管理员', '0', 'adfa22', '2025-3-26-22', 6, '2025-03-26', 'asdf', '18838106117');
INSERT INTO `biz_contract` VALUES (13, '2025-03-26 10:52:29', '管理员', '2025-03-26 11:30:45', '管理员', '0', '22-ccsaa', '8888', 7, '2025-03-27', '3-26', '18838106117');
INSERT INTO `biz_contract` VALUES (14, '2025-03-26 11:49:57', '管理员', '2025-03-26 11:49:57', '管理员', '0', '11', 'lats', 6, '2025-03-26', 'zhang', '18838106117');
INSERT INTO `biz_contract` VALUES (15, '2025-03-26 13:33:48', '管理员', '2025-03-26 13:33:48', '管理员', '0', '114588hsbdsb', '2025-3-26-4444', 6, '2025-03-26', 'zhangzhihui', '18838106117');
INSERT INTO `biz_contract` VALUES (16, '2025-03-26 13:37:41', '管理员', '2025-03-26 13:37:41', '管理员', '0', '123', '123', 6, '2025-03-26', 'afa', '18838106117');
INSERT INTO `biz_contract` VALUES (17, '2025-03-26 13:41:26', '管理员', '2025-03-26 13:41:26', '管理员', '0', '123', '123444', 6, '2025-03-26', '1213', '18838106117');
INSERT INTO `biz_contract` VALUES (18, '2025-03-26 13:43:12', '管理员', '2025-03-26 13:43:12', '管理员', '0', 'ss', 'hetongmingcheng', 6, '2025-03-26', 'sdf', '18838106117');
INSERT INTO `biz_contract` VALUES (19, '2025-03-26 13:46:41', '管理员', '2025-03-26 13:46:41', '管理员', '0', 'sd', '和', 6, '2025-03-26', 'sd', '18838106117');
INSERT INTO `biz_contract` VALUES (20, '2025-03-26 13:52:29', '管理员', '2025-03-26 13:53:07', '管理员', '0', 'qwdq', 'xwd编辑之后', 6, '2025-03-24', 'qdqw', '18838106117');

-- ----------------------------
-- Table structure for biz_contract_file
-- ----------------------------
DROP TABLE IF EXISTS `biz_contract_file`;
CREATE TABLE `biz_contract_file`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件url',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `update_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `del_flag` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志',
  `contract_id` bigint(0) NULL DEFAULT NULL COMMENT '合同id',
  `file_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '平台-合同附件' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_contract_file
-- ----------------------------
INSERT INTO `biz_contract_file` VALUES (1, '/1212文件.pdf', '2025-03-24 18:05:30', '管理员', '2025-03-24 18:05:30', '管理员', '1', 1, '文件.pdf');
INSERT INTO `biz_contract_file` VALUES (6, '/aa/文件2.pdf', '2025-03-25 09:42:06', '管理员', '2025-03-25 09:42:06', '管理员', '0', 6, '文件2.pdf');
INSERT INTO `biz_contract_file` VALUES (7, '/aa/文件2.pdf', '2025-03-25 09:42:38', '管理员', '2025-03-25 09:42:38', '管理员', '0', 7, '文件2.pdf');
INSERT INTO `biz_contract_file` VALUES (8, '/aa/文件2.pdf', '2025-03-25 09:42:52', '管理员', '2025-03-25 09:42:52', '管理员', '0', 8, '文件2.pdf');
INSERT INTO `biz_contract_file` VALUES (9, '/aa/文件3.pdf', '2025-03-25 09:42:52', '管理员', '2025-03-25 09:42:52', '管理员', '0', 8, '文件3.pdf');
INSERT INTO `biz_contract_file` VALUES (10, 'fitment/contract/测试文件上传_20250326103125.pdf', '2025-03-26 10:31:40', '管理员', '2025-03-26 10:31:40', '管理员', '0', 11, '测试文件上传.pdf');
INSERT INTO `biz_contract_file` VALUES (11, 'fitment/contract/测试文件上传_20250326104000.pdf', '2025-03-26 10:40:11', '管理员', '2025-03-26 10:40:11', '管理员', '0', 12, NULL);
INSERT INTO `biz_contract_file` VALUES (12, 'fitment/contract/测试文件上传_20250326105225.pdf', '2025-03-26 10:52:29', '管理员', '2025-03-26 10:52:29', '管理员', '1', 13, '测试文件上传.pdf');
INSERT INTO `biz_contract_file` VALUES (13, 'fitment/contract/测试文件上传_20250326105225.pdf', '2025-03-26 11:24:45', '管理员', '2025-03-26 11:24:45', '管理员', '1', 13, NULL);
INSERT INTO `biz_contract_file` VALUES (14, 'fitment/contract/测试文件上传_20250326105225.pdf', '2025-03-26 11:30:45', '管理员', '2025-03-26 11:30:45', '管理员', '0', 13, NULL);
INSERT INTO `biz_contract_file` VALUES (15, 'fitment/contract/测试文件上传_20250326114954.pdf', '2025-03-26 11:49:57', '管理员', '2025-03-26 11:49:57', '管理员', '0', 14, '测试文件上传.pdf');
INSERT INTO `biz_contract_file` VALUES (16, 'fitment/contract/测试文件上传_20250326133342.pdf', '2025-03-26 13:33:48', '管理员', '2025-03-26 13:33:48', '管理员', '0', 15, NULL);
INSERT INTO `biz_contract_file` VALUES (17, 'fitment/contract/测试文件上传_20250326133635.pdf', '2025-03-26 13:36:40', '管理员', '2025-03-26 13:36:40', '管理员', '0', 9, NULL);
INSERT INTO `biz_contract_file` VALUES (18, 'fitment/contract/测试文件上传_20250326133720.pdf', '2025-03-26 13:37:41', '管理员', '2025-03-26 13:37:41', '管理员', '0', 16, NULL);
INSERT INTO `biz_contract_file` VALUES (19, 'fitment/contract/测试文件上传_20250326134047.pdf', '2025-03-26 13:41:26', '管理员', '2025-03-26 13:41:26', '管理员', '0', 17, NULL);
INSERT INTO `biz_contract_file` VALUES (20, 'fitment/contract/测试文件上传_20250326134237.pdf', '2025-03-26 13:43:12', '管理员', '2025-03-26 13:43:12', '管理员', '0', 18, NULL);
INSERT INTO `biz_contract_file` VALUES (21, 'fitment/contract/测试文件上传_20250326134609.pdf', '2025-03-26 13:46:41', '管理员', '2025-03-26 13:46:41', '管理员', '0', 19, NULL);
INSERT INTO `biz_contract_file` VALUES (22, 'fitment/contract/测试文件上传_20250326135159.pdf', '2025-03-26 13:52:29', '管理员', '2025-03-26 13:52:29', '管理员', '1', 20, '测试文件上传.pdf');
INSERT INTO `biz_contract_file` VALUES (23, 'fitment/contract/测试文件上传_20250326135250.pdf', '2025-03-26 13:53:07', '管理员', '2025-03-26 13:53:07', '管理员', '0', 20, '测试文件上传.pdf');

-- ----------------------------
-- Table structure for biz_fitment_team
-- ----------------------------
DROP TABLE IF EXISTS `biz_fitment_team`;
CREATE TABLE `biz_fitment_team`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `team_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '团队名称',
  `leader_id` bigint(0) NULL DEFAULT NULL COMMENT '工头id',
  `collect_count` int(0) NULL DEFAULT 0 COMMENT '收藏数量',
  `logo` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'logo文件url',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态 0正常 1停用',
  `team_introduction` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '团队简介',
  `member_count` int(0) NULL DEFAULT NULL COMMENT '工人数量',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '装修团队' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_fitment_team
-- ----------------------------
INSERT INTO `biz_fitment_team` VALUES (1, '0', '若依', '2025-03-25 14:01:46', '若依', '2025-03-25 14:09:01', '装修团队111', 1, 0, '/a/a.png', '1', '装修团队111简介', 1);
INSERT INTO `biz_fitment_team` VALUES (2, '0', '若依', '2025-03-25 14:03:44', '若依', '2025-03-25 14:03:44', '装修团队222', 1, 0, '/a/a.png', '0', '装修团队222简介', 1);
INSERT INTO `biz_fitment_team` VALUES (3, '0', '管理员', '2025-03-25 17:16:44', '管理员', '2025-03-26 14:40:01', 'zhagnzhihui', 6, 0, NULL, '0', 'ewwwwwwwwwwwwwwwwwwwwwwwwww', 0);
INSERT INTO `biz_fitment_team` VALUES (4, '0', '管理员', '2025-03-26 19:37:51', '管理员', '2025-03-26 19:37:51', '326团队', 103, 0, 'fitment/guide/图片_225171340_20250326193731.png', '0', '32688888888888888888', 1);

-- ----------------------------
-- Table structure for biz_fitment_team_member
-- ----------------------------
DROP TABLE IF EXISTS `biz_fitment_team_member`;
CREATE TABLE `biz_fitment_team_member`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '成员id',
  `team_id` bigint(0) NULL DEFAULT NULL COMMENT '团队id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '装修团队成员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_fitment_team_member
-- ----------------------------
INSERT INTO `biz_fitment_team_member` VALUES (1, '1', '若依', '2025-03-25 14:01:46', '若依', '2025-03-25 14:01:46', 2, 1);
INSERT INTO `biz_fitment_team_member` VALUES (2, '0', '若依', '2025-03-25 14:03:14', '若依', '2025-03-25 14:03:14', 2, 1);
INSERT INTO `biz_fitment_team_member` VALUES (3, '0', '若依', '2025-03-25 14:03:44', '若依', '2025-03-25 14:03:44', 2, 2);
INSERT INTO `biz_fitment_team_member` VALUES (4, '0', '管理员', '2025-03-26 19:37:51', '管理员', '2025-03-26 19:37:51', 101, 4);

-- ----------------------------
-- Table structure for biz_offer_house_set
-- ----------------------------
DROP TABLE IF EXISTS `biz_offer_house_set`;
CREATE TABLE `biz_offer_house_set`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `type` varchar(19) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '房屋类型',
  `set_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '智能报价_房屋信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_offer_house_set
-- ----------------------------
INSERT INTO `biz_offer_house_set` VALUES (4, '0', '管理员', '2025-03-25 16:06:42', '管理员', '2025-03-25 16:18:37', '0', '前期准备');
INSERT INTO `biz_offer_house_set` VALUES (5, '0', '管理员', '2025-03-25 16:18:55', '管理员', '2025-03-25 16:18:55', '1', '20平方');
INSERT INTO `biz_offer_house_set` VALUES (6, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', '1', '30平方');
INSERT INTO `biz_offer_house_set` VALUES (7, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', '1', '40平方');
INSERT INTO `biz_offer_house_set` VALUES (8, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', '1', '50平方');

-- ----------------------------
-- Table structure for biz_offer_item_set
-- ----------------------------
DROP TABLE IF EXISTS `biz_offer_item_set`;
CREATE TABLE `biz_offer_item_set`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `house_id` bigint(0) NULL DEFAULT NULL COMMENT '房屋id',
  `item` varchar(22) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类目',
  `materials` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '材料',
  `price` double NULL DEFAULT 0 COMMENT '单价',
  `unit` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '单位',
  `specification` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格',
  `material_prediction` int(0) NULL DEFAULT 0 COMMENT '材料预估',
  `material_price` double NULL DEFAULT 0 COMMENT '材料价格',
  `manual_prediction` int(0) NULL DEFAULT 0 COMMENT '人工预估',
  `manual_price` double NULL DEFAULT 0 COMMENT '人工价格',
  `is_main` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '是否主材',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 203 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '智能报价_类目信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_offer_item_set
-- ----------------------------
INSERT INTO `biz_offer_item_set` VALUES (1, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '0', '施工保护', NULL, '套', '包工包料', 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (3, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '0', '拆旧-客餐厅地板砖', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (4, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '0', '砌墙粉墙-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (5, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '0', '铲除墙面粉层-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (6, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '0', '全屋铲倒红砖+新粉', NULL, '间', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (7, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '0', '黄墙绿地+3D放样+五线', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (8, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '0', '静音棉', NULL, '套', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (9, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '1', '水管+辅料', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (10, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '2', '生料带', NULL, '卷', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (11, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '2', '线管PVC315-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (12, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '2', '直接-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (13, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '2', '锁扣-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (14, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '2', '管卡-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (15, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '2', '膨胀管', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (16, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '3', '水泥', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (17, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '3', '细沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (18, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '3', '粗沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (19, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '3', '瓜子片', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (20, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '3', '246石子', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (21, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '3', '95红砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (22, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '3', '多孔砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (23, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '4', '石膏线', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (24, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '4', '石膏板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (25, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '4', '水泥板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (26, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (27, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (28, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (29, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (30, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (31, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (32, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '6', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (33, '0', '管理员', '2025-03-25 12:59:04', '管理员', '2025-03-25 12:59:04', 1, '6', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (34, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '0', '施工保护', NULL, '套', '包工包料', 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (35, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '0', '拆旧-拆墙', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (36, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '0', '拆旧-客餐厅地板砖', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (37, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '0', '砌墙粉墙-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (38, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '0', '铲除墙面粉层-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (39, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '0', '全屋铲倒红砖+新粉', NULL, '间', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (40, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '0', '黄墙绿地+3D放样+五线', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (41, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '0', '静音棉', NULL, '套', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (42, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '1', '水管+辅料', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (43, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '2', '生料带', NULL, '卷', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (44, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '2', '线管PVC315-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (45, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '2', '直接-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (46, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '2', '锁扣-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (47, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '2', '管卡-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (48, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '2', '膨胀管', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (49, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '3', '水泥', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (50, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '3', '细沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (51, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '3', '粗沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (52, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '3', '瓜子片', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (53, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '3', '246石子', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (54, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '3', '95红砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (55, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '3', '多孔砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (56, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '4', '石膏线', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (57, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '4', '石膏板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (58, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '4', '水泥板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (59, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (60, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (61, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (62, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (63, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (64, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (65, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '6', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (66, '0', '管理员', '2025-03-25 13:05:06', '管理员', '2025-03-25 13:05:06', 2, '6', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (67, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '0', '施工保护', NULL, '套', '包工包料', 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (69, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '0', '拆旧-客餐厅地板砖', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (70, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '0', '砌墙粉墙-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (71, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '0', '铲除墙面粉层-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (72, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '0', '全屋铲倒红砖+新粉', NULL, '间', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (73, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '0', '黄墙绿地+3D放样+五线', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (74, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '0', '静音棉', NULL, '套', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (75, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '1', '水管+辅料', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (76, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '2', '生料带', NULL, '卷', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (77, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '2', '线管PVC315-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (78, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '2', '直接-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (79, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '2', '锁扣-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (80, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:11', 3, '2', '管卡-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (81, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '2', '膨胀管', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (82, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '3', '水泥', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (83, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '3', '细沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (84, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '3', '粗沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (85, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '3', '瓜子片', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (86, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '3', '246石子', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (87, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '3', '95红砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (88, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '3', '多孔砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (89, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '4', '石膏线', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (90, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '4', '石膏板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (91, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '4', '水泥板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (92, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (93, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (94, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (95, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (96, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (97, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (98, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '6', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (99, '0', '管理员', '2025-03-25 13:06:06', '管理员', '2025-03-25 13:48:12', 3, '6', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (100, '0', '管理员', '2025-03-25 16:06:42', '管理员', '2025-03-25 16:18:37', 4, '0', '施工保护', NULL, '套', '包工包料', 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (102, '0', '管理员', '2025-03-25 16:06:42', '管理员', '2025-03-25 16:18:37', 4, '0', '拆旧-客餐厅地板砖', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (103, '0', '管理员', '2025-03-25 16:06:42', '管理员', '2025-03-25 16:18:37', 4, '0', '砌墙粉墙-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (104, '0', '管理员', '2025-03-25 16:06:42', '管理员', '2025-03-25 16:18:37', 4, '0', '铲除墙面粉层-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (105, '0', '管理员', '2025-03-25 16:06:42', '管理员', '2025-03-25 16:18:37', 4, '0', '全屋铲倒红砖+新粉', NULL, '间', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (106, '0', '管理员', '2025-03-25 16:06:42', '管理员', '2025-03-25 16:18:37', 4, '0', '黄墙绿地+3D放样+五线', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (107, '0', '管理员', '2025-03-25 16:06:42', '管理员', '2025-03-25 16:18:37', 4, '0', '静音棉', NULL, '套', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (108, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '2', '生料带', NULL, '卷', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (109, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '2', '线管PVC315-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (110, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '2', '直接-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (111, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '2', '锁扣-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (112, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '2', '管卡-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (114, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '3', '水泥', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (115, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '3', '细沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (116, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '3', '粗沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (117, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '3', '瓜子片', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (118, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '3', '246石子', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (119, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '3', '95红砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (120, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '3', '多孔砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (121, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '4', '石膏线', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (122, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '4', '石膏板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (123, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '4', '水泥板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (124, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (125, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (126, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (127, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (128, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (129, '0', '管理员', '2025-03-25 16:18:56', '管理员', '2025-03-25 16:18:56', 5, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (130, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '2', '生料带', NULL, '卷', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (131, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '2', '线管PVC315-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (132, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '2', '直接-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (133, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '2', '锁扣-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (134, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '2', '管卡-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (135, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '2', '膨胀管', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (136, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '3', '水泥', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (137, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '3', '细沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (138, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '3', '粗沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (139, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '3', '瓜子片', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (140, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '3', '246石子', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (141, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '3', '95红砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (142, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '3', '多孔砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (143, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '4', '石膏线', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (144, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '4', '石膏板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (145, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '4', '水泥板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (146, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (147, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (148, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (149, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (150, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (151, '0', '管理员', '2025-03-25 16:19:43', '管理员', '2025-03-25 16:19:43', 6, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (152, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '2', '生料带', NULL, '卷', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (153, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '2', '线管PVC315-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (154, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '2', '直接-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (155, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '2', '锁扣-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (156, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '2', '管卡-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (157, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '2', '膨胀管', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (158, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '3', '水泥', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (159, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '3', '细沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (160, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '3', '粗沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (161, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '3', '瓜子片', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (162, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '3', '246石子', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (163, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '3', '95红砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (164, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '3', '多孔砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (165, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '4', '石膏线', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (166, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '4', '石膏板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (167, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '4', '水泥板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (168, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (169, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (170, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (171, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (172, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (173, '0', '管理员', '2025-03-25 16:20:41', '管理员', '2025-03-25 16:20:41', 7, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (174, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '2', '生料带', NULL, '卷', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (175, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '2', '线管PVC315-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (176, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '2', '直接-红', NULL, '根', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (177, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '2', '锁扣-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (178, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '2', '管卡-红', NULL, '个', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (179, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '2', '膨胀管', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (180, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '3', '水泥', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (181, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '3', '细沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (182, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '3', '粗沙', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (183, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '3', '瓜子片', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (184, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '3', '246石子', NULL, '包', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (185, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '3', '95红砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (186, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '3', '多孔砖', NULL, '块', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (187, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '4', '石膏线', NULL, '米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (188, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '4', '石膏板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (189, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '4', '水泥板', NULL, '张', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (190, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (191, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (192, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (193, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (194, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (195, '0', '管理员', '2025-03-25 16:22:22', '管理员', '2025-03-25 16:22:22', 8, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (196, '0', '管理员', '2025-03-25 16:22:41', '管理员', '2025-03-25 16:22:41', 9, '0', '施工保护', NULL, '套', '包工包料', 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (197, '0', '管理员', '2025-03-25 16:22:41', '管理员', '2025-03-25 16:22:41', 9, '0', '拆旧-拆墙', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (198, '0', '管理员', '2025-03-25 16:22:41', '管理员', '2025-03-25 16:22:41', 9, '0', '拆旧-客餐厅地板砖', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (199, '0', '管理员', '2025-03-25 16:22:41', '管理员', '2025-03-25 16:22:41', 9, '0', '砌墙粉墙-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (200, '0', '管理员', '2025-03-25 16:22:41', '管理员', '2025-03-25 16:22:41', 9, '0', '铲除墙面粉层-人工', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (201, '0', '管理员', '2025-03-25 16:22:41', '管理员', '2025-03-25 16:22:41', 9, '0', '全屋铲倒红砖+新粉', NULL, '间', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (202, '0', '管理员', '2025-03-25 16:22:41', '管理员', '2025-03-25 16:22:41', 9, '0', '黄墙绿地+3D放样+五线', NULL, '平方米', NULL, 0, 0, 0, 0, NULL);
INSERT INTO `biz_offer_item_set` VALUES (203, '0', '管理员', '2025-03-25 16:22:41', '管理员', '2025-03-25 16:22:41', 9, '0', '静音棉', NULL, '套', NULL, 0, 0, 0, 0, NULL);

-- ----------------------------
-- Table structure for biz_offer_item_standard
-- ----------------------------
DROP TABLE IF EXISTS `biz_offer_item_standard`;
CREATE TABLE `biz_offer_item_standard`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `house_id` bigint(0) NULL DEFAULT NULL COMMENT '房屋id',
  `item` varchar(22) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类目',
  `materials` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '材料',
  `price` double NULL DEFAULT 0 COMMENT '单价',
  `unit` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '单位',
  `specification` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格',
  `material_prediction` int(0) NULL DEFAULT 0 COMMENT '材料预估',
  `material_price` double NULL DEFAULT 0 COMMENT '材料价格',
  `manual_prediction` int(0) NULL DEFAULT 0 COMMENT '人工预估',
  `manual_price` double NULL DEFAULT 0 COMMENT '人工价格',
  `is_main` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '是否主材（0否、1是）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '智能报价_标准类目信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_offer_item_standard
-- ----------------------------
INSERT INTO `biz_offer_item_standard` VALUES (1, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '0', '施工保护', NULL, '套', '包工包料', 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (2, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '0', '拆旧-拆墙', NULL, '平方米', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (3, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '0', '拆旧-客餐厅地板砖', NULL, '平方米', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (4, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '0', '砌墙粉墙-人工', NULL, '平方米', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (5, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '0', '铲除墙面粉层-人工', NULL, '平方米', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (6, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '0', '全屋铲倒红砖+新粉', NULL, '间', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (7, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '0', '黄墙绿地+3D放样+五线', NULL, '平方米', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (8, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '0', '静音棉', NULL, '套', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (9, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '1', '水管+辅料', NULL, '米', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (10, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '2', '生料带', NULL, '卷', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (11, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '2', '线管PVC315-红', NULL, '根', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (12, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '2', '直接-红', NULL, '根', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (13, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '2', '锁扣-红', NULL, '个', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (14, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '2', '管卡-红', NULL, '个', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (15, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '2', '膨胀管', NULL, '包', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (16, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '3', '水泥', NULL, '包', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (17, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '3', '细沙', NULL, '包', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (18, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '3', '粗沙', NULL, '包', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (19, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '3', '瓜子片', NULL, '包', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (20, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '3', '246石子', NULL, '包', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (21, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '3', '95红砖', NULL, '块', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (22, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '3', '多孔砖', NULL, '块', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (23, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '4', '石膏线', NULL, '米', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (24, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '4', '石膏板', NULL, '张', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (25, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '4', '水泥板', NULL, '张', NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (26, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (27, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '4', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (28, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (29, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (30, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (31, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '5', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (32, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '6', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '1');
INSERT INTO `biz_offer_item_standard` VALUES (33, '0', 'admin', '2025-03-24 10:00:00', 'admin', '2025-03-24 10:00:00', NULL, '6', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '1');

-- ----------------------------
-- Table structure for biz_offer_rule_rate
-- ----------------------------
DROP TABLE IF EXISTS `biz_offer_rule_rate`;
CREATE TABLE `biz_offer_rule_rate`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `staircase_rate` double NULL DEFAULT NULL COMMENT '楼梯房得房率',
  `elevator_rate` double NULL DEFAULT NULL COMMENT '电梯房得房率',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '智能报价_得房率' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_offer_rule_rate
-- ----------------------------
INSERT INTO `biz_offer_rule_rate` VALUES (1, '0', '管理员', '2025-03-25 17:22:06', '管理员', '2025-03-25 17:47:37', 24, 23);

-- ----------------------------
-- Table structure for biz_offer_rule_rough
-- ----------------------------
DROP TABLE IF EXISTS `biz_offer_rule_rough`;
CREATE TABLE `biz_offer_rule_rough`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `begin_rate` double NULL DEFAULT NULL COMMENT '得房率范围_起',
  `end_rate` double NULL DEFAULT NULL COMMENT '得房率范围_止',
  `guest_set_id` bigint(0) NULL DEFAULT NULL COMMENT '客餐厅面积',
  `bedroom_num` int(0) NULL DEFAULT NULL COMMENT '卧室数量',
  `kitchen_set_id` bigint(0) NULL DEFAULT NULL COMMENT '厨房面积',
  `rest_num` int(0) NULL DEFAULT NULL COMMENT '卫生间数量',
  `balcony_num` int(0) NULL DEFAULT NULL COMMENT '阳台数量',
  `fitment_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '装修类型',
  `prepare_id` bigint(0) NULL DEFAULT NULL COMMENT '前期准备',
  `reserve_id` bigint(0) NULL DEFAULT NULL COMMENT '备选',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '智能报价_得房率' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of biz_offer_rule_rough
-- ----------------------------
INSERT INTO `biz_offer_rule_rough` VALUES (2, '0', '管理员', '2025-03-25 17:22:06', '管理员', '2025-03-25 17:47:37', 33, 44, 7, NULL, NULL, 0, 0, '2', 4, NULL);

-- ----------------------------
-- Table structure for biz_offer_rule_rough_detail
-- ----------------------------
DROP TABLE IF EXISTS `biz_offer_rule_rough_detail`;
CREATE TABLE `biz_offer_rule_rough_detail`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `rough_id` bigint(0) NULL DEFAULT NULL COMMENT '报价id',
  `set_id` bigint(0) NULL DEFAULT NULL COMMENT '面积',
  `house_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '房间类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '智能报价_粗报价详细设置' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for biz_project_info
-- ----------------------------
DROP TABLE IF EXISTS `biz_project_info`;
CREATE TABLE `biz_project_info`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `project_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '项目编号',
  `project_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '项目名称',
  `house_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '户型',
  `client_id` bigint(0) NULL DEFAULT NULL COMMENT '客户id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '管家',
  `team_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '施工团队',
  `start_date` date NULL DEFAULT NULL COMMENT '项目工期A',
  `end_date` date NULL DEFAULT NULL COMMENT '项目工期B',
  `address` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '地址',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '状态',
  `house_area` double NULL DEFAULT NULL COMMENT '房屋面积',
  `fitment_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '装修类型',
  `fitment_style` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '装修风格',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '项目描述',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '项目管理' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `table_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代码生成业务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (1, 'biz_behavior_case_vs_staistics', '用户行为统计_装修案例浏览量和分享量统计', NULL, NULL, 'BizBehaviorCaseVsStaistics', 'crud', '', 'com.soft863.system', 'system', 'staistics', '用户行为统计_装修案例浏览量和分享量统计', 'soft863', '0', '/', NULL, 'admin', '2025-03-25 10:24:32', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (2, 'biz_behavior_hot_staistics', '用户行为统计_热门功能统计', NULL, NULL, 'BizBehaviorHotStaistics', 'crud', '', 'com.soft863.system', 'system', 'staistics', '用户行为统计_热门功能统计', 'soft863', '0', '/', NULL, 'admin', '2025-03-25 10:24:33', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (3, 'biz_behavior_offer_ds_staistics', '用户行为统计_装修报价使用量统计', NULL, NULL, 'BizBehaviorOfferDsStaistics', 'crud', '', 'com.soft863.system', 'system', 'staistics', '用户行为统计_装修报价使用量统计', 'soft863', '0', '/', NULL, 'admin', '2025-03-25 10:24:33', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (4, 'biz_behavior_offer_staistics', '用户行为统计_装修报价使用量统计', NULL, NULL, 'BizBehaviorOfferStaistics', 'crud', '', 'com.soft863.system', 'system', 'staistics', '用户行为统计_装修报价使用量统计', 'soft863', '0', '/', NULL, 'admin', '2025-03-25 10:24:34', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (5, 'biz_behavior_product_deal_staistics', '用户行为统计_商品成交金额', NULL, NULL, 'BizBehaviorProductDealStaistics', 'crud', '', 'com.soft863.system', 'system', 'staistics', '用户行为统计_商品成交金额', 'soft863', '0', '/', NULL, 'admin', '2025-03-25 10:24:34', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (6, 'biz_behavior_product_order_staistics', '用户行为统计_商品下单量', NULL, NULL, 'BizBehaviorProductOrderStaistics', 'crud', '', 'com.soft863.system', 'system', 'staistics', '用户行为统计_商品下单量', 'soft863', '0', '/', NULL, 'admin', '2025-03-25 10:24:35', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (7, 'biz_fitment_team', '装修团队', NULL, NULL, 'BizFitmentTeam', 'crud', 'element-plus', 'com.soft863.biz', 'biz', 'team', '装修团队', 'tianyakun', '0', '/', '{}', 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12', NULL);
INSERT INTO `gen_table` VALUES (9, 'wx_client_offer_item', '小程序_客户获取报价记录', NULL, NULL, 'WxClientOfferItem', 'crud', '', 'com.soft863.system', 'system', 'item', '小程序_客户获取报价记录', 'soft863', '0', '/', NULL, 'admin', '2025-03-25 11:09:15', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (10, 'wx_client_offer_item_detail', '小程序_客户获取报价记录详情', NULL, NULL, 'WxClientOfferItemDetail', 'crud', '', 'com.soft863.system', 'system', 'detail', '小程序_客户获取报价记录详情', 'soft863', '0', '/', NULL, 'admin', '2025-03-25 11:09:15', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (11, 'biz_fitment_team_member', '装修团队成员', NULL, NULL, 'BizFitmentTeamMember', 'crud', '', 'com.soft863.biz', 'biz', 'member', '装修团队成员', 'tianyakun', '0', '/', NULL, 'admin', '2025-03-25 11:20:09', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (12, 'biz_auxiliary_material_classification', '辅材分类', NULL, NULL, 'BizAuxiliaryMaterialClassification', 'crud', '', 'com.soft863.biz', 'biz', 'classification', '辅材分类', 'tianyakun', '0', '/', NULL, 'admin', '2025-03-25 16:45:46', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (14, 'biz_auxiliary_material', '辅材', NULL, NULL, 'BizAuxiliaryMaterial', 'crud', '', 'com.soft863.biz', 'biz', 'material', '辅材', 'tianyakun', '0', '/', NULL, 'admin', '2025-03-27 09:16:37', '', NULL, NULL);

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `column_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint(0) NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 149 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (1, 1, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 10:24:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (2, 1, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 10:24:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (3, 1, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 10:24:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (4, 1, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 10:24:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (5, 1, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 10:24:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (6, 1, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 10:24:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (7, 1, 'use_num', '使用量', 'int', 'Long', 'useNum', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 10:24:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (8, 1, 'type', '类型', 'varchar(100)', 'String', 'type', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 8, 'admin', '2025-03-25 10:24:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (9, 2, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (10, 2, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (11, 2, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (12, 2, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (13, 2, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (14, 2, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (15, 2, 'use_num', '使用量', 'int', 'Long', 'useNum', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (16, 2, 'functional_type', '功能类型', 'varchar(100)', 'String', 'functionalType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 8, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (17, 3, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (18, 3, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (19, 3, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (20, 3, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (21, 3, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 10:24:33', '', NULL);
INSERT INTO `gen_table_column` VALUES (22, 3, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (23, 3, 'use_num', '使用量', 'int', 'Long', 'useNum', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (24, 3, 'type', '类型', 'varchar(100)', 'String', 'type', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 8, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (25, 4, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (26, 4, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (27, 4, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (28, 4, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (29, 4, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (30, 4, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (31, 4, 'use_num', '使用量', 'int', 'Long', 'useNum', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (32, 5, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (33, 5, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 10:24:34', '', NULL);
INSERT INTO `gen_table_column` VALUES (34, 5, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (35, 5, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (36, 5, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (37, 5, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (38, 5, 'deal_quantity', '成交金额', 'double', 'Long', 'dealQuantity', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (39, 6, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (40, 6, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (41, 6, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (42, 6, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 10:24:35', '', NULL);
INSERT INTO `gen_table_column` VALUES (43, 6, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 10:24:36', '', NULL);
INSERT INTO `gen_table_column` VALUES (44, 6, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 10:24:36', '', NULL);
INSERT INTO `gen_table_column` VALUES (45, 6, 'order_num', '下单量', 'int', 'Long', 'orderNum', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 10:24:36', '', NULL);
INSERT INTO `gen_table_column` VALUES (46, 7, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (47, 7, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (48, 7, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (49, 7, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (50, 7, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (51, 7, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (52, 7, 'team_name', '团队名称', 'varchar(100)', 'String', 'teamName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (53, 7, 'leader_id', '工头id', 'bigint', 'Long', 'leaderId', '0', '0', '0', '1', '1', '0', '0', 'EQ', 'input', '', 8, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (54, 7, 'collect_count', '收藏数量', 'int', 'Long', 'collectCount', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 9, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (55, 7, 'logo', 'logo文件url', 'varchar(100)', 'String', 'logo', '0', '0', '0', '1', '1', '0', '0', 'EQ', 'input', '', 10, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (56, 7, 'status', '状态 0正常 1停用', 'varchar(100)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 11, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (57, 7, 'team_introduction', '团队简介', 'varchar(1000)', 'String', 'teamIntroduction', '0', '0', '0', '1', '1', '0', '0', 'EQ', 'textarea', '', 12, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (58, 7, 'member_count', '工人数量', 'int', 'Long', 'memberCount', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 13, 'admin', '2025-03-25 10:53:29', '', '2025-03-25 10:55:12');
INSERT INTO `gen_table_column` VALUES (66, 9, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (67, 9, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (68, 9, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (69, 9, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (70, 9, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (71, 9, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (72, 9, 'item', '类目', 'varchar(22)', 'String', 'item', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (73, 9, 'materials', '材料', 'varchar(100)', 'String', 'materials', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (74, 9, 'main_quantity', '主材合计', 'double', 'Long', 'mainQuantity', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (75, 9, 'auxiliary_quantity', '辅材合计', 'double', 'Long', 'auxiliaryQuantity', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (76, 9, 'labour_quantity', '人工合计', 'double', 'Long', 'labourQuantity', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (77, 9, 'total_quantity', '总计', 'double', 'Long', 'totalQuantity', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (78, 10, 'id', '用户ID', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (79, 10, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (80, 10, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (81, 10, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (82, 10, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (83, 10, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (84, 10, 'item', '类目', 'varchar(22)', 'String', 'item', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (85, 10, 'materials', '材料', 'varchar(100)', 'String', 'materials', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (86, 10, 'price', '单价', 'double', 'Long', 'price', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (87, 10, 'unit', '单位', 'varchar(100)', 'String', 'unit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (88, 10, 'specification', '规格', 'varchar(100)', 'String', 'specification', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (89, 10, 'material_prediction', '材料预估', 'int', 'Long', 'materialPrediction', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (90, 10, 'material_price', '材料价格', 'double', 'Long', 'materialPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (91, 10, 'manual_prediction', '人工预估', 'int', 'Long', 'manualPrediction', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 14, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (92, 10, 'manual_price', '人工价格', 'double', 'Long', 'manualPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (93, 10, 'is_select', '是否选中（0、否 1、是）', 'varchar(100)', 'String', 'isSelect', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 16, 'admin', '2025-03-25 11:09:15', '', NULL);
INSERT INTO `gen_table_column` VALUES (94, 11, 'id', '主键', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 11:20:09', '', NULL);
INSERT INTO `gen_table_column` VALUES (95, 11, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 11:20:09', '', NULL);
INSERT INTO `gen_table_column` VALUES (96, 11, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 11:20:09', '', NULL);
INSERT INTO `gen_table_column` VALUES (97, 11, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 11:20:09', '', NULL);
INSERT INTO `gen_table_column` VALUES (98, 11, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 11:20:09', '', NULL);
INSERT INTO `gen_table_column` VALUES (99, 11, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 11:20:10', '', NULL);
INSERT INTO `gen_table_column` VALUES (100, 11, 'user_id', '成员id', 'bigint', 'Long', 'userId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 11:20:10', '', NULL);
INSERT INTO `gen_table_column` VALUES (101, 11, 'team_id', '团队id', 'bigint', 'Long', 'teamId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2025-03-25 11:20:10', '', NULL);
INSERT INTO `gen_table_column` VALUES (102, 12, 'id', '主键', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-25 16:45:46', '', NULL);
INSERT INTO `gen_table_column` VALUES (103, 12, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-25 16:45:46', '', NULL);
INSERT INTO `gen_table_column` VALUES (104, 12, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-25 16:45:46', '', NULL);
INSERT INTO `gen_table_column` VALUES (105, 12, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-25 16:45:46', '', NULL);
INSERT INTO `gen_table_column` VALUES (106, 12, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-25 16:45:47', '', NULL);
INSERT INTO `gen_table_column` VALUES (107, 12, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-25 16:45:47', '', NULL);
INSERT INTO `gen_table_column` VALUES (108, 12, 'level', '层级 最高为1', 'int', 'Long', 'level', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-03-25 16:45:47', '', NULL);
INSERT INTO `gen_table_column` VALUES (109, 12, 'parent_id', '父级id 默认-1', 'bigint', 'Long', 'parentId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2025-03-25 16:45:47', '', NULL);
INSERT INTO `gen_table_column` VALUES (110, 12, 'classification_name', '分类名称', 'varchar(100)', 'String', 'classificationName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2025-03-25 16:45:47', '', NULL);
INSERT INTO `gen_table_column` VALUES (111, 12, 'status', '状态 0正常 1停用', 'varchar(100)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 10, 'admin', '2025-03-25 16:45:47', '', NULL);
INSERT INTO `gen_table_column` VALUES (130, 14, 'id', '主键', 'bigint', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-03-27 09:16:37', '', NULL);
INSERT INTO `gen_table_column` VALUES (131, 14, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (132, 14, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 3, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (133, 14, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 4, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (134, 14, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (135, 14, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (136, 14, 'auxiliary_material_name', '辅材名称', 'varchar(100)', 'String', 'auxiliaryMaterialName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (137, 14, 'status', '状态 0下架 1上架', 'varchar(100)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 8, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (138, 14, 'auxiliary_material_no', '辅材编号', 'varchar(100)', 'String', 'auxiliaryMaterialNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (139, 14, 'selection_type_id', '采购选材id', 'bigint', 'Long', 'selectionTypeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (140, 14, 'classification_id', '分类id', 'bigint', 'Long', 'classificationId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (141, 14, 'brand', '品牌', 'varchar(100)', 'String', 'brand', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (142, 14, 'price', '销售价', 'decimal(14,2)', 'BigDecimal', 'price', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (143, 14, 'sales', '销量', 'bigint', 'Long', 'sales', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 14, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (144, 14, 'stocks', '库存量', 'bigint', 'Long', 'stocks', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (145, 14, 'model', '型号', 'varchar(100)', 'String', 'model', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 16, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (146, 14, 'specification', '规格', 'varchar(100)', 'String', 'specification', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 17, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (147, 14, 'supplier_id', '供应商id', 'bigint', 'Long', 'supplierId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 18, 'admin', '2025-03-27 09:16:38', '', NULL);
INSERT INTO `gen_table_column` VALUES (148, 14, 'supplier_user_id', '供应商userId', 'bigint', 'Long', 'supplierUserId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 19, 'admin', '2025-03-27 09:16:38', '', NULL);

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `config_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '参数配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2025-03-24 20:18:04', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2025-03-24 20:18:04', '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2025-03-24 20:18:04', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'true', 'Y', 'admin', '2025-03-24 20:18:04', '', NULL, '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2025-03-24 20:18:04', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2025-03-24 20:18:04', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `dept_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint(0) NULL DEFAULT 0 COMMENT '父部门id',
  `ancestors` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '部门名称',
  `order_num` int(0) NULL DEFAULT 0 COMMENT '显示顺序',
  `leader` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '部门表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '若依科技', 0, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '深圳总公司', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '长沙分公司', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '研发部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '市场部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '市场部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);
INSERT INTO `sys_dept` VALUES (109, 102, '0,100,102', '财务部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `dict_code` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int(0) NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 156 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '字典数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (100, 1, '新中式', '1', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:26:49', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (101, 2, '现代风', '2', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:27:10', 'admin', '2025-03-19 16:31:29', NULL);
INSERT INTO `sys_dict_data` VALUES (102, 3, '轻奢风', '3', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:27:21', 'admin', '2025-03-19 16:31:33', NULL);
INSERT INTO `sys_dict_data` VALUES (103, 4, '北欧风', '4', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:28:04', 'admin', '2025-03-19 16:31:38', NULL);
INSERT INTO `sys_dict_data` VALUES (104, 5, '简约风', '5', 'fitment_style', '', 'default', 'N', '0', 'admin', '2025-03-19 16:28:38', 'admin', '2025-03-19 16:31:41', NULL);
INSERT INTO `sys_dict_data` VALUES (105, 6, '法式风', '6', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:29:05', 'admin', '2025-03-19 16:31:47', NULL);
INSERT INTO `sys_dict_data` VALUES (106, 7, '奶油风', '7', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:29:21', 'admin', '2025-03-19 16:31:54', NULL);
INSERT INTO `sys_dict_data` VALUES (107, 8, '原木风', '8', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:29:32', 'admin', '2025-03-19 16:31:57', NULL);
INSERT INTO `sys_dict_data` VALUES (108, 9, '日式风', '9', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:30:56', 'admin', '2025-03-19 16:32:01', NULL);
INSERT INTO `sys_dict_data` VALUES (109, 10, '侘寂风', '10', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:31:21', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (110, 11, '简欧风', '11', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:32:54', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (111, 12, '美式风', '12', 'fitment_style', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:33:17', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (112, 1, '旧房翻新', '1', 'fitment_type', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:34:20', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (113, 2, '毛坯装修', '2', 'fitment_type', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:34:32', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (114, 3, '局部改造', '3', 'fitment_type', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:34:41', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (115, 1, '电梯房', '1', 'is_elevator', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:36:57', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (116, 2, '楼梯房', '2', 'is_elevator', NULL, 'default', 'N', '0', 'admin', '2025-03-19 16:37:10', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (117, 0, '上架', '1', 'ques_type', NULL, 'default', 'N', '0', 'admin', '2025-03-20 09:39:42', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (118, 1, '下架', '0', 'ques_type', NULL, 'default', 'N', '0', 'admin', '2025-03-20 09:39:57', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (119, 1, '客厅', '1', 'guide_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 11:42:13', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (120, 2, '卧室', '2', 'guide_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 11:42:24', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (121, 3, '餐厅', '3', 'guide_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 11:42:48', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (122, 4, '厨房', '4', 'guide_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 11:42:59', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (123, 5, '阳台', '5', 'guide_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 11:43:13', 'admin', '2025-03-21 11:43:45', NULL);
INSERT INTO `sys_dict_data` VALUES (124, 6, '卫生间', '6', 'guide_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 11:43:57', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (125, 7, '书房', '7', 'guide_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 11:44:16', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (126, 1, '待审核', '1', 'qualification_audit_status', NULL, 'default', 'N', '0', 'admin', '2025-03-21 15:59:13', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (127, 2, '已审核', '2', 'qualification_audit_status', NULL, 'default', 'N', '0', 'admin', '2025-03-21 15:59:44', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (128, 3, '未通过', '3', 'qualification_audit_status', NULL, 'default', 'N', '0', 'admin', '2025-03-21 16:00:27', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (129, 1, '正常', '1', 'supplier_operating_status', NULL, 'default', 'N', '0', 'admin', '2025-03-21 16:04:01', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (130, 2, '停业', '2', 'supplier_operating_status', NULL, 'default', 'N', '0', 'admin', '2025-03-21 16:04:12', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (131, 3, '歇业', '3', 'supplier_operating_status', NULL, 'default', 'N', '0', 'admin', '2025-03-21 16:04:26', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (132, 4, '吊销', '4', 'supplier_operating_status', NULL, 'default', 'N', '0', 'admin', '2025-03-21 16:04:40', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (133, 5, '注销', '5', 'supplier_operating_status', NULL, 'default', 'N', '0', 'admin', '2025-03-21 16:04:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (136, 1, '用户协议', '1', 'exemption_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 19:25:36', 'admin', '2025-03-21 19:26:09', NULL);
INSERT INTO `sys_dict_data` VALUES (137, 2, '隐私协议', '2', 'exemption_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 19:25:48', 'admin', '2025-03-21 19:26:15', NULL);
INSERT INTO `sys_dict_data` VALUES (138, 3, '供应商入驻协议', '3', 'exemption_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 19:26:04', 'admin', '2025-03-21 19:26:21', NULL);
INSERT INTO `sys_dict_data` VALUES (139, 4, '设计师签约协议', '4', 'exemption_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 19:27:27', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (140, 5, '设计师预约须知', '5', 'exemption_type', NULL, 'default', 'N', '0', 'admin', '2025-03-21 19:27:41', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (141, 0, '前期准备', '0', 'offer_house_set', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:42:40', 'admin', '2025-03-22 12:43:59', NULL);
INSERT INTO `sys_dict_data` VALUES (142, 1, '客餐厅', '1', 'offer_house_set', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:43:31', 'admin', '2025-03-22 12:44:03', NULL);
INSERT INTO `sys_dict_data` VALUES (143, 2, '卧室', '2', 'offer_house_set', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:44:17', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (144, 3, '厨房', '3', 'offer_house_set', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:44:31', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (145, 4, '卫生间', '4', 'offer_house_set', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:44:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (146, 5, '阳台', '5', 'offer_house_set', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:45:06', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (147, 6, '备选', '6', 'offer_house_set', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:45:20', 'admin', '2025-03-25 15:03:38', NULL);
INSERT INTO `sys_dict_data` VALUES (148, 0, '前期准备', '0', 'offer_item', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:47:15', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (149, 1, '水', '1', 'offer_item', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:47:26', 'admin', '2025-03-25 14:51:10', NULL);
INSERT INTO `sys_dict_data` VALUES (150, 2, '电工', '2', 'offer_item', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:47:39', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (151, 3, '泥工', '3', 'offer_item', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:47:53', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (152, 4, '木工', '4', 'offer_item', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:48:05', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (153, 5, '油漆', '5', 'offer_item', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:48:18', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (154, 6, '备选', '6', 'offer_item', NULL, 'default', 'N', '0', 'admin', '2025-03-22 12:48:27', 'admin', '2025-03-24 14:06:51', NULL);
INSERT INTO `sys_dict_data` VALUES (155, 0, '正常', '0', 'team_status', NULL, 'default', 'N', '0', 'admin', '2025-03-25 16:21:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (156, 1, '停用', '1', 'team_status', NULL, 'default', 'N', '0', 'admin', '2025-03-25 16:22:03', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 112 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '字典类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2025-03-19 16:08:23', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (100, '装修风格', 'fitment_style', '0', 'admin', '2025-03-19 16:25:29', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (101, '装修类型', 'fitment_type', '0', 'admin', '2025-03-19 16:34:01', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (102, '是否电梯房', 'is_elevator', '0', 'admin', '2025-03-19 16:35:25', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (103, '常见问题状态', 'ques_type', '0', 'admin', '2025-03-20 09:37:13', 'admin', '2025-03-20 09:40:10', NULL);
INSERT INTO `sys_dict_type` VALUES (104, '指南类型', 'guide_type', '0', 'admin', '2025-03-21 11:41:08', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (105, '资质审核状态', 'qualification_audit_status', '0', 'admin', '2025-03-21 15:58:49', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (106, '供应商经营状态', 'supplier_operating_status', '0', 'admin', '2025-03-21 16:02:29', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (108, '免责设置', 'exemption_type', '0', 'admin', '2025-03-21 19:25:14', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (109, '智能报价参数设置', 'offer_house_set', '0', 'admin', '2025-03-22 12:42:00', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (110, '智能报价类目', 'offer_item', '0', 'admin', '2025-03-22 12:46:00', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (112, '装修团队状态', 'team_status', '0', 'admin', '2025-03-25 16:20:35', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job`  (
  `job_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '备注信息',
  PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '定时任务调度表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2025-03-24 20:18:04', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2025-03-24 20:18:04', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2025-03-24 20:18:04', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log`  (
  `job_log_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '日志信息',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '异常信息',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_liability_exemption
-- ----------------------------
DROP TABLE IF EXISTS `sys_liability_exemption`;
CREATE TABLE `sys_liability_exemption`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `context` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '文本域',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '责任声明' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `info_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '用户账号',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '提示消息',
  `login_time` datetime(0) NULL DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE,
  INDEX `idx_sys_logininfor_s`(`status`) USING BTREE,
  INDEX `idx_sys_logininfor_lt`(`login_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 141 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统访问记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (100, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2025-03-25 09:08:16');
INSERT INTO `sys_logininfor` VALUES (101, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码已失效', '2025-03-25 09:19:43');
INSERT INTO `sys_logininfor` VALUES (102, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '1', '验证码已失效', '2025-03-25 09:33:38');
INSERT INTO `sys_logininfor` VALUES (103, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '1', '验证码已失效', '2025-03-25 09:40:11');
INSERT INTO `sys_logininfor` VALUES (104, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-03-25 09:40:15');
INSERT INTO `sys_logininfor` VALUES (105, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-25 10:01:08');
INSERT INTO `sys_logininfor` VALUES (106, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2025-03-25 10:01:47');
INSERT INTO `sys_logininfor` VALUES (107, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-25 10:03:56');
INSERT INTO `sys_logininfor` VALUES (108, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '退出成功', '2025-03-25 10:49:22');
INSERT INTO `sys_logininfor` VALUES (109, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-03-25 10:49:42');
INSERT INTO `sys_logininfor` VALUES (110, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2025-03-25 14:42:19');
INSERT INTO `sys_logininfor` VALUES (111, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-25 14:42:37');
INSERT INTO `sys_logininfor` VALUES (112, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '退出成功', '2025-03-25 14:50:02');
INSERT INTO `sys_logininfor` VALUES (113, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-03-25 14:51:00');
INSERT INTO `sys_logininfor` VALUES (114, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '退出成功', '2025-03-25 15:13:07');
INSERT INTO `sys_logininfor` VALUES (115, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-03-25 15:14:16');
INSERT INTO `sys_logininfor` VALUES (116, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '退出成功', '2025-03-25 18:14:29');
INSERT INTO `sys_logininfor` VALUES (117, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-03-25 18:14:38');
INSERT INTO `sys_logininfor` VALUES (118, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-03-26 09:11:52');
INSERT INTO `sys_logininfor` VALUES (119, 'admin', '192.168.1.61', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 09:11:56');
INSERT INTO `sys_logininfor` VALUES (120, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2025-03-26 11:28:30');
INSERT INTO `sys_logininfor` VALUES (121, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 11:30:36');
INSERT INTO `sys_logininfor` VALUES (122, 'admin', '192.168.1.61', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 11:46:45');
INSERT INTO `sys_logininfor` VALUES (123, 'admin', '192.168.1.8', '内网IP', 'Chrome 12', 'Windows 10', '1', '验证码错误', '2025-03-26 11:47:27');
INSERT INTO `sys_logininfor` VALUES (124, 'admin', '192.168.1.8', '内网IP', 'Chrome 12', 'Windows 10', '1', '验证码错误', '2025-03-26 11:47:34');
INSERT INTO `sys_logininfor` VALUES (125, 'admin', '192.168.1.8', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2025-03-26 11:47:44');
INSERT INTO `sys_logininfor` VALUES (126, 'admin', '192.168.1.61', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2025-03-26 12:01:33');
INSERT INTO `sys_logininfor` VALUES (127, 'admin', '192.168.1.61', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 12:01:39');
INSERT INTO `sys_logininfor` VALUES (128, 'admin', '192.168.1.61', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 14:09:05');
INSERT INTO `sys_logininfor` VALUES (129, 'admin', '192.168.1.61', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 14:42:24');
INSERT INTO `sys_logininfor` VALUES (130, 'admin', '192.168.1.8', '内网IP', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-03-26 15:07:13');
INSERT INTO `sys_logininfor` VALUES (131, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码已失效', '2025-03-26 15:44:07');
INSERT INTO `sys_logininfor` VALUES (132, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码错误', '2025-03-26 15:44:12');
INSERT INTO `sys_logininfor` VALUES (133, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码错误', '2025-03-26 15:44:16');
INSERT INTO `sys_logininfor` VALUES (134, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 15:44:20');
INSERT INTO `sys_logininfor` VALUES (135, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2025-03-26 17:43:32');
INSERT INTO `sys_logininfor` VALUES (136, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 17:45:21');
INSERT INTO `sys_logininfor` VALUES (137, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '退出成功', '2025-03-26 17:45:42');
INSERT INTO `sys_logininfor` VALUES (138, 'admin', '10.86.12.54', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-26 17:46:54');
INSERT INTO `sys_logininfor` VALUES (139, 'admin', '192.168.1.8', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2025-03-26 18:20:20');
INSERT INTO `sys_logininfor` VALUES (140, 'admin', '192.168.1.61', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-27 09:13:13');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint(0) NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int(0) NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '路由参数',
  `route_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '路由名称',
  `is_frame` int(0) NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` int(0) NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2044 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '菜单权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 14, 'system', NULL, '', '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:39:41', '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 15, 'monitor', NULL, '', '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:39:47', '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 16, 'tool', NULL, '', '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:39:53', '系统工具目录');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2025-03-24 20:18:01', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2025-03-24 20:18:01', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', '', 1, 0, 'C', '0', '1', 'system:dept:list', 'tree', 'admin', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:43:48', '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', '', 1, 0, 'C', '0', '1', 'system:post:list', 'post', 'admin', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:43:55', '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2025-03-24 20:18:02', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2025-03-24 20:18:02', 'admin', '2025-03-26 16:30:39', '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', '', 1, 0, 'C', '0', '1', 'system:notice:list', 'message', 'admin', '2025-03-24 20:18:02', 'admin', '2025-03-24 20:44:02', '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2025-03-24 20:18:02', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2025-03-24 20:18:02', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2025-03-24 20:18:02', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2025-03-24 20:18:02', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2025-03-24 20:18:02', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2025-03-24 20:18:02', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2025-03-24 20:18:02', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2025-03-24 20:18:02', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2025-03-24 20:18:02', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2025-03-24 20:18:02', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2025-03-24 20:18:02', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2025-03-24 20:18:02', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2025-03-24 20:18:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2000, '常见问题', 0, 7, 'question', 'question/index', NULL, '', 1, 0, 'C', '0', '0', 'ques:list', 'question', 'admin', '2025-03-24 20:37:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2001, '新增', 2000, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'ques:add', '#', 'admin', '2025-03-24 20:38:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2002, '编辑', 2000, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'ques:edit', '#', 'admin', '2025-03-24 20:38:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2003, '详情', 2000, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'ques:info', '#', 'admin', '2025-03-24 20:38:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2004, '装修指南', 0, 4, 'guide', 'guide/index', NULL, '', 1, 0, 'C', '0', '0', 'guide:list', 'guide', 'admin', '2025-03-24 20:41:05', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2005, '新增', 2004, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'guide:add', '#', 'admin', '2025-03-24 20:41:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2006, '编辑', 2004, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'guide:edit', '#', 'admin', '2025-03-24 20:41:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2007, '详情', 2004, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'guide:info', '#', 'admin', '2025-03-24 20:42:17', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2008, '启用/禁用', 2004, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'guide:status', '#', 'admin', '2025-03-24 20:42:54', 'admin', '2025-03-24 20:43:26', '');
INSERT INTO `sys_menu` VALUES (2009, '启用/禁用', 2000, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'ques:status', '#', 'admin', '2025-03-24 20:43:18', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2010, '小程序管理', 1, 4, 'wxchat', 'system/wxchat/index', NULL, '', 1, 0, 'C', '0', '0', 'system:wxchat:list', 'wechat', 'admin', '2025-03-24 20:46:03', 'admin', '2025-03-24 21:40:57', '');
INSERT INTO `sys_menu` VALUES (2011, '免责设置', 1, 7, 'exemption', 'system/exemption/index', NULL, '', 1, 0, 'C', '0', '0', 'system:exemption:list', 'log', 'admin', '2025-03-24 20:47:43', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2012, '智能报价管理', 0, 3, 'intelligentQuotation', NULL, NULL, '', 1, 0, 'M', '0', '0', NULL, 'build', 'admin', '2025-03-24 20:49:07', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2013, '参数管理', 2012, 1, 'argument', 'intelligentQuotation/argument/index', NULL, '', 1, 0, 'C', '0', '0', 'intelligentQuotation:argument:list', 'input', 'admin', '2025-03-24 20:50:25', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2014, '规则管理', 2012, 2, 'rules', 'intelligentQuotation/rules/index', NULL, '', 1, 0, 'C', '0', '0', 'intelligentQuotation:rules:list', 'skill', 'admin', '2025-03-24 20:51:28', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2015, '新增', 2013, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'intelligentQuotation:argument:add', '#', 'admin', '2025-03-24 20:52:05', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2016, '删除', 2013, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'intelligentQuotation:argument:del', '#', 'admin', '2025-03-24 20:52:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2017, '保存', 2013, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'intelligentQuotation:argument:save', '#', 'admin', '2025-03-24 20:54:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2018, '新增', 2014, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'intelligentQuotation:rules:add', '#', 'admin', '2025-03-24 20:55:14', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2019, '删除', 2014, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'intelligentQuotation:rules:del', '#', 'admin', '2025-03-24 20:55:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2020, '保存', 2014, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'intelligentQuotation:rules:save', '#', 'admin', '2025-03-24 20:55:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2021, '用户管理', 0, 13, 'person', NULL, NULL, '', 1, 0, 'M', '0', '0', NULL, 'peoples', 'admin', '2025-03-24 21:27:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2022, '供应商管理', 2021, 1, 'supplier', 'person/supplier/index', NULL, '', 1, 0, 'C', '0', '0', 'person:supplier:list', 'redis', 'admin', '2025-03-24 21:29:28', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2023, '客户管理', 2021, 2, 'user', 'person/user/index', NULL, '', 1, 0, 'C', '0', '0', 'person:user:list', 'user', 'admin', '2025-03-24 21:30:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2024, '服务人员管理', 2021, 3, 'client', 'person/client/index', NULL, '', 1, 0, 'C', '0', '0', 'person:client:list', 'people', 'admin', '2025-03-24 21:31:40', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2025, '新增', 2022, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:supplier:add', '#', 'admin', '2025-03-24 21:32:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2026, '禁用/启用', 2022, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:supplier:status', '#', 'admin', '2025-03-24 21:34:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2027, '详情', 2022, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:supplier:info', '#', 'admin', '2025-03-24 21:35:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2028, '初始化密码', 2022, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:supplier:initPass', '#', 'admin', '2025-03-24 21:35:47', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2029, '审核', 2022, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:supplier:audit', '#', 'admin', '2025-03-24 21:36:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2030, '新增', 2023, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:user:add', '#', 'admin', '2025-03-24 21:36:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2031, '导出', 2023, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:user:export', '#', 'admin', '2025-03-24 21:37:19', 'admin', '2025-03-24 21:38:22', '');
INSERT INTO `sys_menu` VALUES (2032, '禁用/启用', 2023, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:user:status', '#', 'admin', '2025-03-24 21:37:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2033, '编辑', 2023, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:user:edit', '#', 'admin', '2025-03-24 21:38:14', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2034, '重置密码', 2026, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:user:resetPwd', '#', 'admin', '2025-03-24 21:38:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2035, '禁用/启用', 2024, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'person:client:status', '#', 'admin', '2025-03-24 21:40:05', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2036, '合同管理', 0, 5, 'contract', 'contract/index', NULL, '', 1, 0, 'C', '0', '0', 'contract:list', 'documentation', 'admin', '2025-03-25 10:24:25', 'admin', '2025-03-26 18:20:24', '');
INSERT INTO `sys_menu` VALUES (2037, '装修团队管理', 0, 6, 'renovationTeam', 'renovationTeam/index', NULL, '', 1, 0, 'C', '0', '0', 'renovationTeam:list', 'size', 'admin', '2025-03-25 10:33:56', 'admin', '2025-03-26 18:20:31', '');
INSERT INTO `sys_menu` VALUES (2038, '新建合同', 2036, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'contract:add', '#', 'admin', '2025-03-25 10:45:08', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2039, '详情', 2036, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'contract:info', '#', 'admin', '2025-03-25 14:31:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2040, '新增装修团队', 2037, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'team:add', '#', 'admin', '2025-03-25 16:37:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2041, '辅材管理', 0, 9, 'aux', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'component', 'admin', '2025-03-25 21:12:45', 'admin', '2025-03-26 18:20:54', '');
INSERT INTO `sys_menu` VALUES (2042, '辅材管理', 2041, 1, 'materials', 'auxiliaryMaterials/materials/index', NULL, '', 1, 0, 'C', '0', '0', 'auxiliaryMaterials:materials:list', 'component', 'admin', '2025-03-25 21:14:26', 'admin', '2025-03-25 21:18:40', '');
INSERT INTO `sys_menu` VALUES (2043, '辅材分类管理', 2041, 2, 'classification', 'auxiliaryMaterials/classification/index', NULL, '', 1, 0, 'C', '0', '0', 'auxiliaryMaterials:classification:list', 'list', 'admin', '2025-03-26 14:45:16', 'admin', '2025-03-26 14:45:31', '');

-- ----------------------------
-- Table structure for sys_menu_1
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu_1`;
CREATE TABLE `sys_menu_1`  (
  `menu_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint(0) NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int(0) NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '路由参数',
  `route_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '路由名称',
  `is_frame` int(0) NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` int(0) NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '菜单权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `notice_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公告标题',
  `notice_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` longblob NULL COMMENT '公告内容',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '通知公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1, '温馨提醒：2018-07-01 若依新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin', '2025-03-24 20:18:04', '', NULL, '管理员');
INSERT INTO `sys_notice` VALUES (2, '维护通知：2018-07-01 若依系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2025-03-24 20:18:04', '', NULL, '管理员');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '模块标题',
  `business_type` int(0) NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '请求方式',
  `operator_type` int(0) NULL DEFAULT 0 COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '返回参数',
  `status` int(0) NULL DEFAULT 0 COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime(0) NULL DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint(0) NULL DEFAULT 0 COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE,
  INDEX `idx_sys_oper_log_bt`(`business_type`) USING BTREE,
  INDEX `idx_sys_oper_log_s`(`status`) USING BTREE,
  INDEX `idx_sys_oper_log_ot`(`oper_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 375 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '操作日志记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (100, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"question/index\",\"createBy\":\"admin\",\"icon\":\"question\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"常见问题\",\"menuType\":\"C\",\"orderNum\":7,\"params\":{},\"parentId\":0,\"path\":\"question\",\"perms\":\"ques:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:37:31', 82);
INSERT INTO `sys_oper_log` VALUES (101, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"新增\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2000,\"perms\":\"ques:add\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:38:02', 47);
INSERT INTO `sys_oper_log` VALUES (102, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"编辑\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2000,\"perms\":\"ques:edit\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:38:19', 31);
INSERT INTO `sys_oper_log` VALUES (103, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"详情\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":2000,\"perms\":\"ques:info\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:38:52', 29);
INSERT INTO `sys_oper_log` VALUES (104, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createTime\":\"2025-03-24 20:18:01\",\"icon\":\"system\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1,\"menuName\":\"系统管理\",\"menuType\":\"M\",\"orderNum\":14,\"params\":{},\"parentId\":0,\"path\":\"system\",\"perms\":\"\",\"query\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:39:41', 32);
INSERT INTO `sys_oper_log` VALUES (105, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createTime\":\"2025-03-24 20:18:01\",\"icon\":\"monitor\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2,\"menuName\":\"系统监控\",\"menuType\":\"M\",\"orderNum\":15,\"params\":{},\"parentId\":0,\"path\":\"monitor\",\"perms\":\"\",\"query\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:39:48', 27);
INSERT INTO `sys_oper_log` VALUES (106, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createTime\":\"2025-03-24 20:18:01\",\"icon\":\"tool\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":3,\"menuName\":\"系统工具\",\"menuType\":\"M\",\"orderNum\":16,\"params\":{},\"parentId\":0,\"path\":\"tool\",\"perms\":\"\",\"query\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:39:53', 31);
INSERT INTO `sys_oper_log` VALUES (107, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"guide/index\",\"createBy\":\"admin\",\"icon\":\"guide\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"装修指南\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":0,\"path\":\"guide\",\"perms\":\"guide:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:41:05', 32);
INSERT INTO `sys_oper_log` VALUES (108, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"新增\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2004,\"perms\":\"guide:add\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:41:26', 30);
INSERT INTO `sys_oper_log` VALUES (109, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"编辑\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2004,\"perms\":\"guide:edit\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:41:46', 26);
INSERT INTO `sys_oper_log` VALUES (110, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"详情\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":2004,\"perms\":\"guide:info\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:42:17', 33);
INSERT INTO `sys_oper_log` VALUES (111, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"启用禁用\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":2004,\"perms\":\"guide:status\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:42:54', 16);
INSERT INTO `sys_oper_log` VALUES (112, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"启用/禁用\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":2000,\"perms\":\"ques:status\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:43:18', 17);
INSERT INTO `sys_oper_log` VALUES (113, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createTime\":\"2025-03-24 20:42:54\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2008,\"menuName\":\"启用/禁用\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":2004,\"path\":\"\",\"perms\":\"guide:status\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:43:26', 22);
INSERT INTO `sys_oper_log` VALUES (114, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"system/dept/index\",\"createTime\":\"2025-03-24 20:18:01\",\"icon\":\"tree\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":103,\"menuName\":\"部门管理\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":1,\"path\":\"dept\",\"perms\":\"system:dept:list\",\"query\":\"\",\"routeName\":\"\",\"status\":\"1\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:43:48', 29);
INSERT INTO `sys_oper_log` VALUES (115, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"system/post/index\",\"createTime\":\"2025-03-24 20:18:01\",\"icon\":\"post\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":104,\"menuName\":\"岗位管理\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":1,\"path\":\"post\",\"perms\":\"system:post:list\",\"query\":\"\",\"routeName\":\"\",\"status\":\"1\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:43:55', 16);
INSERT INTO `sys_oper_log` VALUES (116, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"system/notice/index\",\"createTime\":\"2025-03-24 20:18:02\",\"icon\":\"message\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":107,\"menuName\":\"通知公告\",\"menuType\":\"C\",\"orderNum\":8,\"params\":{},\"parentId\":1,\"path\":\"notice\",\"perms\":\"system:notice:list\",\"query\":\"\",\"routeName\":\"\",\"status\":\"1\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:44:03', 32);
INSERT INTO `sys_oper_log` VALUES (117, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"system/config/index\",\"createTime\":\"2025-03-24 20:18:02\",\"icon\":\"edit\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":106,\"menuName\":\"参数设置\",\"menuType\":\"C\",\"orderNum\":7,\"params\":{},\"parentId\":1,\"path\":\"config\",\"perms\":\"system:config:list\",\"query\":\"\",\"routeName\":\"\",\"status\":\"1\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:44:11', 32);
INSERT INTO `sys_oper_log` VALUES (118, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"system/wxchat/index\",\"createBy\":\"admin\",\"icon\":\"message\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"小程序管理\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":1,\"path\":\"wxchat\",\"perms\":\"system:wxchat:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:46:03', 30);
INSERT INTO `sys_oper_log` VALUES (119, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"system/exemption/index\",\"createBy\":\"admin\",\"icon\":\"log\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"免责设置\",\"menuType\":\"C\",\"orderNum\":7,\"params\":{},\"parentId\":1,\"path\":\"exemption\",\"perms\":\"system:exemption:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:47:43', 17);
INSERT INTO `sys_oper_log` VALUES (120, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"build\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"智能报价管理\",\"menuType\":\"M\",\"orderNum\":3,\"params\":{},\"parentId\":0,\"path\":\"intelligentQuotation\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:49:07', 26);
INSERT INTO `sys_oper_log` VALUES (121, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"intelligentQuotation/argument/index\",\"createBy\":\"admin\",\"icon\":\"input\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"参数管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2012,\"path\":\"argument\",\"perms\":\"intelligentQuotation:argument:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:50:25', 31);
INSERT INTO `sys_oper_log` VALUES (122, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"intelligentQuotation/rules/index\",\"createBy\":\"admin\",\"icon\":\"skill\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"规则管理\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2012,\"path\":\"rules\",\"perms\":\"intelligentQuotation:rules:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:51:28', 16);
INSERT INTO `sys_oper_log` VALUES (123, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"新增\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2013,\"perms\":\"intelligentQuotation:argument:add\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:52:05', 15);
INSERT INTO `sys_oper_log` VALUES (124, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"删除\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2013,\"perms\":\"intelligentQuotation:argument:del\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:52:26', 46);
INSERT INTO `sys_oper_log` VALUES (125, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"保存\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":2013,\"perms\":\"intelligentQuotation:argument:save\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:54:48', 16);
INSERT INTO `sys_oper_log` VALUES (126, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"新增\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2014,\"perms\":\"intelligentQuotation:rules:add\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:55:14', 30);
INSERT INTO `sys_oper_log` VALUES (127, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"删除\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2014,\"perms\":\"intelligentQuotation:rules:del\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:55:36', 14);
INSERT INTO `sys_oper_log` VALUES (128, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"保存\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":2014,\"perms\":\"intelligentQuotation:rules:save\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 20:55:50', 17);
INSERT INTO `sys_oper_log` VALUES (129, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"装修指南状态\",\"dictType\":\"ques_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:01:32', 47);
INSERT INTO `sys_oper_log` VALUES (130, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"上架\",\"dictSort\":0,\"dictType\":\"ques_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:02:05', 27);
INSERT INTO `sys_oper_log` VALUES (131, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"下架\",\"dictSort\":1,\"dictType\":\"ques_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:02:54', 26);
INSERT INTO `sys_oper_log` VALUES (132, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"装修指南类型\",\"dictType\":\"guide_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:03:22', 31);
INSERT INTO `sys_oper_log` VALUES (133, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"客厅\",\"dictSort\":0,\"dictType\":\"guide_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:03:44', 27);
INSERT INTO `sys_oper_log` VALUES (134, '字典数据', 2, 'com.soft863.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 21:03:44\",\"default\":false,\"dictCode\":102,\"dictLabel\":\"客厅\",\"dictSort\":0,\"dictType\":\"guide_type\",\"dictValue\":\"1\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:03:51', 27);
INSERT INTO `sys_oper_log` VALUES (135, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"卧室\",\"dictSort\":2,\"dictType\":\"guide_type\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:04:16', 31);
INSERT INTO `sys_oper_log` VALUES (136, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"餐厅\",\"dictSort\":3,\"dictType\":\"guide_type\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:04:26', 24);
INSERT INTO `sys_oper_log` VALUES (137, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"厨房\",\"dictSort\":4,\"dictType\":\"guide_type\",\"dictValue\":\"4\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:04:46', 34);
INSERT INTO `sys_oper_log` VALUES (138, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"阳台\",\"dictSort\":5,\"dictType\":\"guide_type\",\"dictValue\":\"5\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:04:56', 35);
INSERT INTO `sys_oper_log` VALUES (139, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"卫生间\",\"dictSort\":6,\"dictType\":\"guide_type\",\"dictValue\":\"6\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:05:06', 34);
INSERT INTO `sys_oper_log` VALUES (140, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"书房\",\"dictSort\":7,\"dictType\":\"guide_type\",\"dictValue\":\"7\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:05:27', 24);
INSERT INTO `sys_oper_log` VALUES (141, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"装修风格\",\"dictType\":\"fitment_style\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:18:09', 19);
INSERT INTO `sys_oper_log` VALUES (142, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"轻奢风\",\"dictSort\":1,\"dictType\":\"fitment_style\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:18:56', 31);
INSERT INTO `sys_oper_log` VALUES (143, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"奶油风\",\"dictSort\":2,\"dictType\":\"fitment_style\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:19:17', 19);
INSERT INTO `sys_oper_log` VALUES (144, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"原木风\",\"dictSort\":3,\"dictType\":\"fitment_style\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:19:35', 29);
INSERT INTO `sys_oper_log` VALUES (145, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"中古风\",\"dictSort\":4,\"dictType\":\"fitment_style\",\"dictValue\":\"4\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:19:58', 22);
INSERT INTO `sys_oper_log` VALUES (146, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"新中式\",\"dictSort\":5,\"dictType\":\"fitment_style\",\"dictValue\":\"5\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:20:08', 28);
INSERT INTO `sys_oper_log` VALUES (147, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"智能报价类型\",\"dictType\":\"offer_house_set\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:20:25', 20);
INSERT INTO `sys_oper_log` VALUES (148, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"北欧风\",\"dictSort\":6,\"dictType\":\"fitment_style\",\"dictValue\":\"6\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:20:25', 23);
INSERT INTO `sys_oper_log` VALUES (149, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"现代风\",\"dictSort\":7,\"dictType\":\"fitment_style\",\"dictValue\":\"7\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:20:33', 29);
INSERT INTO `sys_oper_log` VALUES (150, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"简约风\",\"dictSort\":8,\"dictType\":\"fitment_style\",\"dictValue\":\"8\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:20:44', 17);
INSERT INTO `sys_oper_log` VALUES (151, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"复古风\",\"dictSort\":9,\"dictType\":\"fitment_style\",\"dictValue\":\"9\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:20:54', 28);
INSERT INTO `sys_oper_log` VALUES (152, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"前期准备\",\"dictSort\":0,\"dictType\":\"offer_house_set\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:21:05', 30);
INSERT INTO `sys_oper_log` VALUES (153, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"美式风\",\"dictSort\":10,\"dictType\":\"fitment_style\",\"dictValue\":\"10\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:21:13', 24);
INSERT INTO `sys_oper_log` VALUES (154, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"客餐厅\",\"dictSort\":1,\"dictType\":\"offer_house_set\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:21:16', 18);
INSERT INTO `sys_oper_log` VALUES (155, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"卧室\",\"dictSort\":2,\"dictType\":\"offer_house_set\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:21:28', 27);
INSERT INTO `sys_oper_log` VALUES (156, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"法式风\",\"dictSort\":11,\"dictType\":\"fitment_style\",\"dictValue\":\"11\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:21:29', 30);
INSERT INTO `sys_oper_log` VALUES (157, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"厨房\",\"dictSort\":3,\"dictType\":\"offer_house_set\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:21:39', 19);
INSERT INTO `sys_oper_log` VALUES (158, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"日式风\",\"dictSort\":12,\"dictType\":\"fitment_style\",\"dictValue\":\"12\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:21:44', 28);
INSERT INTO `sys_oper_log` VALUES (159, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"卫生间\",\"dictSort\":4,\"dictType\":\"offer_house_set\",\"dictValue\":\"4\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:21:56', 29);
INSERT INTO `sys_oper_log` VALUES (160, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"侘寂风\",\"dictSort\":13,\"dictType\":\"fitment_style\",\"dictValue\":\"13\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:22:01', 30);
INSERT INTO `sys_oper_log` VALUES (161, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"阳台\",\"dictSort\":5,\"dictType\":\"offer_house_set\",\"dictValue\":\"5\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:22:08', 24);
INSERT INTO `sys_oper_log` VALUES (162, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"备选\",\"dictSort\":6,\"dictType\":\"offer_house_set\",\"dictValue\":\"6\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:22:21', 24);
INSERT INTO `sys_oper_log` VALUES (163, '字典类型', 2, 'com.soft863.web.controller.system.SysDictTypeController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 21:20:25\",\"dictId\":103,\"dictName\":\"智能报价分类类目\",\"dictType\":\"offer_house_set\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:22:49', 105);
INSERT INTO `sys_oper_log` VALUES (164, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"装修风格\",\"dictType\":\"fitment_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:23:32', 23);
INSERT INTO `sys_oper_log` VALUES (165, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"智能报价类目\",\"dictType\":\"offer_item\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:23:39', 18);
INSERT INTO `sys_oper_log` VALUES (166, '字典类型', 2, 'com.soft863.web.controller.system.SysDictTypeController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 21:23:32\",\"dictId\":104,\"dictName\":\"装修类型\",\"dictType\":\"fitment_type\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:23:52', 45);
INSERT INTO `sys_oper_log` VALUES (167, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"前期准备\",\"dictSort\":0,\"dictType\":\"offer_item\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:24:03', 25);
INSERT INTO `sys_oper_log` VALUES (168, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"旧房翻新\",\"dictSort\":1,\"dictType\":\"fitment_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:24:14', 18);
INSERT INTO `sys_oper_log` VALUES (169, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"水\",\"dictSort\":1,\"dictType\":\"offer_item\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:24:15', 30);
INSERT INTO `sys_oper_log` VALUES (170, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"电工\",\"dictSort\":2,\"dictType\":\"offer_item\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:24:24', 17);
INSERT INTO `sys_oper_log` VALUES (171, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"毛坯装修\",\"dictSort\":2,\"dictType\":\"fitment_type\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:24:26', 25);
INSERT INTO `sys_oper_log` VALUES (172, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"泥工\",\"dictSort\":3,\"dictType\":\"offer_item\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:24:34', 25);
INSERT INTO `sys_oper_log` VALUES (173, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"局部改造\",\"dictSort\":3,\"dictType\":\"fitment_type\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:24:38', 26);
INSERT INTO `sys_oper_log` VALUES (174, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"木工\",\"dictSort\":4,\"dictType\":\"offer_item\",\"dictValue\":\"4\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:24:47', 23);
INSERT INTO `sys_oper_log` VALUES (175, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"油漆\",\"dictSort\":5,\"dictType\":\"offer_item\",\"dictValue\":\"5\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:25:02', 32);
INSERT INTO `sys_oper_log` VALUES (176, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.8', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"备选\",\"dictSort\":6,\"dictType\":\"offer_item\",\"dictValue\":\"6\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:25:12', 24);
INSERT INTO `sys_oper_log` VALUES (177, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"有无电梯\",\"dictType\":\"is_elevator\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:25:20', 18);
INSERT INTO `sys_oper_log` VALUES (178, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"楼梯房\",\"dictSort\":1,\"dictType\":\"is_elevator\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:25:37', 34);
INSERT INTO `sys_oper_log` VALUES (179, '字典数据', 2, 'com.soft863.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 21:25:37\",\"default\":false,\"dictCode\":139,\"dictLabel\":\"楼梯房\",\"dictSort\":1,\"dictType\":\"is_elevator\",\"dictValue\":\"0\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:25:45', 27);
INSERT INTO `sys_oper_log` VALUES (180, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"电梯房\",\"dictSort\":1,\"dictType\":\"is_elevator\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:25:56', 21);
INSERT INTO `sys_oper_log` VALUES (181, '字典数据', 2, 'com.soft863.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 21:24:14\",\"default\":false,\"dictCode\":131,\"dictLabel\":\"水工\",\"dictSort\":1,\"dictType\":\"offer_item\",\"dictValue\":\"1\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:26:29', 24);
INSERT INTO `sys_oper_log` VALUES (182, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"peoples\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"用户管理\",\"menuType\":\"M\",\"orderNum\":13,\"params\":{},\"parentId\":0,\"path\":\"person\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:27:50', 34);
INSERT INTO `sys_oper_log` VALUES (183, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"项目状态\",\"dictType\":\"project_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:28:09', 22);
INSERT INTO `sys_oper_log` VALUES (184, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"未开始\",\"dictSort\":0,\"dictType\":\"project_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:28:24', 13);
INSERT INTO `sys_oper_log` VALUES (185, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"进行中\",\"dictSort\":1,\"dictType\":\"project_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:28:33', 30);
INSERT INTO `sys_oper_log` VALUES (186, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已完成\",\"dictSort\":2,\"dictType\":\"project_status\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:28:41', 15);
INSERT INTO `sys_oper_log` VALUES (187, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"person/supplier/index\",\"createBy\":\"admin\",\"icon\":\"redis\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"供应商管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2021,\"path\":\"supplier\",\"perms\":\"person:supplier:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:29:28', 17);
INSERT INTO `sys_oper_log` VALUES (188, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"person/user/index\",\"createBy\":\"admin\",\"icon\":\"user\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"客户管理\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2021,\"path\":\"user\",\"perms\":\"person:user:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:30:30', 14);
INSERT INTO `sys_oper_log` VALUES (189, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"审核状态\",\"dictType\":\"audit_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:30:57', 31);
INSERT INTO `sys_oper_log` VALUES (190, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待审核\",\"dictSort\":0,\"dictType\":\"audit_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:31:05', 23);
INSERT INTO `sys_oper_log` VALUES (191, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"未通过\",\"dictSort\":1,\"dictType\":\"audit_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:31:19', 26);
INSERT INTO `sys_oper_log` VALUES (192, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已通过\",\"dictSort\":2,\"dictType\":\"audit_status\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:31:31', 29);
INSERT INTO `sys_oper_log` VALUES (193, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"person/client/index\",\"createBy\":\"admin\",\"icon\":\"people\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"服务人员管理\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":2021,\"path\":\"client\",\"perms\":\"person:client:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:31:40', 18);
INSERT INTO `sys_oper_log` VALUES (194, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"新增\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2022,\"perms\":\"person:supplier:add\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:32:13', 16);
INSERT INTO `sys_oper_log` VALUES (195, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"经营状态\",\"dictType\":\"supplier_operating_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:32:42', 16);
INSERT INTO `sys_oper_log` VALUES (196, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"正常\",\"dictSort\":0,\"dictType\":\"supplier_operating_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:33:53', 29);
INSERT INTO `sys_oper_log` VALUES (197, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"歇业\",\"dictSort\":1,\"dictType\":\"supplier_operating_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:34:02', 22);
INSERT INTO `sys_oper_log` VALUES (198, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"停业\",\"dictSort\":3,\"dictType\":\"supplier_operating_status\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:34:12', 23);
INSERT INTO `sys_oper_log` VALUES (199, '字典数据', 2, 'com.soft863.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 21:34:02\",\"default\":false,\"dictCode\":148,\"dictLabel\":\"歇业\",\"dictSort\":2,\"dictType\":\"supplier_operating_status\",\"dictValue\":\"2\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:34:17', 17);
INSERT INTO `sys_oper_log` VALUES (200, '字典数据', 2, 'com.soft863.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 21:33:53\",\"default\":false,\"dictCode\":147,\"dictLabel\":\"正常\",\"dictSort\":1,\"dictType\":\"supplier_operating_status\",\"dictValue\":\"1\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:34:20', 30);
INSERT INTO `sys_oper_log` VALUES (201, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"禁用/启用\",\"menuType\":\"F\",\"orderNum\":5,\"params\":{},\"parentId\":2022,\"perms\":\"person:supplier:status\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:34:54', 24);
INSERT INTO `sys_oper_log` VALUES (202, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"详情\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2022,\"perms\":\"person:supplier:info\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:35:20', 25);
INSERT INTO `sys_oper_log` VALUES (203, '角色管理', 2, 'com.soft863.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createTime\":\"2025-03-24 20:18:01\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"majordomo\",\"roleName\":\"管家\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:35:21', 58);
INSERT INTO `sys_oper_log` VALUES (204, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"初始化密码\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":2022,\"perms\":\"person:supplier:initPass\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:35:47', 33);
INSERT INTO `sys_oper_log` VALUES (205, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"审核\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":2022,\"perms\":\"person:supplier:audit\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:36:11', 22);
INSERT INTO `sys_oper_log` VALUES (206, '角色管理', 1, 'com.soft863.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":100,\"roleKey\":\"architect\",\"roleName\":\"设计师\",\"roleSort\":3,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:36:19', 51);
INSERT INTO `sys_oper_log` VALUES (207, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"新增\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2023,\"perms\":\"person:user:add\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:36:56', 15);
INSERT INTO `sys_oper_log` VALUES (208, '角色管理', 1, 'com.soft863.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":101,\"roleKey\":\"foreman\",\"roleName\":\"团队负责人\",\"roleSort\":4,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:37:08', 41);
INSERT INTO `sys_oper_log` VALUES (209, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"导出\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2023,\"perms\":\"person:user:export\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:37:19', 26);
INSERT INTO `sys_oper_log` VALUES (210, '角色管理', 1, 'com.soft863.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":102,\"roleKey\":\"worker\",\"roleName\":\"工人\",\"roleSort\":5,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:37:30', 36);
INSERT INTO `sys_oper_log` VALUES (211, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"禁用/启用\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":2023,\"perms\":\"person:user:status\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:37:48', 16);
INSERT INTO `sys_oper_log` VALUES (212, '角色管理', 1, 'com.soft863.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":103,\"roleKey\":\"supplier\",\"roleName\":\"供应商\",\"roleSort\":6,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:38:11', 43);
INSERT INTO `sys_oper_log` VALUES (213, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"编辑\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2023,\"perms\":\"person:user:edit\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:38:14', 23);
INSERT INTO `sys_oper_log` VALUES (214, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createTime\":\"2025-03-24 21:37:19\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2031,\"menuName\":\"导出\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":2023,\"path\":\"\",\"perms\":\"person:user:export\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:38:22', 23);
INSERT INTO `sys_oper_log` VALUES (215, '角色管理', 1, 'com.soft863.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":104,\"roleKey\":\"operate\",\"roleName\":\"平台运营\",\"roleSort\":7,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:38:40', 35);
INSERT INTO `sys_oper_log` VALUES (216, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"重置密码\",\"menuType\":\"F\",\"orderNum\":5,\"params\":{},\"parentId\":2026,\"perms\":\"person:user:resetPwd\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:38:44', 24);
INSERT INTO `sys_oper_log` VALUES (217, '角色管理', 2, 'com.soft863.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createTime\":\"2025-03-24 21:38:40\",\"dataScope\":\"1\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2012,2013,2015,2016,2017,2014,2018,2019,2020,2004,2005,2006,2007,2008,2000,2001,2002,2003,2009,2021,2022,2025,2027,2028,2029,2026,2023,2030,2033,2032,2031,2024,1,101,1007,1008,1009,1010,1011,102,1012,1013,1014,1015,103,1016,1017,1018,1019,2010,104,1020,1021,1022,1023,1024,105,1025,1026,1027,1028,1029,106,1030,1031,1032,1033,1034,2011,107,1035,1036,1037,1038,108,500,1039,1040,1041,501,1042,1043,1044,1045],\"params\":{},\"roleId\":104,\"roleKey\":\"operate\",\"roleName\":\"平台运营\",\"roleSort\":7,\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:38:49', 73);
INSERT INTO `sys_oper_log` VALUES (218, '角色管理', 2, 'com.soft863.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createTime\":\"2025-03-24 21:38:11\",\"dataScope\":\"1\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2021,2022,2025,2027,2028,2029,2026,2034],\"params\":{},\"roleId\":103,\"roleKey\":\"supplier\",\"roleName\":\"供应商\",\"roleSort\":6,\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:38:57', 49);
INSERT INTO `sys_oper_log` VALUES (219, '角色管理', 2, 'com.soft863.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createTime\":\"2025-03-24 21:38:11\",\"dataScope\":\"1\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2021,2022,2025,2027,2028,2029,2026,2034],\"params\":{},\"roleId\":103,\"roleKey\":\"supplier\",\"roleName\":\"供应商\",\"roleSort\":6,\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:39:02', 57);
INSERT INTO `sys_oper_log` VALUES (220, '角色管理', 2, 'com.soft863.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createTime\":\"2025-03-24 21:36:19\",\"dataScope\":\"1\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2021,2024],\"params\":{},\"roleId\":100,\"roleKey\":\"architect\",\"roleName\":\"设计师\",\"roleSort\":3,\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:40:01', 52);
INSERT INTO `sys_oper_log` VALUES (221, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"禁用/启用\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2024,\"perms\":\"person:client:status\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:40:05', 24);
INSERT INTO `sys_oper_log` VALUES (222, '角色管理', 2, 'com.soft863.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '192.168.1.61', '内网IP', '{\"admin\":false,\"createTime\":\"2025-03-24 20:18:01\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2012,2013,2015,2016,2017,2014,2018,2019,2020,2004,2005,2006,2007,2008,2000,2001,2002,2003,2009,2021,2022,2025,2027,2028,2029,2026,2034,2023,2030,2033,2032,2031,2024,2035],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"majordomo\",\"roleName\":\"管家\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:40:10', 42);
INSERT INTO `sys_oper_log` VALUES (223, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"system/wxchat/index\",\"createTime\":\"2025-03-24 20:46:03\",\"icon\":\"wechat\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2010,\"menuName\":\"小程序管理\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":1,\"path\":\"wxchat\",\"perms\":\"system:wxchat:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-24 21:40:57', 21);
INSERT INTO `sys_oper_log` VALUES (224, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '127.0.0.1', '内网IP', '{\"bizContractFileList\":[{\"contractId\":2,\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:08:53\",\"fileName\":\"文件.pdf\",\"id\":2,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:08:53\",\"url\":\"/1212文件.pdf\"}],\"contactPhone\":\"15136166666\",\"contractCode\":\"合同编号\",\"contractName\":\"合同名称\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:08:53\",\"customerName\":\"客户名\",\"id\":2,\"params\":{},\"projectId\":1,\"signDate\":\"2025-03-24\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:08:53\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 09:08:55', 221);
INSERT INTO `sys_oper_log` VALUES (225, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"fileName\":\"文件.pdf\",\"params\":{},\"url\":\"/aa/文件.pdf\"}],\"contactPhone\":\"15136162147\",\"contractCode\":\"11-22\",\"contractName\":\"合同名称\",\"customerName\":\"客户名\",\"params\":{},\"signDate\":\"2025-03-24\"}', NULL, 1, '\r\n### Error querying database.  Cause: java.sql.SQLSyntaxErrorException: Unknown column \'t1.del_flag\' in \'where clause\'\r\n### The error may exist in file [E:\\arclightdecor\\arclight-decor-biz\\target\\classes\\mapper\\biz\\BizContractMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: select id, create_time, create_by, update_time, update_by, del_flag, contract_code, contract_name, project_id, sign_date, customer_name, contact_phone from biz_contract                WHERE  t1.del_flag = \'0\'              and contract_name=?\r\n### Cause: java.sql.SQLSyntaxErrorException: Unknown column \'t1.del_flag\' in \'where clause\'\n; bad SQL grammar []; nested exception is java.sql.SQLSyntaxErrorException: Unknown column \'t1.del_flag\' in \'where clause\'', '2025-03-25 09:30:07', 162);
INSERT INTO `sys_oper_log` VALUES (226, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"contractId\":3,\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:32:23\",\"fileName\":\"文件.pdf\",\"id\":3,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:32:23\",\"url\":\"/aa/文件.pdf\"}],\"contactPhone\":\"15136162147\",\"contractCode\":\"11-22\",\"contractName\":\"合同名称\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:32:23\",\"customerName\":\"客户名\",\"id\":3,\"params\":{},\"signDate\":\"2025-03-24\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:32:23\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 09:32:25', 552);
INSERT INTO `sys_oper_log` VALUES (227, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"contractId\":4,\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:32:38\",\"fileName\":\"文件.pdf\",\"id\":4,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:32:38\",\"url\":\"/aa/文件.pdf\"}],\"contactPhone\":\"15136162147\",\"contractCode\":\"11-22\",\"contractName\":\"合同名称\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:32:38\",\"customerName\":\"客户名\",\"id\":4,\"params\":{},\"signDate\":\"2025-03-24\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:32:38\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 09:32:40', 149);
INSERT INTO `sys_oper_log` VALUES (228, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"contractId\":5,\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:35:32\",\"fileName\":\"文件.pdf\",\"id\":5,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:35:32\",\"url\":\"/aa/文件.pdf\"}],\"contactPhone\":\"15136162147\",\"contractCode\":\"11-22\",\"contractName\":\"合同名称\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:35:32\",\"customerName\":\"客户名\",\"id\":5,\"params\":{},\"signDate\":\"2025-03-24\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:35:32\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 09:35:34', 136124);
INSERT INTO `sys_oper_log` VALUES (229, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"fileName\":\"文件.pdf\",\"params\":{},\"url\":\"/aa/文件.pdf\"}],\"contactPhone\":\"15136162147\",\"contractCode\":\"11-22\",\"contractName\":\"合同名称\",\"customerName\":\"客户名\",\"params\":{},\"signDate\":\"2025-03-24\"}', NULL, 1, '合同名称已存在', '2025-03-25 09:40:38', 8962);
INSERT INTO `sys_oper_log` VALUES (230, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"contractId\":6,\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:42:06\",\"fileName\":\"文件2.pdf\",\"id\":6,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:42:06\",\"url\":\"/aa/文件2.pdf\"}],\"contactPhone\":\"15136162148\",\"contractCode\":\"121-22\",\"contractName\":\"合同名称2\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:42:06\",\"customerName\":\"客户2名\",\"id\":6,\"params\":{},\"signDate\":\"2025-03-24\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:42:06\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 09:42:08', 166);
INSERT INTO `sys_oper_log` VALUES (231, '平台-合同管理', 2, 'com.soft863.web.controller.biz.BizContractController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"fileName\":\"文件.pdf\",\"params\":{},\"url\":\"/aa/文件.pdf\"}],\"contactPhone\":\"15136162147\",\"contractCode\":\"11-22\",\"contractName\":\"合同名称2\",\"customerName\":\"客户名\",\"id\":1,\"params\":{},\"signDate\":\"2025-03-24\"}', NULL, 1, '合同名称已存在', '2025-03-25 09:42:16', 40);
INSERT INTO `sys_oper_log` VALUES (232, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"contractId\":7,\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:42:38\",\"fileName\":\"文件2.pdf\",\"id\":7,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:42:38\",\"url\":\"/aa/文件2.pdf\"}],\"contactPhone\":\"15136162148\",\"contractCode\":\"121-22\",\"contractName\":\"合同名称3\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:42:38\",\"customerName\":\"客户2名\",\"id\":7,\"params\":{},\"signDate\":\"2025-03-24\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:42:38\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 09:42:39', 132);
INSERT INTO `sys_oper_log` VALUES (233, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.42', '内网IP', '{\"bizContractFileList\":[{\"contractId\":8,\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:42:52\",\"fileName\":\"文件2.pdf\",\"id\":8,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:42:52\",\"url\":\"/aa/文件2.pdf\"},{\"contractId\":8,\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:42:52\",\"fileName\":\"文件3.pdf\",\"id\":9,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:42:52\",\"url\":\"/aa/文件3.pdf\"}],\"contactPhone\":\"15136162148\",\"contractCode\":\"121-22\",\"contractName\":\"合同名称4\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 09:42:52\",\"customerName\":\"客户2名\",\"id\":8,\"params\":{},\"signDate\":\"2025-03-24\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 09:42:52\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 09:42:54', 185);
INSERT INTO `sys_oper_log` VALUES (234, '平台-合同管理', 3, 'com.soft863.web.controller.biz.BizContractController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/contract/1', '10.86.12.42', '内网IP', '[1]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 10:02:13', 191);
INSERT INTO `sys_oper_log` VALUES (235, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.61', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"若依\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"http://192.168.1.41:9001/fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"若依\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"http://192.168.1.41:9001/fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-25 10:10:08', 488);
INSERT INTO `sys_oper_log` VALUES (236, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/1', '192.168.1.61', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[]}', 0, NULL, '2025-03-25 10:10:13', 21);
INSERT INTO `sys_oper_log` VALUES (237, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.61', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"若依\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"http://192.168.1.41:9001/fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"若依\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"http://192.168.1.41:9001/fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-25 10:10:18', 32);
INSERT INTO `sys_oper_log` VALUES (238, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"contract/index\",\"createBy\":\"admin\",\"icon\":\"documentation\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"合同管理\",\"menuType\":\"C\",\"orderNum\":17,\"params\":{},\"parentId\":0,\"path\":\"contract\",\"perms\":\"contract:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 10:24:25', 143);
INSERT INTO `sys_oper_log` VALUES (239, '代码生成', 6, 'com.soft863.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '192.168.1.61', '内网IP', '{\"tables\":\"biz_behavior_offer_ds_staistics,biz_behavior_offer_staistics,biz_behavior_case_vs_staistics,biz_behavior_hot_staistics,biz_behavior_product_deal_staistics,biz_behavior_product_order_staistics\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 10:24:36', 3644);
INSERT INTO `sys_oper_log` VALUES (240, '代码生成', 8, 'com.soft863.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '192.168.1.61', '内网IP', '{\"tables\":\"biz_behavior_case_vs_staistics,biz_behavior_hot_staistics,biz_behavior_offer_ds_staistics,biz_behavior_offer_staistics,biz_behavior_product_deal_staistics,biz_behavior_product_order_staistics\"}', NULL, 0, NULL, '2025-03-25 10:24:40', 947);
INSERT INTO `sys_oper_log` VALUES (241, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"renovationTeam/index\",\"createBy\":\"admin\",\"icon\":\"size\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"装修团队管理\",\"menuType\":\"C\",\"orderNum\":18,\"params\":{},\"parentId\":0,\"path\":\"renovationTeam\",\"perms\":\"renovationTeam:list\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 10:33:56', 86);
INSERT INTO `sys_oper_log` VALUES (242, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"contract/index\",\"createTime\":\"2025-03-25 10:24:25\",\"icon\":\"documentation\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2036,\"menuName\":\"合同管理\",\"menuType\":\"C\",\"orderNum\":17,\"params\":{},\"parentId\":0,\"path\":\"contract\",\"perms\":\"contract:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 10:35:14', 88);
INSERT INTO `sys_oper_log` VALUES (243, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"新建合同\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2036,\"perms\":\"contract:add\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 10:45:09', 80);
INSERT INTO `sys_oper_log` VALUES (244, '代码生成', 6, 'com.soft863.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '10.86.12.54', '内网IP', '{\"tables\":\"biz_fitment_team,biz_fitment_team_member\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 10:53:30', 1230);
INSERT INTO `sys_oper_log` VALUES (245, '代码生成', 2, 'com.soft863.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '10.86.12.54', '内网IP', '{\"businessName\":\"team\",\"className\":\"BizFitmentTeam\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"用户ID\",\"columnId\":46,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2025-03-25 10:53:29\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DelFlag\",\"columnComment\":\"删除标志（0代表存在 2代表删除）\",\"columnId\":47,\"columnName\":\"del_flag\",\"columnType\":\"char(1)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-25 10:53:29\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"delFlag\",\"javaType\":\"String\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":48,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-25 10:53:29\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateTime\",\"columnComment\":\"创建时间\",\"columnId\":49,\"columnName\":\"create_time\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2025-03-25 10:53:29\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createTime\",\"javaType\":\"Date\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 10:55:13', 875);
INSERT INTO `sys_oper_log` VALUES (246, '代码生成', 8, 'com.soft863.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '10.86.12.54', '内网IP', '{\"tables\":\"biz_fitment_team,biz_fitment_team_member\"}', NULL, 0, NULL, '2025-03-25 10:55:21', 557);
INSERT INTO `sys_oper_log` VALUES (247, '代码生成', 6, 'com.soft863.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '192.168.1.61', '内网IP', '{\"tables\":\"wx_client_offer_item,wx_client_offer_item_detail\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 11:09:15', 631);
INSERT INTO `sys_oper_log` VALUES (248, '代码生成', 8, 'com.soft863.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '192.168.1.61', '内网IP', '{\"tables\":\"wx_client_offer_item,wx_client_offer_item_detail\"}', NULL, 0, NULL, '2025-03-25 11:09:30', 1031);
INSERT INTO `sys_oper_log` VALUES (249, '代码生成', 3, 'com.soft863.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/8', '10.86.12.54', '内网IP', '[8]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 11:20:01', 253);
INSERT INTO `sys_oper_log` VALUES (250, '代码生成', 6, 'com.soft863.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '10.86.12.54', '内网IP', '{\"tables\":\"biz_fitment_team_member\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 11:20:10', 536);
INSERT INTO `sys_oper_log` VALUES (251, '代码生成', 8, 'com.soft863.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '10.86.12.54', '内网IP', '{\"tables\":\"biz_fitment_team_member\"}', NULL, 0, NULL, '2025-03-25 11:20:26', 127);
INSERT INTO `sys_oper_log` VALUES (252, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"用户行为统计分类\",\"dictType\":\"behavior_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 11:30:52', 39);
INSERT INTO `sys_oper_log` VALUES (253, '字典类型', 3, 'com.soft863.web.controller.system.SysDictTypeController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/dict/type/111', '192.168.1.61', '内网IP', '[111]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 11:32:33', 51);
INSERT INTO `sys_oper_log` VALUES (254, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 12:59:04\",\"id\":1,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 12:59:04\",\"delFlag\":\"0\",\"houseId\":1,\"id\":1,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 12:59:04\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 12:59:04\",\"delFlag\":\"0\",\"houseId\":1,\"id\":2,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 12:59:04\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 12:59:04\",\"delFlag\":\"0\",\"houseId\":1,\"id\":3,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 12:59:04\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 12:59:04\",\"delFlag\":\"0\",\"houseId\":1,\"id\":4,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 12:59:04\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 12:59:04\",\"delFlag\":\"0\",\"houseId\":1,\"id\":5,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 12:59:04\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 12:59:04\",\"delFlag\":\"0\",\"houseId\":1,\"id\":6,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 12:59:04\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 12:59:04\",\"delFlag\":\"0\",\"houseId\":1,\"id\":7,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 12:59:07', 244);
INSERT INTO `sys_oper_log` VALUES (255, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:05:05\",\"id\":2,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:05:05\",\"delFlag\":\"0\",\"houseId\":2,\"id\":1,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:05:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:05:05\",\"delFlag\":\"0\",\"houseId\":2,\"id\":2,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:05:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:05:05\",\"delFlag\":\"0\",\"houseId\":2,\"id\":3,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:05:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:05:05\",\"delFlag\":\"0\",\"houseId\":2,\"id\":4,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:05:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:05:05\",\"delFlag\":\"0\",\"houseId\":2,\"id\":5,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:05:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:05:05\",\"delFlag\":\"0\",\"houseId\":2,\"id\":6,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:05:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:05:05\",\"delFlag\":\"0\",\"houseId\":2,\"id\":7,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 13:05:09', 1118);
INSERT INTO `sys_oper_log` VALUES (256, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:05\",\"id\":3,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:05\",\"delFlag\":\"0\",\"houseId\":3,\"id\":1,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:05\",\"delFlag\":\"0\",\"houseId\":3,\"id\":2,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:05\",\"delFlag\":\"0\",\"houseId\":3,\"id\":3,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:05\",\"delFlag\":\"0\",\"houseId\":3,\"id\":4,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:05\",\"delFlag\":\"0\",\"houseId\":3,\"id\":5,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:05\",\"delFlag\":\"0\",\"houseId\":3,\"id\":6,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:05\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:05\",\"delFlag\":\"0\",\"houseId\":3,\"id\":7,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 13:06:08', 72);
INSERT INTO `sys_oper_log` VALUES (257, '平台_智能报价-房屋信息', 3, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/houseSet/1', '192.168.1.8', '内网IP', '[1]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 13:17:01', 34);
INSERT INTO `sys_oper_log` VALUES (258, '平台_智能报价-房屋信息', 3, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/houseSet/2', '192.168.1.8', '内网IP', '[2]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 13:17:23', 16);
INSERT INTO `sys_oper_log` VALUES (259, '平台_智能报价-房屋信息', 2, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"id\":3,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":67,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":68,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":69,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":70,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":71,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":72,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":73,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"c', '{\"msg\":\"该信息已存在，请勿重复修改！\",\"code\":500}', 0, NULL, '2025-03-25 13:45:07', 49);
INSERT INTO `sys_oper_log` VALUES (260, '平台_智能报价-房屋信息', 2, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"id\":3,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":67,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":68,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":69,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":70,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":71,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":72,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":73,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:06:06\"},{\"createBy\":\"管理员\",\"c', '{\"msg\":\"该信息已存在，请勿重复修改！\",\"code\":500}', 0, NULL, '2025-03-25 13:45:22', 9);
INSERT INTO `sys_oper_log` VALUES (261, '平台_智能报价-房屋信息', 2, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"id\":3,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":67,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:48:11\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":68,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:48:11\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":69,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:48:11\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":70,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:48:11\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":71,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:48:11\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":72,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:48:11\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 13:06:06\",\"delFlag\":\"0\",\"houseId\":3,\"id\":73,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 13:48:11\"},{\"createBy\":\"管理员\",\"c', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 13:48:13', 891);
INSERT INTO `sys_oper_log` VALUES (262, '平台_智能报价-类目信息', 3, 'com.soft863.web.controller.biz.offer.BizOfferItemSetController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/itemSet/68', '192.168.1.8', '内网IP', '[68]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 13:49:14', 21);
INSERT INTO `sys_oper_log` VALUES (263, '装修团队', 1, 'com.soft863.web.controller.biz.BizFitmentTeamController.add()', 'POST', 1, 'admin', '研发部门', '/biz/team', '10.86.12.42', '内网IP', '{\"leaderId\":1,\"logo\":\"/a/a.png\",\"params\":{},\"teamIntroduction\":\"\",\"teamMemberList\":[{\"params\":{},\"userId\":2}],\"teamName\":\"装修团队111\"}', NULL, 1, '\r\n### Error querying database.  Cause: java.sql.SQLSyntaxErrorException: You have an error in your SQL syntax; check the manual that corresponds to your MySQL server version for the right syntax to use near \'\' at line 4\r\n### The error may exist in file [E:\\arclightdecor\\arclight-decor-biz\\target\\classes\\mapper\\biz\\BizFitmentTeamMapper.xml]\r\n### The error may involve com.soft863.biz.mapper.BizFitmentTeamMapper.getBizFitmentTeamList-Inline\r\n### The error occurred while setting parameters\r\n### SQL: select id, del_flag, create_by, create_time, update_by, update_time, team_name, leader_id, collect_count, logo, status, team_introduction, member_count from biz_fitment_team                WHERE  del_flag = \'0\'              and team_name=?=\r\n### Cause: java.sql.SQLSyntaxErrorException: You have an error in your SQL syntax; check the manual that corresponds to your MySQL server version for the right syntax to use near \'\' at line 4\n; bad SQL grammar []; nested exception is java.sql.SQLSyntaxErrorException: You have an error in your SQL syntax; check the manual that corresponds to your MySQL server version for the right syntax to use near \'\' at line 4', '2025-03-25 14:00:30', 244);
INSERT INTO `sys_oper_log` VALUES (264, '装修团队', 1, 'com.soft863.web.controller.biz.BizFitmentTeamController.add()', 'POST', 1, 'admin', '研发部门', '/biz/team', '10.86.12.42', '内网IP', '{\"createBy\":\"若依\",\"createTime\":\"2025-03-25 14:01:46\",\"id\":1,\"leaderId\":1,\"logo\":\"/a/a.png\",\"memberCount\":1,\"params\":{},\"teamIntroduction\":\"\",\"teamMemberList\":[{\"createBy\":\"若依\",\"createTime\":\"2025-03-25 14:01:46\",\"id\":1,\"params\":{},\"teamId\":1,\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 14:01:46\",\"userId\":2}],\"teamName\":\"装修团队111\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 14:01:46\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 14:01:46', 472);
INSERT INTO `sys_oper_log` VALUES (265, '装修团队', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/team', '10.86.12.42', '内网IP', '{\"id\":1,\"leaderId\":1,\"logo\":\"/a/a.png\",\"memberCount\":1,\"params\":{},\"teamIntroduction\":\"装修团队111简介\",\"teamMemberList\":[{\"createBy\":\"若依\",\"createTime\":\"2025-03-25 14:03:13\",\"id\":2,\"params\":{},\"teamId\":1,\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 14:03:13\",\"userId\":2}],\"teamName\":\"装修团队111\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 14:03:13\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 14:03:14', 236);
INSERT INTO `sys_oper_log` VALUES (266, '装修团队', 1, 'com.soft863.web.controller.biz.BizFitmentTeamController.add()', 'POST', 1, 'admin', '研发部门', '/biz/team', '10.86.12.42', '内网IP', '{\"leaderId\":1,\"logo\":\"/a/a.png\",\"params\":{},\"teamIntroduction\":\"装修团队111简介\",\"teamMemberList\":[{\"params\":{},\"userId\":2}],\"teamName\":\"装修团队111\"}', NULL, 1, '团队名称已存在', '2025-03-25 14:03:34', 38);
INSERT INTO `sys_oper_log` VALUES (267, '装修团队', 1, 'com.soft863.web.controller.biz.BizFitmentTeamController.add()', 'POST', 1, 'admin', '研发部门', '/biz/team', '10.86.12.42', '内网IP', '{\"createBy\":\"若依\",\"createTime\":\"2025-03-25 14:03:43\",\"id\":2,\"leaderId\":1,\"logo\":\"/a/a.png\",\"memberCount\":1,\"params\":{},\"teamIntroduction\":\"装修团队222简介\",\"teamMemberList\":[{\"createBy\":\"若依\",\"createTime\":\"2025-03-25 14:03:43\",\"id\":3,\"params\":{},\"teamId\":2,\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 14:03:43\",\"userId\":2}],\"teamName\":\"装修团队222\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 14:03:43\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 14:03:44', 128);
INSERT INTO `sys_oper_log` VALUES (268, '装修团队启用/禁用', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.updateStatus()', 'POST', 1, 'admin', '研发部门', '/biz/team/updateStatus', '10.86.12.42', '内网IP', '{\"id\":1,\"params\":{},\"status\":\"1\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 14:09:00\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 14:09:01', 117);
INSERT INTO `sys_oper_log` VALUES (269, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"详情\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2036,\"perms\":\"contract:info\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 14:31:40', 83);
INSERT INTO `sys_oper_log` VALUES (270, '字典数据', 2, 'com.soft863.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-22 12:47:26\",\"default\":false,\"dictCode\":149,\"dictLabel\":\"水\",\"dictSort\":1,\"dictType\":\"offer_item\",\"dictValue\":\"1\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 14:51:10', 85);
INSERT INTO `sys_oper_log` VALUES (271, '字典数据', 2, 'com.soft863.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/data', '192.168.1.61', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-22 12:45:20\",\"default\":false,\"dictCode\":147,\"dictLabel\":\"备选\",\"dictSort\":6,\"dictType\":\"offer_house_set\",\"dictValue\":\"6\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 15:03:38', 36);
INSERT INTO `sys_oper_log` VALUES (272, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"contactPhone\":\"18838106117\",\"contractCode\":\"1122-xxx\",\"contractName\":\"zhang女士\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 15:19:01\",\"customerName\":\"zhangzhihui\",\"id\":9,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-24\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 15:19:01\"}', NULL, 1, 'java.lang.NullPointerException\r\n	at com.soft863.biz.service.impl.BizContractServiceImpl.saveContractFileList(BizContractServiceImpl.java:110)\r\n	at com.soft863.biz.service.impl.BizContractServiceImpl.insertBizContract(BizContractServiceImpl.java:85)\r\n	at com.soft863.web.controller.biz.BizContractController.add(BizContractController.java:75)\r\n	at com.soft863.web.controller.biz.BizContractController$$FastClassBySpringCGLIB$$f9c3ab5e.invoke(<generated>)\r\n	at org.springframework.cglib.proxy.MethodProxy.invoke(MethodProxy.java:218)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.invokeJoinpoint(CglibAopProxy.java:792)\r\n	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:163)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:762)\r\n	at org.springframework.aop.aspectj.AspectJAfterThrowingAdvice.invoke(AspectJAfterThrowingAdvice.java:64)\r\n	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:175)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:762)\r\n	at org.springframework.aop.framework.adapter.AfterReturningAdviceInterceptor.invoke(AfterReturningAdviceInterceptor.java:57)\r\n	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:175)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:762)\r\n	at org.springframework.aop.framework.adapter.MethodBeforeAdviceInterceptor.invoke(MethodBeforeAdviceInterceptor.java:58)\r\n	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:175)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:762)\r\n	at org.springframework.aop.interceptor.ExposeInvocationInterceptor.invoke(ExposeInvocationInterceptor.java:97)\r\n	at org.sp', '2025-03-25 15:19:02', 135);
INSERT INTO `sys_oper_log` VALUES (273, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"contactPhone\":\"18838106117\",\"contractCode\":\"1122-xxx\",\"contractName\":\"zhang女士\",\"customerName\":\"zhangzhihui\",\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-24\"}', NULL, 1, '合同名称已存在', '2025-03-25 15:20:07', 51);
INSERT INTO `sys_oper_log` VALUES (274, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"contactPhone\":\"18838106117\",\"contractCode\":\"1-kk-ll\",\"contractName\":\"张的合同\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 15:25:35\",\"customerName\":\"张志华\",\"id\":10,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-25\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 15:25:35\"}', NULL, 1, 'java.lang.NullPointerException\r\n	at com.soft863.biz.service.impl.BizContractServiceImpl.saveContractFileList(BizContractServiceImpl.java:110)\r\n	at com.soft863.biz.service.impl.BizContractServiceImpl.insertBizContract(BizContractServiceImpl.java:85)\r\n	at com.soft863.web.controller.biz.BizContractController.add(BizContractController.java:75)\r\n	at com.soft863.web.controller.biz.BizContractController$$FastClassBySpringCGLIB$$f9c3ab5e.invoke(<generated>)\r\n	at org.springframework.cglib.proxy.MethodProxy.invoke(MethodProxy.java:218)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.invokeJoinpoint(CglibAopProxy.java:792)\r\n	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:163)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:762)\r\n	at org.springframework.aop.aspectj.AspectJAfterThrowingAdvice.invoke(AspectJAfterThrowingAdvice.java:64)\r\n	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:175)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:762)\r\n	at org.springframework.aop.framework.adapter.AfterReturningAdviceInterceptor.invoke(AfterReturningAdviceInterceptor.java:57)\r\n	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:175)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:762)\r\n	at org.springframework.aop.framework.adapter.MethodBeforeAdviceInterceptor.invoke(MethodBeforeAdviceInterceptor.java:58)\r\n	at org.springframework.aop.framework.ReflectiveMethodInvocation.proceed(ReflectiveMethodInvocation.java:175)\r\n	at org.springframework.aop.framework.CglibAopProxy$CglibMethodInvocation.proceed(CglibAopProxy.java:762)\r\n	at org.springframework.aop.interceptor.ExposeInvocationInterceptor.invoke(ExposeInvocationInterceptor.java:97)\r\n	at org.sp', '2025-03-25 15:25:35', 77);
INSERT INTO `sys_oper_log` VALUES (275, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"contactPhone\":\"18838106117\",\"contractCode\":\"1-kk-ll\",\"contractName\":\"张的合同\",\"customerName\":\"张志华\",\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-25\"}', NULL, 1, '合同名称已存在', '2025-03-25 15:28:27', 43);
INSERT INTO `sys_oper_log` VALUES (276, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"id\":4,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":1,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:06:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":2,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:06:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":3,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:06:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":4,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:06:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":5,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:06:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":6,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:06:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":7,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:06:44', 277);
INSERT INTO `sys_oper_log` VALUES (277, '平台_智能报价-房屋信息', 2, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"id\":4,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":100,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:37\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":101,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:37\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":102,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:37\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":103,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:37\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":104,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:37\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":105,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:37\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:06:42\",\"delFlag\":\"0\",\"houseId\":4,\"id\":106,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:18:39', 179);
INSERT INTO `sys_oper_log` VALUES (278, '平台_智能报价-房屋信息', 3, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/houseSet/3', '192.168.1.8', '内网IP', '[3]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:18:45', 29);
INSERT INTO `sys_oper_log` VALUES (279, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:18:55\",\"id\":5,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:18:55\",\"delFlag\":\"0\",\"houseId\":5,\"id\":10,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"生料带\",\"params\":{},\"unit\":\"卷\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:55\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:18:55\",\"delFlag\":\"0\",\"houseId\":5,\"id\":11,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"线管PVC315-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:55\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:18:55\",\"delFlag\":\"0\",\"houseId\":5,\"id\":12,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"直接-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:55\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:18:55\",\"delFlag\":\"0\",\"houseId\":5,\"id\":13,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"锁扣-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:55\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:18:55\",\"delFlag\":\"0\",\"houseId\":5,\"id\":14,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"管卡-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:55\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:18:55\",\"delFlag\":\"0\",\"houseId\":5,\"id\":15,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"膨胀管\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:55\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:18:55\",\"delFlag\":\"0\",\"houseId\":5,\"id\":16,\"item\":\"3\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"水泥\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:18:55\"},{\"createBy\":\"管理员\",\"createT', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:18:57', 53);
INSERT INTO `sys_oper_log` VALUES (280, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"itemSetList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":10,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"生料带\",\"params\":{},\"unit\":\"卷\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":11,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"线管PVC315-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":12,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"直接-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":13,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"锁扣-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":14,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"管卡-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":15,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"膨胀管\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":16,\"item\":\"3\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"水泥\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":17,\"item\":\"3\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPredict', '{\"msg\":\"不能重复添加设置！\",\"code\":500}', 0, NULL, '2025-03-25 16:19:02', 16);
INSERT INTO `sys_oper_log` VALUES (281, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:19:42\",\"id\":6,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:19:42\",\"delFlag\":\"0\",\"houseId\":6,\"id\":10,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"生料带\",\"params\":{},\"unit\":\"卷\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:19:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:19:42\",\"delFlag\":\"0\",\"houseId\":6,\"id\":11,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"线管PVC315-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:19:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:19:42\",\"delFlag\":\"0\",\"houseId\":6,\"id\":12,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"直接-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:19:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:19:42\",\"delFlag\":\"0\",\"houseId\":6,\"id\":13,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"锁扣-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:19:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:19:42\",\"delFlag\":\"0\",\"houseId\":6,\"id\":14,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"管卡-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:19:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:19:42\",\"delFlag\":\"0\",\"houseId\":6,\"id\":15,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"膨胀管\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:19:42\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:19:42\",\"delFlag\":\"0\",\"houseId\":6,\"id\":16,\"item\":\"3\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"水泥\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:19:42\"},{\"createBy\":\"管理员\",\"createT', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:19:44', 51);
INSERT INTO `sys_oper_log` VALUES (282, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"itemSetList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":10,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"生料带\",\"params\":{},\"unit\":\"卷\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":11,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"线管PVC315-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":12,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"直接-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":13,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"锁扣-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":14,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"管卡-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":15,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"膨胀管\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":16,\"item\":\"3\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"水泥\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-24 10:00:00\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-24 10:00:00\",\"delFlag\":\"0\",\"id\":17,\"item\":\"3\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPredict', '{\"msg\":\"不能重复添加设置！\",\"code\":500}', 0, NULL, '2025-03-25 16:19:51', 2);
INSERT INTO `sys_oper_log` VALUES (283, '字典类型', 1, 'com.soft863.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '10.86.12.54', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"装修团队状态\",\"dictType\":\"team_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:20:35', 155);
INSERT INTO `sys_oper_log` VALUES (284, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:20:41\",\"id\":7,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:20:41\",\"delFlag\":\"0\",\"houseId\":7,\"id\":10,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"生料带\",\"params\":{},\"unit\":\"卷\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:20:41\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:20:41\",\"delFlag\":\"0\",\"houseId\":7,\"id\":11,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"线管PVC315-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:20:41\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:20:41\",\"delFlag\":\"0\",\"houseId\":7,\"id\":12,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"直接-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:20:41\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:20:41\",\"delFlag\":\"0\",\"houseId\":7,\"id\":13,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"锁扣-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:20:41\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:20:41\",\"delFlag\":\"0\",\"houseId\":7,\"id\":14,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"管卡-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:20:41\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:20:41\",\"delFlag\":\"0\",\"houseId\":7,\"id\":15,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"膨胀管\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:20:41\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:20:41\",\"delFlag\":\"0\",\"houseId\":7,\"id\":16,\"item\":\"3\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"水泥\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:20:41\"},{\"createBy\":\"管理员\",\"createT', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:20:43', 50);
INSERT INTO `sys_oper_log` VALUES (285, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '10.86.12.54', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"正常\",\"dictSort\":0,\"dictType\":\"team_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:21:52', 106);
INSERT INTO `sys_oper_log` VALUES (286, '字典数据', 1, 'com.soft863.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '10.86.12.54', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"停用\",\"dictSort\":1,\"dictType\":\"team_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:22:03', 83);
INSERT INTO `sys_oper_log` VALUES (287, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:22\",\"id\":8,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:22\",\"delFlag\":\"0\",\"houseId\":8,\"id\":10,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"生料带\",\"params\":{},\"unit\":\"卷\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:22\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:22\",\"delFlag\":\"0\",\"houseId\":8,\"id\":11,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"线管PVC315-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:22\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:22\",\"delFlag\":\"0\",\"houseId\":8,\"id\":12,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"直接-红\",\"params\":{},\"unit\":\"根\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:22\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:22\",\"delFlag\":\"0\",\"houseId\":8,\"id\":13,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"锁扣-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:22\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:22\",\"delFlag\":\"0\",\"houseId\":8,\"id\":14,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"管卡-红\",\"params\":{},\"unit\":\"个\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:22\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:22\",\"delFlag\":\"0\",\"houseId\":8,\"id\":15,\"item\":\"2\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"膨胀管\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:22\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:22\",\"delFlag\":\"0\",\"houseId\":8,\"id\":16,\"item\":\"3\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"水泥\",\"params\":{},\"unit\":\"包\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:22\"},{\"createBy\":\"管理员\",\"createT', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:22:24', 42);
INSERT INTO `sys_oper_log` VALUES (288, '平台_智能报价-房屋信息', 1, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.add()', 'POST', 1, 'admin', '研发部门', '/biz/houseSet', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:40\",\"id\":9,\"itemSetList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:40\",\"delFlag\":\"0\",\"houseId\":9,\"id\":1,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"施工保护\",\"params\":{},\"specification\":\"包工包料\",\"unit\":\"套\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:40\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:40\",\"delFlag\":\"0\",\"houseId\":9,\"id\":2,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-拆墙\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:40\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:40\",\"delFlag\":\"0\",\"houseId\":9,\"id\":3,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"拆旧-客餐厅地板砖\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:40\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:40\",\"delFlag\":\"0\",\"houseId\":9,\"id\":4,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"砌墙粉墙-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:40\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:40\",\"delFlag\":\"0\",\"houseId\":9,\"id\":5,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"铲除墙面粉层-人工\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:40\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:40\",\"delFlag\":\"0\",\"houseId\":9,\"id\":6,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"全屋铲倒红砖+新粉\",\"params\":{},\"unit\":\"间\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 16:22:40\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 16:22:40\",\"delFlag\":\"0\",\"houseId\":9,\"id\":7,\"item\":\"0\",\"manualPrediction\":0,\"manualPrice\":0,\"materialPrediction\":0,\"materialPrice\":0,\"materials\":\"黄墙绿地+3D放样+五线\",\"params\":{},\"unit\":\"平方米\",\"updateBy\":\"管理员\",\"updateTime', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:22:42', 44);
INSERT INTO `sys_oper_log` VALUES (289, '平台_智能报价-类目信息', 3, 'com.soft863.web.controller.biz.offer.BizOfferItemSetController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/itemSet/2', '192.168.1.8', '内网IP', '[2]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:23:02', 147);
INSERT INTO `sys_oper_log` VALUES (290, '平台_智能报价-类目信息', 3, 'com.soft863.web.controller.biz.offer.BizOfferItemSetController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/itemSet/101', '192.168.1.8', '内网IP', '[101]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:25:13', 14);
INSERT INTO `sys_oper_log` VALUES (291, '平台_智能报价-房屋信息', 3, 'com.soft863.web.controller.biz.offer.BizOfferHouseSetController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/houseSet/9', '192.168.1.8', '内网IP', '[9]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:26:24', 21);
INSERT INTO `sys_oper_log` VALUES (292, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"新增装修团队\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2037,\"perms\":\"team:add\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:37:13', 94);
INSERT INTO `sys_oper_log` VALUES (293, '代码生成', 6, 'com.soft863.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '10.86.12.54', '内网IP', '{\"tables\":\"biz_auxiliary_material_classification\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 16:45:47', 742);
INSERT INTO `sys_oper_log` VALUES (294, '代码生成', 8, 'com.soft863.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '10.86.12.54', '内网IP', '{\"tables\":\"biz_auxiliary_material_classification\"}', NULL, 0, NULL, '2025-03-25 16:47:10', 467);
INSERT INTO `sys_oper_log` VALUES (295, '装修团队', 1, 'com.soft863.web.controller.biz.BizFitmentTeamController.add()', 'POST', 1, 'admin', '研发部门', '/biz/team', '10.86.12.54', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 17:16:44\",\"id\":3,\"leaderId\":6,\"memberCount\":0,\"params\":{},\"teamIntroduction\":\"ewwwwwwwwwwwwwwwwwwwwwwwwww\",\"teamName\":\"zhagnzhihui\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 17:16:44\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:16:45', 79);
INSERT INTO `sys_oper_log` VALUES (296, '平台_智能报价-规则管理', 1, 'com.soft863.web.controller.biz.offer.BizOfferRuleRateController.add()', 'POST', 1, 'admin', '研发部门', '/biz/rate', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 17:22:05\",\"elevatorRate\":23.0,\"id\":1,\"params\":{},\"roughList\":[{\"balconyList\":[],\"balconyNum\":0,\"bedroomList\":[],\"beginRate\":23,\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 17:22:05\",\"endRate\":33,\"fitmentType\":\"2\",\"guestSetId\":7,\"id\":1,\"params\":{},\"prepareId\":4,\"restList\":[],\"restNum\":0,\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 17:22:05\"},{\"balconyList\":[],\"balconyNum\":0,\"bedroomList\":[],\"beginRate\":33,\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 17:22:05\",\"endRate\":44,\"fitmentType\":\"2\",\"guestSetId\":7,\"id\":2,\"params\":{},\"prepareId\":4,\"restList\":[],\"restNum\":0,\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 17:22:05\"}],\"staircaseRate\":24.0,\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 17:22:05\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:22:08', 146);
INSERT INTO `sys_oper_log` VALUES (297, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.42', '内网IP', '{\"children\":[],\"classificationName\":\"木材&采购单\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 17:23:20\",\"id\":1,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 17:23:20\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:23:21', 480);
INSERT INTO `sys_oper_log` VALUES (298, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.42', '内网IP', '{\"children\":[],\"classificationName\":\"木材&采购单\",\"params\":{}}', NULL, 1, '辅材分类已存在', '2025-03-25 17:23:33', 92);
INSERT INTO `sys_oper_log` VALUES (299, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.42', '内网IP', '{\"children\":[],\"classificationName\":\"钢材\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 17:24:06\",\"id\":2,\"params\":{},\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 17:24:06\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:24:07', 129);
INSERT INTO `sys_oper_log` VALUES (300, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.42', '内网IP', '{\"children\":[],\"classificationName\":\"PAC\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 17:34:37\",\"id\":3,\"level\":2,\"params\":{},\"parentId\":1,\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 17:34:37\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:34:38', 255);
INSERT INTO `sys_oper_log` VALUES (301, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.42', '内网IP', '{\"children\":[],\"classificationName\":\"管卡\",\"createBy\":\"若依\",\"createTime\":\"2025-03-25 17:35:09\",\"id\":4,\"level\":2,\"params\":{},\"parentId\":1,\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 17:35:09\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:35:10', 137);
INSERT INTO `sys_oper_log` VALUES (302, '辅材分类', 2, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.42', '内网IP', '{\"children\":[],\"classificationName\":\"管卡-编辑\",\"id\":3,\"params\":{},\"status\":\"1\",\"updateBy\":\"若依\",\"updateTime\":\"2025-03-25 17:35:59\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:36:00', 145);
INSERT INTO `sys_oper_log` VALUES (303, '平台_智能报价-规则管理_粗报价设置', 3, 'com.soft863.web.controller.biz.offer.BizOfferRuleRoughController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/rough/1', '192.168.1.8', '内网IP', '[1]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:47:18', 52);
INSERT INTO `sys_oper_log` VALUES (304, '平台_智能报价-规则管理', 2, 'com.soft863.web.controller.biz.offer.BizOfferRuleRateController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/rate', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 17:22:06\",\"delFlag\":\"0\",\"elevatorRate\":23.0,\"id\":1,\"params\":{},\"roughList\":[{\"balconyList\":[],\"balconyNum\":0,\"bedroomList\":[],\"beginRate\":33,\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 17:22:06\",\"delFlag\":\"0\",\"endRate\":44,\"fitmentType\":\"2\",\"guestSetId\":7,\"id\":2,\"params\":{},\"prepareId\":4,\"restList\":[],\"restNum\":0,\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 17:47:36\"}],\"staircaseRate\":24.0,\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 17:47:36\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 17:47:39', 85);
INSERT INTO `sys_oper_log` VALUES (305, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-25 18:14:48', 23);
INSERT INTO `sys_oper_log` VALUES (306, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-25 18:15:48', 13);
INSERT INTO `sys_oper_log` VALUES (307, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-25 18:18:44', 16);
INSERT INTO `sys_oper_log` VALUES (308, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/1', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[]}', 0, NULL, '2025-03-25 18:18:52', 4);
INSERT INTO `sys_oper_log` VALUES (309, '微信小程序_装修指南', 1, 'com.soft863.web.controller.biz.BizFitmentGuideController.add()', 'POST', 1, 'admin', '研发部门', '/biz/wxGuide', '192.168.1.8', '内网IP', '{\"context\":\"<p><img src=\\\"http://192.168.1.41:9001/fitment/组 29043_20250325182403.jpg\\\"></p><p>111111</p>\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 18:25:38\",\"file\":\"fitment/guide/组 29043_20250325182534.jpg\",\"params\":{},\"title\":\"指南标题\",\"type\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 18:25:38\",\"userId\":1}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLSyntaxErrorException: Unknown column \'file\' in \'field list\'\r\n### The error may exist in file [D:\\WorkSpaces\\arclightdecor\\arclight-decor-wx\\target\\classes\\mapper\\wx\\WxFitmentGuideMapper.xml]\r\n### The error may involve com.soft863.wx.mapper.WxFitmentGuideMapper.insertWxFitmentGuide-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into wx_fitment_guide          ( create_time,             create_by,             update_time,             update_by,                          title,             context,                                       `type`,                          file,             user_id )           values ( ?,             ?,             ?,             ?,                          ?,             ?,                                       ?,                          ?,             ? )\r\n### Cause: java.sql.SQLSyntaxErrorException: Unknown column \'file\' in \'field list\'\n; bad SQL grammar []; nested exception is java.sql.SQLSyntaxErrorException: Unknown column \'file\' in \'field list\'', '2025-03-25 18:25:40', 113);
INSERT INTO `sys_oper_log` VALUES (310, '微信小程序_装修指南', 1, 'com.soft863.web.controller.biz.BizFitmentGuideController.add()', 'POST', 1, 'admin', '研发部门', '/biz/wxGuide', '192.168.1.8', '内网IP', '{\"context\":\"<p><img src=\\\"http://192.168.1.41:9001/fitment/组 29043_20250325182403.jpg\\\"></p><p>111111</p>\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-25 18:27:23\",\"file\":\"fitment/guide/组 29043_20250325182534.jpg\",\"id\":1,\"params\":{},\"title\":\"指南标题\",\"type\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-25 18:27:23\",\"userId\":1}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 18:27:26', 32);
INSERT INTO `sys_oper_log` VALUES (311, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-25 18:29:20', 10);
INSERT INTO `sys_oper_log` VALUES (312, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"辅材管理\",\"menuType\":\"M\",\"orderNum\":19,\"params\":{},\"parentId\":0,\"path\":\"auxmaterial\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 21:12:45', 101);
INSERT INTO `sys_oper_log` VALUES (313, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"auxiliaryMaterials/materials\",\"createBy\":\"admin\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"辅材管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2041,\"path\":\"auxiliaryMaterials\",\"perms\":\"auxiliaryMaterials:materials\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 21:14:26', 104);
INSERT INTO `sys_oper_log` VALUES (314, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"createTime\":\"2025-03-25 21:12:45\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2041,\"menuName\":\"辅材管理\",\"menuType\":\"M\",\"orderNum\":19,\"params\":{},\"parentId\":0,\"path\":\"auxmaterial\",\"perms\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 21:16:02', 83);
INSERT INTO `sys_oper_log` VALUES (315, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"auxiliaryMaterials/materials/index\",\"createTime\":\"2025-03-25 21:14:26\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2042,\"menuName\":\"辅材管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2041,\"path\":\"auxmaterial/material\",\"perms\":\"auxiliaryMaterials:materials\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 21:16:47', 84);
INSERT INTO `sys_oper_log` VALUES (316, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"auxiliaryMaterials/materials/index\",\"createTime\":\"2025-03-25 21:14:26\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2042,\"menuName\":\"辅材管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2041,\"path\":\"aux/materials\",\"perms\":\"auxiliaryMaterials:materials:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 21:17:18', 80);
INSERT INTO `sys_oper_log` VALUES (317, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"createTime\":\"2025-03-25 21:12:45\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2041,\"menuName\":\"辅材管理\",\"menuType\":\"M\",\"orderNum\":19,\"params\":{},\"parentId\":0,\"path\":\"aux\",\"perms\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 21:17:25', 83);
INSERT INTO `sys_oper_log` VALUES (318, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"auxiliaryMaterials/materials/index\",\"createTime\":\"2025-03-25 21:14:26\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2042,\"menuName\":\"辅材管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2041,\"path\":\"aux/materials\",\"perms\":\"auxiliaryMaterials:materials:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 21:18:07', 88);
INSERT INTO `sys_oper_log` VALUES (319, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"auxiliaryMaterials/materials/index\",\"createTime\":\"2025-03-25 21:14:26\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2042,\"menuName\":\"辅材管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2041,\"path\":\"materials\",\"perms\":\"auxiliaryMaterials:materials:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-25 21:18:40', 83);
INSERT INTO `sys_oper_log` VALUES (320, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 09:12:03', 143);
INSERT INTO `sys_oper_log` VALUES (321, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/1', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[]}', 0, NULL, '2025-03-26 09:12:05', 58);
INSERT INTO `sys_oper_log` VALUES (322, '微信小程序_首页', 1, 'com.soft863.web.controller.biz.BizHomeController.add()', 'POST', 1, 'admin', '研发部门', '/biz/wxHome', '192.168.1.8', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 09:12:18\",\"fileList\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 09:12:18\",\"homeId\":3,\"id\":5,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 09:12:18\",\"url\":\"fitment/home/组 29043_20250326091216.jpg\"}],\"id\":3,\"params\":{},\"type\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 09:12:18\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 09:12:19', 37);
INSERT INTO `sys_oper_log` VALUES (323, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 09:14:18', 46);
INSERT INTO `sys_oper_log` VALUES (324, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '192.168.1.8', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 09:20:34', 13);
INSERT INTO `sys_oper_log` VALUES (325, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 09:20:59', 65);
INSERT INTO `sys_oper_log` VALUES (326, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 09:21:05', 58);
INSERT INTO `sys_oper_log` VALUES (327, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 09:29:13', 47);
INSERT INTO `sys_oper_log` VALUES (328, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 09:38:51', 78);
INSERT INTO `sys_oper_log` VALUES (329, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":11,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 10:31:39\",\"fileName\":\"测试文件上传.pdf\",\"id\":10,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 10:31:39\",\"url\":\"fitment/contract/测试文件上传_20250326103125.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"3333-xxx\",\"contractName\":\"326-1\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 10:31:39\",\"customerName\":\"xiaoxiao\",\"id\":11,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 10:31:39\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 10:31:41', 216);
INSERT INTO `sys_oper_log` VALUES (330, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":12,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 10:40:10\",\"id\":11,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 10:40:10\",\"url\":\"fitment/contract/测试文件上传_20250326104000.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"adfa22\",\"contractName\":\"2025-3-26-22\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 10:40:10\",\"customerName\":\"asdf\",\"id\":12,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 10:40:10\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 10:40:12', 171);
INSERT INTO `sys_oper_log` VALUES (331, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":13,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 10:52:29\",\"fileName\":\"测试文件上传.pdf\",\"id\":12,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 10:52:29\",\"url\":\"fitment/contract/测试文件上传_20250326105225.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"22-ccsaa\",\"contractName\":\"8888\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 10:52:29\",\"customerName\":\"3-26\",\"id\":13,\"params\":{},\"projectId\":7,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 10:52:29\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 10:52:30', 184);
INSERT INTO `sys_oper_log` VALUES (332, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 10:56:28', 186);
INSERT INTO `sys_oper_log` VALUES (333, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 11:05:26', 54);
INSERT INTO `sys_oper_log` VALUES (334, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 11:09:37', 48);
INSERT INTO `sys_oper_log` VALUES (335, '平台-合同管理', 2, 'com.soft863.web.controller.biz.BizContractController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":13,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 11:24:45\",\"id\":13,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 11:24:45\",\"url\":\"fitment/contract/测试文件上传_20250326105225.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"22-ccsaa\",\"contractName\":\"8888\",\"customerName\":\"3-26\",\"id\":13,\"params\":{},\"projectId\":7,\"signDate\":\"2025-03-27\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 11:24:45\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 11:24:47', 265);
INSERT INTO `sys_oper_log` VALUES (336, '平台-合同管理', 2, 'com.soft863.web.controller.biz.BizContractController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":13,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 11:30:45\",\"id\":14,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 11:30:45\",\"url\":\"fitment/contract/测试文件上传_20250326105225.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"22-ccsaa\",\"contractName\":\"8888\",\"customerName\":\"3-26\",\"id\":13,\"params\":{},\"projectId\":7,\"signDate\":\"2025-03-27\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 11:30:45\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 11:30:47', 298);
INSERT INTO `sys_oper_log` VALUES (337, '平台_智能报价-类目信息', 3, 'com.soft863.web.controller.biz.offer.BizOfferItemSetController.remove()', 'DELETE', 1, 'admin', '研发部门', '/biz/itemSet/113', '192.168.1.8', '内网IP', '[113]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 11:49:14', 46);
INSERT INTO `sys_oper_log` VALUES (338, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":14,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 11:49:57\",\"fileName\":\"测试文件上传.pdf\",\"id\":15,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 11:49:57\",\"url\":\"fitment/contract/测试文件上传_20250326114954.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"11\",\"contractName\":\"lats\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 11:49:57\",\"customerName\":\"zhang\",\"id\":14,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 11:49:57\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 11:49:59', 199);
INSERT INTO `sys_oper_log` VALUES (339, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 11:50:17', 54);
INSERT INTO `sys_oper_log` VALUES (340, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":15,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:33:48\",\"id\":16,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:33:48\",\"url\":\"fitment/contract/测试文件上传_20250326133342.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"114588hsbdsb\",\"contractName\":\"2025-3-26-4444\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:33:47\",\"customerName\":\"zhangzhihui\",\"id\":15,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:33:47\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 13:33:48', 229);
INSERT INTO `sys_oper_log` VALUES (341, '平台-合同管理', 2, 'com.soft863.web.controller.biz.BizContractController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":9,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:36:39\",\"id\":17,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:36:39\",\"url\":\"fitment/contract/测试文件上传_20250326133635.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"1122-xxx\",\"contractName\":\"zhang女士123\",\"customerName\":\"zhangzhihui\",\"id\":9,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-24\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:36:39\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 13:36:40', 271);
INSERT INTO `sys_oper_log` VALUES (342, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":16,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:37:41\",\"id\":18,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:37:41\",\"url\":\"fitment/contract/测试文件上传_20250326133720.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"123\",\"contractName\":\"123\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:37:41\",\"customerName\":\"afa\",\"id\":16,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:37:41\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 13:37:42', 194);
INSERT INTO `sys_oper_log` VALUES (343, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"params\":{},\"url\":\"fitment/contract/测试文件上传_20250326134047.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"123\",\"contractName\":\"123\",\"customerName\":\"1213\",\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\"}', NULL, 1, '合同名称已存在', '2025-03-26 13:41:18', 105);
INSERT INTO `sys_oper_log` VALUES (344, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":17,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:41:25\",\"id\":19,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:41:25\",\"url\":\"fitment/contract/测试文件上传_20250326134047.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"123\",\"contractName\":\"123444\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:41:25\",\"customerName\":\"1213\",\"id\":17,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:41:25\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 13:41:26', 198);
INSERT INTO `sys_oper_log` VALUES (345, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":18,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:43:11\",\"id\":20,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:43:11\",\"url\":\"fitment/contract/测试文件上传_20250326134237.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"ss\",\"contractName\":\"hetongmingcheng\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:43:11\",\"customerName\":\"sdf\",\"id\":18,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:43:11\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 13:43:12', 214);
INSERT INTO `sys_oper_log` VALUES (346, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":19,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:46:41\",\"id\":21,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:46:41\",\"url\":\"fitment/contract/测试文件上传_20250326134609.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"sd\",\"contractName\":\"和\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:46:41\",\"customerName\":\"sd\",\"id\":19,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-26\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:46:41\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 13:46:42', 203);
INSERT INTO `sys_oper_log` VALUES (347, '平台-合同管理', 1, 'com.soft863.web.controller.biz.BizContractController.add()', 'POST', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":20,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:52:29\",\"fileName\":\"测试文件上传.pdf\",\"id\":22,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:52:29\",\"url\":\"fitment/contract/测试文件上传_20250326135159.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"qwdq\",\"contractName\":\"xwd\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:52:29\",\"customerName\":\"qdqw\",\"id\":20,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-24\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:52:29\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 13:52:30', 274);
INSERT INTO `sys_oper_log` VALUES (348, '平台-合同管理', 2, 'com.soft863.web.controller.biz.BizContractController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/contract', '10.86.12.54', '内网IP', '{\"bizContractFileList\":[{\"contractId\":20,\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 13:53:06\",\"fileName\":\"测试文件上传.pdf\",\"id\":23,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:53:06\",\"url\":\"fitment/contract/测试文件上传_20250326135250.pdf\"}],\"contactPhone\":\"18838106117\",\"contractCode\":\"qwdq\",\"contractName\":\"xwd编辑之后\",\"customerName\":\"qdqw\",\"id\":20,\"params\":{},\"projectId\":6,\"signDate\":\"2025-03-24\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 13:53:06\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 13:53:07', 251);
INSERT INTO `sys_oper_log` VALUES (349, '微信小程序_根据类型查询首页附件', 1, 'com.soft863.web.controller.biz.BizHomeFileController.getFileType()', 'GET', 1, 'admin', '研发部门', '/biz/wxHome/file/getFileType/0', '10.86.12.54', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":[{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":3,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/图像 112_20250321142658.jpg\"},{\"createBy\":\"管理员\",\"createTime\":\"2025-03-21 14:27:08\",\"delFlag\":\"0\",\"homeId\":2,\"id\":4,\"params\":{},\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-21 14:27:08\",\"url\":\"fitment/home/组 29043_20250321142703.jpg\"}]}', 0, NULL, '2025-03-26 13:58:04', 69);
INSERT INTO `sys_oper_log` VALUES (350, '装修团队启用/禁用', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.updateStatus()', 'POST', 1, 'admin', '研发部门', '/biz/team/updateStatus', '10.86.12.54', '内网IP', '{\"params\":{},\"status\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 14:31:39\"}', '{\"msg\":\"操作失败\",\"code\":500}', 0, NULL, '2025-03-26 14:31:40', 118);
INSERT INTO `sys_oper_log` VALUES (351, '装修团队启用/禁用', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.updateStatus()', 'POST', 1, 'admin', '研发部门', '/biz/team/updateStatus', '10.86.12.54', '内网IP', '{\"params\":{},\"status\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 14:32:28\"}', '{\"msg\":\"操作失败\",\"code\":500}', 0, NULL, '2025-03-26 14:32:29', 117);
INSERT INTO `sys_oper_log` VALUES (352, '装修团队启用/禁用', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.updateStatus()', 'POST', 1, 'admin', '研发部门', '/biz/team/updateStatus', '10.86.12.54', '内网IP', '{\"params\":{},\"status\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 14:32:52\"}', '{\"msg\":\"操作失败\",\"code\":500}', 0, NULL, '2025-03-26 14:32:53', 114);
INSERT INTO `sys_oper_log` VALUES (353, '装修团队启用/禁用', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.updateStatus()', 'POST', 1, 'admin', '研发部门', '/biz/team/updateStatus', '10.86.12.54', '内网IP', '{\"id\":3,\"params\":{},\"status\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 14:36:43\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 14:36:44', 130);
INSERT INTO `sys_oper_log` VALUES (354, '装修团队启用/禁用', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.updateStatus()', 'POST', 1, 'admin', '研发部门', '/biz/team/updateStatus', '10.86.12.54', '内网IP', '{\"id\":3,\"params\":{},\"status\":\"0\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 14:36:48\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 14:36:49', 119);
INSERT INTO `sys_oper_log` VALUES (355, '装修团队启用/禁用', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.updateStatus()', 'POST', 1, 'admin', '研发部门', '/biz/team/updateStatus', '10.86.12.54', '内网IP', '{\"id\":3,\"params\":{},\"status\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 14:39:54\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 14:39:55', 132);
INSERT INTO `sys_oper_log` VALUES (356, '装修团队启用/禁用', 2, 'com.soft863.web.controller.biz.BizFitmentTeamController.updateStatus()', 'POST', 1, 'admin', '研发部门', '/biz/team/updateStatus', '10.86.12.54', '内网IP', '{\"id\":3,\"params\":{},\"status\":\"0\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 14:40:01\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 14:40:02', 122);
INSERT INTO `sys_oper_log` VALUES (357, '菜单管理', 1, 'com.soft863.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"auxiliaryMaterials/classification/index\",\"createBy\":\"admin\",\"icon\":\"list\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"辅材分类管理\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2041,\"path\":\"classification\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 14:45:17', 108);
INSERT INTO `sys_oper_log` VALUES (358, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"auxiliaryMaterials/classification/index\",\"createTime\":\"2025-03-26 14:45:16\",\"icon\":\"list\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2043,\"menuName\":\"辅材分类管理\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2041,\"path\":\"classification\",\"perms\":\"auxiliaryMaterials:classification:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 14:45:31', 83);
INSERT INTO `sys_oper_log` VALUES (359, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.54', '内网IP', '{\"children\":[],\"params\":{}}', NULL, 1, '辅材分类已存在', '2025-03-26 16:14:41', 160);
INSERT INTO `sys_oper_log` VALUES (360, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.54', '内网IP', '{\"children\":[],\"classificationName\":\"钢材同级1\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 16:16:39\",\"id\":5,\"params\":{},\"status\":\"0\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 16:16:39\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 16:16:40', 168);
INSERT INTO `sys_oper_log` VALUES (361, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.54', '内网IP', '{\"children\":[],\"classificationName\":\"钢材同级2\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 16:17:44\",\"id\":6,\"params\":{},\"status\":\"0\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 16:17:44\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 16:17:45', 541);
INSERT INTO `sys_oper_log` VALUES (362, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.54', '内网IP', '{\"children\":[],\"classificationName\":\"钢材同级1下级1\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 16:18:28\",\"id\":7,\"level\":2,\"params\":{},\"parentId\":5,\"status\":\"0\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 16:18:28\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 16:18:29', 134);
INSERT INTO `sys_oper_log` VALUES (363, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.54', '内网IP', '{\"children\":[],\"classificationName\":\"钢材同级1下级1同级1\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 16:19:25\",\"id\":8,\"level\":2,\"params\":{},\"parentId\":7,\"status\":\"0\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 16:19:25\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 16:19:26', 133);
INSERT INTO `sys_oper_log` VALUES (364, '辅材分类', 1, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.add()', 'POST', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.54', '内网IP', '{\"children\":[],\"classificationName\":\"钢材同级1下级1同级\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 16:20:10\",\"id\":9,\"level\":2,\"params\":{},\"parentId\":5,\"status\":\"0\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 16:20:10\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 16:20:11', 153);
INSERT INTO `sys_oper_log` VALUES (365, '辅材分类', 2, 'com.soft863.web.controller.biz.BizAuxiliaryMaterialClassificationController.edit()', 'PUT', 1, 'admin', '研发部门', '/biz/classification', '10.86.12.54', '内网IP', '{\"children\":[],\"classificationName\":\"钢材\",\"id\":2,\"level\":1,\"params\":{},\"parentId\":-1,\"status\":\"1\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 16:26:32\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 16:26:33', 242);
INSERT INTO `sys_oper_log` VALUES (366, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.8', '内网IP', '{\"children\":[],\"component\":\"system/config/index\",\"createTime\":\"2025-03-24 20:18:02\",\"icon\":\"edit\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":106,\"menuName\":\"参数设置\",\"menuType\":\"C\",\"orderNum\":7,\"params\":{},\"parentId\":1,\"path\":\"config\",\"perms\":\"system:config:list\",\"query\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 16:30:39', 67);
INSERT INTO `sys_oper_log` VALUES (367, '代码生成', 6, 'com.soft863.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '10.86.12.54', '内网IP', '{\"tables\":\"biz_auxiliary_material\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 17:05:14', 1207);
INSERT INTO `sys_oper_log` VALUES (368, '代码生成', 2, 'com.soft863.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '10.86.12.54', '内网IP', '{\"businessName\":\"material\",\"className\":\"BizAuxiliaryMaterial\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键\",\"columnId\":112,\"columnName\":\"id\",\"columnType\":\"bigint\",\"createBy\":\"admin\",\"createTime\":\"2025-03-26 17:05:13\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DelFlag\",\"columnComment\":\"删除标志（0代表存在 2代表删除）\",\"columnId\":113,\"columnName\":\"del_flag\",\"columnType\":\"char(1)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-26 17:05:13\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"delFlag\",\"javaType\":\"String\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":114,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-26 17:05:13\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateTime\",\"columnComment\":\"创建时间\",\"columnId\":115,\"columnName\":\"create_time\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2025-03-26 17:05:13\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createTime\",\"javaType\":\"Date\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 17:07:28', 920);
INSERT INTO `sys_oper_log` VALUES (369, '代码生成', 8, 'com.soft863.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '10.86.12.54', '内网IP', '{\"tables\":\"biz_auxiliary_material\"}', NULL, 0, NULL, '2025-03-26 17:07:43', 470);
INSERT INTO `sys_oper_log` VALUES (370, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"contract/index\",\"createTime\":\"2025-03-25 10:24:25\",\"icon\":\"documentation\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2036,\"menuName\":\"合同管理\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":0,\"path\":\"contract\",\"perms\":\"contract:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 18:20:24', 101);
INSERT INTO `sys_oper_log` VALUES (371, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"component\":\"renovationTeam/index\",\"createTime\":\"2025-03-25 10:33:56\",\"icon\":\"size\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2037,\"menuName\":\"装修团队管理\",\"menuType\":\"C\",\"orderNum\":6,\"params\":{},\"parentId\":0,\"path\":\"renovationTeam\",\"perms\":\"renovationTeam:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 18:20:31', 88);
INSERT INTO `sys_oper_log` VALUES (372, '菜单管理', 2, 'com.soft863.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '10.86.12.54', '内网IP', '{\"children\":[],\"createTime\":\"2025-03-25 21:12:45\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2041,\"menuName\":\"辅材管理\",\"menuType\":\"M\",\"orderNum\":9,\"params\":{},\"parentId\":0,\"path\":\"aux\",\"perms\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 18:20:54', 82);
INSERT INTO `sys_oper_log` VALUES (373, '装修团队', 1, 'com.soft863.web.controller.biz.BizFitmentTeamController.add()', 'POST', 1, 'admin', '研发部门', '/biz/team', '10.86.12.54', '内网IP', '{\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 19:37:51\",\"id\":4,\"leaderId\":103,\"logo\":\"fitment/guide/图片_225171340_20250326193731.png\",\"memberCount\":1,\"params\":{},\"teamIntroduction\":\"32688888888888888888\",\"teamMemberList\":[{\"avatar\":\"\",\"createBy\":\"管理员\",\"createTime\":\"2025-03-26 19:37:51\",\"id\":4,\"nickName\":\"李工人\",\"params\":{},\"teamId\":4,\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 19:37:51\",\"userId\":101}],\"teamName\":\"326团队\",\"updateBy\":\"管理员\",\"updateTime\":\"2025-03-26 19:37:51\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-26 19:37:52', 256);
INSERT INTO `sys_oper_log` VALUES (374, '代码生成', 3, 'com.soft863.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/13', '10.86.12.54', '内网IP', '[13]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-27 09:16:31', 213);
INSERT INTO `sys_oper_log` VALUES (375, '代码生成', 6, 'com.soft863.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '10.86.12.54', '内网IP', '{\"tables\":\"biz_auxiliary_material\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-27 09:16:38', 1087);
INSERT INTO `sys_oper_log` VALUES (376, '代码生成', 8, 'com.soft863.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '10.86.12.54', '内网IP', '{\"tables\":\"biz_auxiliary_material\"}', NULL, 0, NULL, '2025-03-27 09:16:42', 607);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `post_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '岗位名称',
  `post_sort` int(0) NOT NULL COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '岗位信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2025-03-24 20:18:01', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2025-03-24 20:18:01', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2025-03-24 20:18:01', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2025-03-24 20:18:01', '', NULL, '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int(0) NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '部门树选择项是否关联显示',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 105 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2025-03-24 20:18:01', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '管家', 'majordomo', 2, '2', 1, 1, '0', '0', 'admin', '2025-03-24 20:18:01', 'admin', '2025-03-24 21:40:10', '普通角色');
INSERT INTO `sys_role` VALUES (100, '设计师', 'architect', 3, '1', 1, 1, '0', '0', 'admin', '2025-03-24 21:36:19', 'admin', '2025-03-24 21:40:01', NULL);
INSERT INTO `sys_role` VALUES (101, '团队负责人', 'foreman', 4, '1', 1, 1, '0', '0', 'admin', '2025-03-24 21:37:08', '', NULL, NULL);
INSERT INTO `sys_role` VALUES (102, '工人', 'worker', 5, '1', 1, 1, '0', '0', 'admin', '2025-03-24 21:37:30', '', NULL, NULL);
INSERT INTO `sys_role` VALUES (103, '供应商', 'supplier', 6, '1', 1, 1, '0', '0', 'admin', '2025-03-24 21:38:11', 'admin', '2025-03-24 21:39:02', NULL);
INSERT INTO `sys_role` VALUES (104, '平台运营', 'operate', 7, '1', 1, 1, '0', '0', 'admin', '2025-03-24 21:38:40', 'admin', '2025-03-24 21:38:49', NULL);

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint(0) NOT NULL COMMENT '角色ID',
  `dept_id` bigint(0) NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色和部门关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------
INSERT INTO `sys_role_dept` VALUES (2, 100);
INSERT INTO `sys_role_dept` VALUES (2, 101);
INSERT INTO `sys_role_dept` VALUES (2, 105);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint(0) NOT NULL COMMENT '角色ID',
  `menu_id` bigint(0) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (2, 2000);
INSERT INTO `sys_role_menu` VALUES (2, 2001);
INSERT INTO `sys_role_menu` VALUES (2, 2002);
INSERT INTO `sys_role_menu` VALUES (2, 2003);
INSERT INTO `sys_role_menu` VALUES (2, 2004);
INSERT INTO `sys_role_menu` VALUES (2, 2005);
INSERT INTO `sys_role_menu` VALUES (2, 2006);
INSERT INTO `sys_role_menu` VALUES (2, 2007);
INSERT INTO `sys_role_menu` VALUES (2, 2008);
INSERT INTO `sys_role_menu` VALUES (2, 2009);
INSERT INTO `sys_role_menu` VALUES (2, 2012);
INSERT INTO `sys_role_menu` VALUES (2, 2013);
INSERT INTO `sys_role_menu` VALUES (2, 2014);
INSERT INTO `sys_role_menu` VALUES (2, 2015);
INSERT INTO `sys_role_menu` VALUES (2, 2016);
INSERT INTO `sys_role_menu` VALUES (2, 2017);
INSERT INTO `sys_role_menu` VALUES (2, 2018);
INSERT INTO `sys_role_menu` VALUES (2, 2019);
INSERT INTO `sys_role_menu` VALUES (2, 2020);
INSERT INTO `sys_role_menu` VALUES (2, 2021);
INSERT INTO `sys_role_menu` VALUES (2, 2022);
INSERT INTO `sys_role_menu` VALUES (2, 2023);
INSERT INTO `sys_role_menu` VALUES (2, 2024);
INSERT INTO `sys_role_menu` VALUES (2, 2025);
INSERT INTO `sys_role_menu` VALUES (2, 2026);
INSERT INTO `sys_role_menu` VALUES (2, 2027);
INSERT INTO `sys_role_menu` VALUES (2, 2028);
INSERT INTO `sys_role_menu` VALUES (2, 2029);
INSERT INTO `sys_role_menu` VALUES (2, 2030);
INSERT INTO `sys_role_menu` VALUES (2, 2031);
INSERT INTO `sys_role_menu` VALUES (2, 2032);
INSERT INTO `sys_role_menu` VALUES (2, 2033);
INSERT INTO `sys_role_menu` VALUES (2, 2034);
INSERT INTO `sys_role_menu` VALUES (2, 2035);
INSERT INTO `sys_role_menu` VALUES (100, 2021);
INSERT INTO `sys_role_menu` VALUES (100, 2024);
INSERT INTO `sys_role_menu` VALUES (103, 2021);
INSERT INTO `sys_role_menu` VALUES (103, 2022);
INSERT INTO `sys_role_menu` VALUES (103, 2025);
INSERT INTO `sys_role_menu` VALUES (103, 2026);
INSERT INTO `sys_role_menu` VALUES (103, 2027);
INSERT INTO `sys_role_menu` VALUES (103, 2028);
INSERT INTO `sys_role_menu` VALUES (103, 2029);
INSERT INTO `sys_role_menu` VALUES (103, 2034);
INSERT INTO `sys_role_menu` VALUES (104, 1);
INSERT INTO `sys_role_menu` VALUES (104, 101);
INSERT INTO `sys_role_menu` VALUES (104, 102);
INSERT INTO `sys_role_menu` VALUES (104, 103);
INSERT INTO `sys_role_menu` VALUES (104, 104);
INSERT INTO `sys_role_menu` VALUES (104, 105);
INSERT INTO `sys_role_menu` VALUES (104, 106);
INSERT INTO `sys_role_menu` VALUES (104, 107);
INSERT INTO `sys_role_menu` VALUES (104, 108);
INSERT INTO `sys_role_menu` VALUES (104, 500);
INSERT INTO `sys_role_menu` VALUES (104, 501);
INSERT INTO `sys_role_menu` VALUES (104, 1007);
INSERT INTO `sys_role_menu` VALUES (104, 1008);
INSERT INTO `sys_role_menu` VALUES (104, 1009);
INSERT INTO `sys_role_menu` VALUES (104, 1010);
INSERT INTO `sys_role_menu` VALUES (104, 1011);
INSERT INTO `sys_role_menu` VALUES (104, 1012);
INSERT INTO `sys_role_menu` VALUES (104, 1013);
INSERT INTO `sys_role_menu` VALUES (104, 1014);
INSERT INTO `sys_role_menu` VALUES (104, 1015);
INSERT INTO `sys_role_menu` VALUES (104, 1016);
INSERT INTO `sys_role_menu` VALUES (104, 1017);
INSERT INTO `sys_role_menu` VALUES (104, 1018);
INSERT INTO `sys_role_menu` VALUES (104, 1019);
INSERT INTO `sys_role_menu` VALUES (104, 1020);
INSERT INTO `sys_role_menu` VALUES (104, 1021);
INSERT INTO `sys_role_menu` VALUES (104, 1022);
INSERT INTO `sys_role_menu` VALUES (104, 1023);
INSERT INTO `sys_role_menu` VALUES (104, 1024);
INSERT INTO `sys_role_menu` VALUES (104, 1025);
INSERT INTO `sys_role_menu` VALUES (104, 1026);
INSERT INTO `sys_role_menu` VALUES (104, 1027);
INSERT INTO `sys_role_menu` VALUES (104, 1028);
INSERT INTO `sys_role_menu` VALUES (104, 1029);
INSERT INTO `sys_role_menu` VALUES (104, 1030);
INSERT INTO `sys_role_menu` VALUES (104, 1031);
INSERT INTO `sys_role_menu` VALUES (104, 1032);
INSERT INTO `sys_role_menu` VALUES (104, 1033);
INSERT INTO `sys_role_menu` VALUES (104, 1034);
INSERT INTO `sys_role_menu` VALUES (104, 1035);
INSERT INTO `sys_role_menu` VALUES (104, 1036);
INSERT INTO `sys_role_menu` VALUES (104, 1037);
INSERT INTO `sys_role_menu` VALUES (104, 1038);
INSERT INTO `sys_role_menu` VALUES (104, 1039);
INSERT INTO `sys_role_menu` VALUES (104, 1040);
INSERT INTO `sys_role_menu` VALUES (104, 1041);
INSERT INTO `sys_role_menu` VALUES (104, 1042);
INSERT INTO `sys_role_menu` VALUES (104, 1043);
INSERT INTO `sys_role_menu` VALUES (104, 1044);
INSERT INTO `sys_role_menu` VALUES (104, 1045);
INSERT INTO `sys_role_menu` VALUES (104, 2000);
INSERT INTO `sys_role_menu` VALUES (104, 2001);
INSERT INTO `sys_role_menu` VALUES (104, 2002);
INSERT INTO `sys_role_menu` VALUES (104, 2003);
INSERT INTO `sys_role_menu` VALUES (104, 2004);
INSERT INTO `sys_role_menu` VALUES (104, 2005);
INSERT INTO `sys_role_menu` VALUES (104, 2006);
INSERT INTO `sys_role_menu` VALUES (104, 2007);
INSERT INTO `sys_role_menu` VALUES (104, 2008);
INSERT INTO `sys_role_menu` VALUES (104, 2009);
INSERT INTO `sys_role_menu` VALUES (104, 2010);
INSERT INTO `sys_role_menu` VALUES (104, 2011);
INSERT INTO `sys_role_menu` VALUES (104, 2012);
INSERT INTO `sys_role_menu` VALUES (104, 2013);
INSERT INTO `sys_role_menu` VALUES (104, 2014);
INSERT INTO `sys_role_menu` VALUES (104, 2015);
INSERT INTO `sys_role_menu` VALUES (104, 2016);
INSERT INTO `sys_role_menu` VALUES (104, 2017);
INSERT INTO `sys_role_menu` VALUES (104, 2018);
INSERT INTO `sys_role_menu` VALUES (104, 2019);
INSERT INTO `sys_role_menu` VALUES (104, 2020);
INSERT INTO `sys_role_menu` VALUES (104, 2021);
INSERT INTO `sys_role_menu` VALUES (104, 2022);
INSERT INTO `sys_role_menu` VALUES (104, 2023);
INSERT INTO `sys_role_menu` VALUES (104, 2024);
INSERT INTO `sys_role_menu` VALUES (104, 2025);
INSERT INTO `sys_role_menu` VALUES (104, 2026);
INSERT INTO `sys_role_menu` VALUES (104, 2027);
INSERT INTO `sys_role_menu` VALUES (104, 2028);
INSERT INTO `sys_role_menu` VALUES (104, 2029);
INSERT INTO `sys_role_menu` VALUES (104, 2030);
INSERT INTO `sys_role_menu` VALUES (104, 2031);
INSERT INTO `sys_role_menu` VALUES (104, 2032);
INSERT INTO `sys_role_menu` VALUES (104, 2033);

-- ----------------------------
-- Table structure for sys_supplier
-- ----------------------------
DROP TABLE IF EXISTS `sys_supplier`;
CREATE TABLE `sys_supplier`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `contact_phone` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `contact_person` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系人',
  `company` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公司名称',
  `company_address` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公司地址',
  `social_creditCode` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '社会信用代码',
  `business_license` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '营业执照',
  `build_date` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '成立日期',
  `manage_status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '经营状态',
  `audit_status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '资质审核',
  `audit_remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核意见',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态',
  `manage_scope` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '供应商' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` bigint(0) NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '00' COMMENT '用户类型（00系统用户，01供应商，02服务人员，03平台运营）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '头像地址',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '密码',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '帐号状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime(0) NULL DEFAULT NULL COMMENT '最后登录时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `working_year` int(0) NULL DEFAULT NULL COMMENT '从业年限',
  `team_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '团队',
  `address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '地址',
  `age` int(0) NULL DEFAULT NULL COMMENT '年龄',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 104 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 103, 'admin', '管理员', '00', 'ry@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '192.168.1.61', '2025-03-27 09:13:13', 'admin', '2025-03-24 20:18:01', '', '2025-03-27 09:13:13', '管理员', NULL, NULL, NULL, NULL);
INSERT INTO `sys_user` VALUES (2, 105, 'ry', '测试', '00', 'ry@qq.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:18:01', '', NULL, '测试员', NULL, NULL, NULL, NULL);
INSERT INTO `sys_user` VALUES (100, NULL, 'worker1', '张工人', '02', 'ry@qq.com', '15136160147', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:18:01', '', NULL, '工人', NULL, NULL, NULL, NULL);
INSERT INTO `sys_user` VALUES (101, NULL, 'worker2', '李工人', '02', 'ry@qq.com', '15136160148', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:18:01', '', NULL, '工人', NULL, NULL, NULL, NULL);
INSERT INTO `sys_user` VALUES (102, NULL, 'foreman1', '张工头', '02', 'ry@qq.com', '15136160141', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:18:01', '', NULL, '工人', NULL, NULL, NULL, NULL);
INSERT INTO `sys_user` VALUES (103, NULL, 'foreman2', '李工头', '02', 'ry@qq.com', '15136160142', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-03-24 20:18:01', 'admin', '2025-03-24 20:18:01', '', NULL, '工人', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for sys_user_online
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_online`;
CREATE TABLE `sys_user_online`  (
  `sessionId` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '用户会话id',
  `login_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '登录账号',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '部门名称',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '在线状态on_line在线off_line离线',
  `start_timestamp` datetime(0) NULL DEFAULT NULL COMMENT 'session创建时间',
  `last_access_time` datetime(0) NULL DEFAULT NULL COMMENT 'session最后访问时间',
  `expire_time` int(0) NULL DEFAULT 0 COMMENT '超时时间，单位为分钟',
  PRIMARY KEY (`sessionId`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '在线用户记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `post_id` bigint(0) NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);
INSERT INTO `sys_user_post` VALUES (2, 2);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `role_id` bigint(0) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户和角色关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);
INSERT INTO `sys_user_role` VALUES (100, 102);
INSERT INTO `sys_user_role` VALUES (101, 102);
INSERT INTO `sys_user_role` VALUES (102, 101);
INSERT INTO `sys_user_role` VALUES (103, 101);

-- ----------------------------
-- Table structure for wx_client
-- ----------------------------
DROP TABLE IF EXISTS `wx_client`;
CREATE TABLE `wx_client`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `phone` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电话号码',
  `nick_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '姓名',
  `sex` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '性别',
  `age` int(0) NULL DEFAULT NULL COMMENT '年龄',
  `address` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '地址',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for wx_client_offer_item
-- ----------------------------
DROP TABLE IF EXISTS `wx_client_offer_item`;
CREATE TABLE `wx_client_offer_item`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `item` varchar(22) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类目',
  `materials` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '材料',
  `main_quantity` double NULL DEFAULT 0 COMMENT '主材合计',
  `auxiliary_quantity` double NULL DEFAULT 0 COMMENT '辅材合计',
  `labour_quantity` double NULL DEFAULT 0 COMMENT '人工合计',
  `total_quantity` double NULL DEFAULT 0 COMMENT '总计',
  `offer_id` bigint(0) NULL DEFAULT NULL COMMENT '报价id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '小程序_客户获取报价记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for wx_client_offer_item_detail
-- ----------------------------
DROP TABLE IF EXISTS `wx_client_offer_item_detail`;
CREATE TABLE `wx_client_offer_item_detail`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `item` varchar(22) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类目',
  `materials` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '材料',
  `price` double NULL DEFAULT 0 COMMENT '单价',
  `unit` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '单位',
  `specification` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格',
  `material_prediction` int(0) NULL DEFAULT 0 COMMENT '材料预估',
  `material_price` double NULL DEFAULT 0 COMMENT '材料价格',
  `manual_prediction` int(0) NULL DEFAULT 0 COMMENT '人工预估',
  `manual_price` double NULL DEFAULT 0 COMMENT '人工价格',
  `is_select` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否选中（0、否 1、是）',
  `is_main` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否主材',
  `offer_id` bigint(0) NULL DEFAULT NULL COMMENT '报价id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '小程序_客户获取报价记录详情' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wx_client_offer_item_detail
-- ----------------------------
INSERT INTO `wx_client_offer_item_detail` VALUES (1, '0', '', NULL, '', NULL, '12345', '12334', 111, '帆', NULL, 0, 0, 0, 0, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for wx_fitment_guide
-- ----------------------------
DROP TABLE IF EXISTS `wx_fitment_guide`;
CREATE TABLE `wx_fitment_guide`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标题',
  `context` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '文本域',
  `read_quantity` int(0) NULL DEFAULT NULL COMMENT '浏览量',
  `share_quantity` int(0) NULL DEFAULT NULL COMMENT '分享量',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类型',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `file` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '附件',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '装修指南' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wx_fitment_guide
-- ----------------------------
INSERT INTO `wx_fitment_guide` VALUES (1, '0', '管理员', '2025-03-25 18:27:24', '管理员', '2025-03-25 18:27:24', '指南标题', '<p><img src=\"fitment/组 29043_20250325182403.jpg\"></p><p>111111</p>', NULL, NULL, NULL, '0', '1', 1, 'fitment/guide/组 29043_20250325182534.jpg');

-- ----------------------------
-- Table structure for wx_fitment_offer
-- ----------------------------
DROP TABLE IF EXISTS `wx_fitment_offer`;
CREATE TABLE `wx_fitment_offer`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `client_id` bigint(0) NULL DEFAULT NULL COMMENT '客户id',
  `house_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '户型',
  `house_area` double NULL DEFAULT NULL COMMENT '房屋面积',
  `fitment_style` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '装修风格',
  `is_elevator` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否电梯房',
  `fitment_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '装修类型',
  `house_type_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '户型描述',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '装修报价' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for wx_home
-- ----------------------------
DROP TABLE IF EXISTS `wx_home`;
CREATE TABLE `wx_home`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类型',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `update_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `del_flag` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '微信小程序_首页' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wx_home
-- ----------------------------
INSERT INTO `wx_home` VALUES (2, '0', '2025-03-21 14:27:08', '若依', '2025-03-21 14:27:08', '若依', '0');
INSERT INTO `wx_home` VALUES (3, '1', '2025-03-26 09:12:19', '管理员', '2025-03-26 09:12:19', '管理员', '0');

-- ----------------------------
-- Table structure for wx_home_file
-- ----------------------------
DROP TABLE IF EXISTS `wx_home_file`;
CREATE TABLE `wx_home_file`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `update_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `del_flag` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志',
  `home_id` bigint(0) NULL DEFAULT NULL COMMENT '首页id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '微信小程序_首页附件' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wx_home_file
-- ----------------------------
INSERT INTO `wx_home_file` VALUES (3, 'fitment/home/图像 112_20250321142658.jpg', '2025-03-21 14:27:08', '管理员', '2025-03-21 14:27:08', '管理员', '0', 2);
INSERT INTO `wx_home_file` VALUES (4, 'fitment/home/组 29043_20250321142703.jpg', '2025-03-21 14:27:08', '管理员', '2025-03-21 14:27:08', '管理员', '0', 2);
INSERT INTO `wx_home_file` VALUES (5, 'fitment/home/组 29043_20250326091216.jpg', '2025-03-26 09:12:19', '管理员', '2025-03-26 09:12:19', '管理员', '0', 3);

-- ----------------------------
-- Table structure for wx_home_qa
-- ----------------------------
DROP TABLE IF EXISTS `wx_home_qa`;
CREATE TABLE `wx_home_qa`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `answer` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '答案',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `update_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `del_flag` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志',
  `question` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '问题',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0、上架 1、下架）',
  `read_quantity` int(0) NULL DEFAULT NULL COMMENT '浏览量',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '微信小程序_首页常见问题' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wx_home_qa
-- ----------------------------
INSERT INTO `wx_home_qa` VALUES (1, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (2, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (3, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (4, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (5, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (6, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (7, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (8, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (9, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (10, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (11, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (12, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (13, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (14, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (15, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (16, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (17, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (18, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (19, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (20, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (21, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (22, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);
INSERT INTO `wx_home_qa` VALUES (23, '整体家装设计方案包括空间规划、风格设计、硬装、软装、材料与颜色、照明、收纳、智能家居、施工图纸、预算、环保验收、设计说明等。', '2025-03-20 17:18:06', '管理员', '2025-03-21 18:50:58', '管理员', '0', '整体家装设计方案具体包含了哪些内容？', '0', NULL);

-- ----------------------------
-- Table structure for wx_home_qa_file
-- ----------------------------
DROP TABLE IF EXISTS `wx_home_qa_file`;
CREATE TABLE `wx_home_qa_file`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `create_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  `update_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `del_flag` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志',
  `url` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件',
  `qa_id` bigint(0) NULL DEFAULT NULL COMMENT '问题id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '微信小程序_首页常见问题的附件' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wx_home_qa_file
-- ----------------------------
INSERT INTO `wx_home_qa_file` VALUES (1, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171753.jpg', 1);
INSERT INTO `wx_home_qa_file` VALUES (2, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 1);
INSERT INTO `wx_home_qa_file` VALUES (3, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 2);
INSERT INTO `wx_home_qa_file` VALUES (4, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 3);
INSERT INTO `wx_home_qa_file` VALUES (5, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 4);
INSERT INTO `wx_home_qa_file` VALUES (6, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 5);
INSERT INTO `wx_home_qa_file` VALUES (7, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 6);
INSERT INTO `wx_home_qa_file` VALUES (8, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 7);
INSERT INTO `wx_home_qa_file` VALUES (9, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 8);
INSERT INTO `wx_home_qa_file` VALUES (10, NULL, NULL, NULL, NULL, '0', 'fitment/question/组 29043_20250320171803.jpg', 9);

SET FOREIGN_KEY_CHECKS = 1;
