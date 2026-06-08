/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80025
 Source Host           : localhost:3306
 Source Schema         : user_db

 Target Server Type    : MySQL
 Target Server Version : 80025
 File Encoding         : 65001

 Date: 06/06/2026 15:56:44
*/
CREATE DATABASE IF NOT EXISTS `user_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `user_db`;
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for user_profile
-- ----------------------------
DROP TABLE IF EXISTS `user_profile`;
CREATE TABLE `user_profile`  (
  `user_id` bigint(0) NOT NULL,
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `gender` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `id_card` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `building_info` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `emergency_contact` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `emergency_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_profile
-- ----------------------------
INSERT INTO `user_profile` VALUES (1, '张三', '', '男', '110101199001011234', '北京市朝阳区XX路100号', '1栋1单元101室', '张父', '13900000001', '2026-06-04 16:14:37', NULL);
INSERT INTO `user_profile` VALUES (2, '李四', '', '女', '110101199102022345', '北京市朝阳区XX路100号', '1栋1单元102室', '李母', '13900000002', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user_profile` VALUES (3, '王五', '', '男', '110101199203033456', '北京市朝阳区XX路100号', '2栋1单元201室', '王妻', '13900000003', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user_profile` VALUES (4, '赵六', '', '男', '110101199304044567', '北京市朝阳区XX路100号', '2栋1单元202室', '赵父', '13900000004', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user_profile` VALUES (5, '孙七', '', '女', '110101199405055678', '北京市朝阳区XX路100号', '3栋1单元301室', '孙母', '13900000005', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user_profile` VALUES (6, '周八', '', '男', '110101199506066789', '北京市朝阳区XX路100号', '3栋1单元302室', '周妻', '13900000006', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user_profile` VALUES (7, '吴九', '', '女', '110101199607077890', '北京市朝阳区XX路100号', '3栋2单元401室', '吴父', '13900000007', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user_profile` VALUES (8, '郑十', '', '男', '110101199708088901', '北京市朝阳区XX路100号', '3栋2单元402室', '郑父', '13900000008', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user_profile` VALUES (9, '刘一', '', '女', '110101199809099012', '北京市朝阳区XX路100号', '4栋1单元501室', '刘母', '13900000009', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user_profile` VALUES (10, '陈二', '', '男', '110101199910101023', '北京市朝阳区XX路100号', '4栋1单元502室', '陈妻', '13900000010', '2026-06-04 16:14:37', '2026-06-04 16:14:37');

-- ----------------------------
-- Table structure for wallet
-- ----------------------------
DROP TABLE IF EXISTS `wallet`;
CREATE TABLE `wallet`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL,
  `balance` decimal(10, 2) DEFAULT 0.00,
  `frozen_balance` decimal(10, 2) DEFAULT 0.00,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `user_id`(`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wallet
-- ----------------------------
INSERT INTO `wallet` VALUES (1, 1, 3346.20, 0.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (2, 2, 2463.50, 0.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (3, 3, 2825.00, 200.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (4, 4, 500.00, 0.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (5, 5, 6800.00, 0.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (6, 6, 1200.00, 0.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (7, 7, 450.00, 50.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (8, 8, 30.00, 0.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (9, 9, 5600.00, 0.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `wallet` VALUES (10, 10, 780.00, 0.00, '2026-06-04 16:14:37', '2026-06-04 16:14:37');

-- ----------------------------
-- Table structure for wallet_transaction
-- ----------------------------
DROP TABLE IF EXISTS `wallet_transaction`;
CREATE TABLE `wallet_transaction`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '交易类型: recharge=充值, deduct=消费, refund=退款',
  `amount` decimal(10, 2) NOT NULL COMMENT '交易金额',
  `balance_before` decimal(10, 2) NOT NULL COMMENT '交易前余额',
  `balance_after` decimal(10, 2) NOT NULL COMMENT '交易后余额',
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '关联订单号',
  `remark` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP COMMENT '交易时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '钱包交易记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wallet_transaction
-- ----------------------------
INSERT INTO `wallet_transaction` VALUES (1, 1, 'deduct', 3.50, 3300.00, 3296.50, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (2, 1, 'recharge', 10.00, 3296.50, 3306.50, NULL, '钱包充值', NULL);
INSERT INTO `wallet_transaction` VALUES (3, 3, 'deduct', 60.00, 3200.00, 3140.00, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (4, 3, 'deduct', 150.00, 3140.00, 2990.00, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (5, 3, 'deduct', 125.00, 2990.00, 2865.00, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (6, 3, 'deduct', 20.00, 2865.00, 2845.00, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (7, 3, 'deduct', 20.00, 2845.00, 2825.00, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (8, 1, 'deduct', 20.00, 3306.50, 3286.50, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (9, 1, 'deduct', 20.00, 3286.50, 3266.50, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (10, 2, 'deduct', 20.00, 2483.50, 2463.50, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (11, 1, 'deduct', 10.30, 3266.50, 3256.20, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (12, 1, 'deduct', 10.00, 3256.20, 3246.20, NULL, '物业缴费扣款', NULL);
INSERT INTO `wallet_transaction` VALUES (13, 1, 'recharge', 100.00, 3246.20, 3346.20, NULL, '钱包充值', NULL);

SET FOREIGN_KEY_CHECKS = 1;
