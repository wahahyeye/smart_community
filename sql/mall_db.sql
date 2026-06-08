/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80025
 Source Host           : localhost:3306
 Source Schema         : mall_db

 Target Server Type    : MySQL
 Target Server Version : 80025
 File Encoding         : 65001

 Date: 06/06/2026 15:56:31
*/
CREATE DATABASE IF NOT EXISTS `mall_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `mall_db`;
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for cart
-- ----------------------------
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL,
  `product_id` bigint(0) NOT NULL,
  `quantity` int(0) DEFAULT 1,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cart
-- ----------------------------
INSERT INTO `cart` VALUES (6, 3, 14, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (7, 3, 15, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (8, 4, 4, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (9, 4, 5, 2, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (10, 5, 23, 3, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (11, 5, 25, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (12, 6, 11, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (13, 7, 1, 10, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (14, 7, 2, 3, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `cart` VALUES (15, 9, 26, 2, '2026-06-04 16:14:37', '2026-06-04 16:14:37');

-- ----------------------------
-- Table structure for category
-- ----------------------------
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `icon` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `sort` int(0) DEFAULT 0,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of category
-- ----------------------------
INSERT INTO `category` VALUES (1, '饮料冲调', '🥤', 1, '2026-06-04 16:14:37');
INSERT INTO `category` VALUES (2, '休闲食品', '🍪', 2, '2026-06-04 16:14:37');
INSERT INTO `category` VALUES (3, '粮油调味', '🧂', 3, '2026-06-04 16:14:37');
INSERT INTO `category` VALUES (4, '日用百货', '🧻', 4, '2026-06-04 16:14:37');
INSERT INTO `category` VALUES (5, '新鲜水果', '🍎', 5, '2026-06-04 16:14:37');
INSERT INTO `category` VALUES (6, '美味热菜', '🍳', 6, '2026-06-04 16:14:37');
INSERT INTO `category` VALUES (7, '干洗护理', '👔', 7, '2026-06-04 16:14:37');
INSERT INTO `category` VALUES (8, '医药健康', '💊', 8, '2026-06-04 16:14:37');

-- ----------------------------
-- Table structure for order_item
-- ----------------------------
DROP TABLE IF EXISTS `order_item`;
CREATE TABLE `order_item`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `order_id` bigint(0) NOT NULL,
  `product_id` bigint(0) NOT NULL,
  `product_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `price` decimal(10, 2) DEFAULT NULL,
  `quantity` int(0) DEFAULT NULL,
  `product_image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order_item
-- ----------------------------
INSERT INTO `order_item` VALUES (1, 1, 5, '维达抽纸3层10包', 19.90, 1, NULL);
INSERT INTO `order_item` VALUES (2, 1, 6, '海天酱油500ml', 9.90, 1, NULL);
INSERT INTO `order_item` VALUES (3, 2, 8, '红富士苹果5斤装', 29.90, 1, NULL);
INSERT INTO `order_item` VALUES (4, 2, 12, '丹东草莓300g', 25.90, 1, NULL);
INSERT INTO `order_item` VALUES (5, 3, 14, '宫保鸡丁', 38.00, 1, NULL);
INSERT INTO `order_item` VALUES (6, 3, 15, '水煮牛肉', 48.00, 1, NULL);
INSERT INTO `order_item` VALUES (7, 3, 16, '鱼香肉丝', 32.00, 1, NULL);
INSERT INTO `order_item` VALUES (8, 4, 4, '金龙鱼调和油5L', 59.90, 1, NULL);
INSERT INTO `order_item` VALUES (9, 4, 5, '维达抽纸3层10包', 19.90, 1, NULL);
INSERT INTO `order_item` VALUES (10, 5, 21, '羊毛大衣护理', 88.00, 1, NULL);
INSERT INTO `order_item` VALUES (11, 5, 22, '皮鞋保养上光', 25.00, 1, NULL);
INSERT INTO `order_item` VALUES (12, 6, 25, '电子体温计', 29.00, 1, NULL);
INSERT INTO `order_item` VALUES (13, 6, 27, '维生素C片100粒', 28.00, 1, NULL);
INSERT INTO `order_item` VALUES (14, 7, 10, '蓝莓125g×4盒', 39.90, 1, NULL);
INSERT INTO `order_item` VALUES (15, 7, 9, '进口香蕉1kg', 12.90, 1, NULL);
INSERT INTO `order_item` VALUES (16, 8, 23, '感冒灵颗粒9袋', 18.00, 1, NULL);
INSERT INTO `order_item` VALUES (17, 8, 24, '创可贴20片装', 12.00, 1, NULL);
INSERT INTO `order_item` VALUES (18, 8, 25, '电子体温计', 29.00, 1, NULL);
INSERT INTO `order_item` VALUES (19, 8, 26, '一次性医用口罩50只', 15.00, 1, NULL);
INSERT INTO `order_item` VALUES (20, 9, 17, '麻婆豆腐', 22.00, 1, NULL);
INSERT INTO `order_item` VALUES (21, 9, 18, '回锅肉', 36.00, 1, NULL);
INSERT INTO `order_item` VALUES (22, 9, 1, '农夫山泉矿泉水550ml', 2.00, 6, NULL);
INSERT INTO `order_item` VALUES (23, 10, 3, '康师傅红烧牛肉面', 4.50, 2, NULL);
INSERT INTO `order_item` VALUES (24, 10, 2, '可口可乐330ml', 3.50, 1, NULL);
INSERT INTO `order_item` VALUES (25, 10, 1, '农夫山泉矿泉水550ml', 2.00, 4, NULL);
INSERT INTO `order_item` VALUES (26, 11, 12, '丹东草莓300g', 25.90, 1, NULL);
INSERT INTO `order_item` VALUES (27, 11, 11, '智利车厘子500g', 59.90, 1, NULL);
INSERT INTO `order_item` VALUES (28, 12, 19, '西装套装干洗', 45.00, 1, NULL);
INSERT INTO `order_item` VALUES (29, 13, 26, '一次性医用口罩50只', 15.00, 2, NULL);
INSERT INTO `order_item` VALUES (30, 14, 5, '维达抽纸3层10包', 19.90, 1, NULL);
INSERT INTO `order_item` VALUES (31, 14, 6, '海天酱油500ml', 9.90, 1, NULL);
INSERT INTO `order_item` VALUES (32, 14, 3, '康师傅红烧牛肉面', 4.50, 2, NULL);
INSERT INTO `order_item` VALUES (33, 15, 15, '水煮牛肉', 48.00, 1, NULL);
INSERT INTO `order_item` VALUES (34, 15, 14, '宫保鸡丁', 38.00, 1, NULL);
INSERT INTO `order_item` VALUES (35, 16, 28, '大拖鞋', 12.20, 1, NULL);
INSERT INTO `order_item` VALUES (36, 17, 30, '大拖鞋', 0.90, 1, NULL);
INSERT INTO `order_item` VALUES (37, 18, 31, '电脑', 9000.00, 1, NULL);
INSERT INTO `order_item` VALUES (38, 19, 31, '电脑', 9000.00, 2, NULL);
INSERT INTO `order_item` VALUES (39, 20, 1, '农夫山泉矿泉水550ml', 2.00, 5, NULL);
INSERT INTO `order_item` VALUES (40, 20, 3, '康师傅红烧牛肉面', 4.50, 2, NULL);
INSERT INTO `order_item` VALUES (41, 20, 5, '维达抽纸3层10包', 19.90, 1, NULL);
INSERT INTO `order_item` VALUES (42, 21, 2, '可口可乐330ml', 3.50, 1, NULL);
INSERT INTO `order_item` VALUES (43, 22, 11, '智利车厘子500g', 59.90, 1, NULL);
INSERT INTO `order_item` VALUES (44, 23, 1, '农夫山泉矿泉水550ml', 2.00, 1, NULL);
INSERT INTO `order_item` VALUES (45, 24, 8, '红富士苹果5斤装', 29.90, 2, NULL);
INSERT INTO `order_item` VALUES (46, 24, 10, '蓝莓125g×4盒', 39.90, 1, NULL);
INSERT INTO `order_item` VALUES (47, 25, 1, '农夫山泉矿泉水550ml', 2.00, 1, NULL);
INSERT INTO `order_item` VALUES (48, 26, 2, '可口可乐330ml', 3.50, 1, NULL);
INSERT INTO `order_item` VALUES (49, 27, 32, '玫瑰花', 10.30, 1, NULL);
INSERT INTO `order_item` VALUES (50, 28, 1, '农夫山泉矿泉水550ml', 2.00, 1, NULL);

-- ----------------------------
-- Table structure for product
-- ----------------------------
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `price` decimal(10, 2) NOT NULL,
  `stock` int(0) DEFAULT 0,
  `images` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `category_id` bigint(0) DEFAULT NULL,
  `merchant_id` bigint(0) DEFAULT NULL,
  `status` int(0) DEFAULT 1,
  `sales` int(0) DEFAULT 0,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 32 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of product
-- ----------------------------
INSERT INTO `product` VALUES (1, '农夫山泉矿泉水550ml', '天然矿泉水，口感清甜，源自长白山', 2.00, 193, NULL, 1, 1, 1, 164, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (2, '可口可乐330ml', '经典碳酸饮料，冰镇更佳', 3.50, 148, NULL, 1, 1, 1, 91, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (3, '康师傅红烧牛肉面', '经典口味方便面，非油炸面饼', 4.50, 98, NULL, 2, 1, 1, 236, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (4, '金龙鱼调和油5L', '健康食用油，1:1:1黄金比例', 59.90, 50, NULL, 3, 1, 1, 45, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (5, '维达抽纸3层10包', '原生木浆，柔软亲肤，不掉屑', 19.90, 79, NULL, 4, 1, 1, 121, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (6, '海天酱油500ml', '酿造酱油，零添加，鲜香浓郁', 9.90, 60, NULL, 3, 1, 1, 88, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (7, '三只松鼠坚果礼盒750g', '6种坚果混装，每日一包营养均衡', 89.00, 30, NULL, 2, 1, 1, 67, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (8, '红富士苹果5斤装', '山东烟台产地直发，新鲜采摘，香甜脆口', 29.90, 58, NULL, 5, 2, 1, 104, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (9, '进口香蕉1kg', '菲律宾进口，香甜软糯，自然成熟', 12.90, 100, NULL, 5, 2, 1, 78, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (10, '蓝莓125g×4盒', '云南高原蓝莓，大果径，花青素丰富', 39.90, 39, NULL, 5, 2, 1, 57, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (11, '智利车厘子500g', '空运直达，JJ级大果，甜蜜爆汁', 59.90, 29, NULL, 5, 2, 1, 211, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (12, '丹东草莓300g', '红颜草莓，自然成熟，香甜多汁', 25.90, 50, NULL, 5, 2, 1, 134, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (13, '海南芒果1kg', '金煌芒，个大肉厚，甜度高', 22.80, 45, NULL, 5, 2, 1, 65, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (14, '宫保鸡丁', '经典川菜，鸡肉嫩滑，花生酥脆，麻辣鲜香', 38.00, 999, NULL, 6, 3, 1, 320, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (15, '水煮牛肉', '正宗川味，牛肉鲜嫩，麻辣过瘾', 48.00, 999, NULL, 6, 3, 1, 256, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (16, '鱼香肉丝', '酸甜可口，肉丝嫩滑，下饭神器', 32.00, 985, NULL, 6, 3, 1, 189, '2026-06-04 16:14:37', NULL);
INSERT INTO `product` VALUES (17, '麻婆豆腐', '麻辣下饭，豆腐嫩滑，经典川菜', 22.00, 999, NULL, 6, 3, 1, 145, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (18, '回锅肉', '肥而不腻，蒜香浓郁，传统川味', 36.00, 999, NULL, 6, 3, 1, 198, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (19, '西装套装干洗', '专业干洗，高温杀菌，熨烫平整', 45.00, 999, NULL, 7, 4, 1, 67, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (20, '羽绒服专业清洗', '不伤面料，蓬松保暖，专业护理', 68.00, 999, NULL, 7, 4, 1, 43, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (21, '羊毛大衣护理', '精细护理，防缩水，恢复柔软蓬松', 88.00, 999, NULL, 7, 4, 1, 28, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (22, '皮鞋保养上光', '深层清洁加抛光，焕然一新', 25.00, 999, NULL, 7, 4, 1, 55, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (23, '感冒灵颗粒9袋', '缓解感冒症状，头痛发热流鼻涕', 18.00, 100, NULL, 8, 5, 1, 89, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (24, '创可贴20片装', '止血消炎，防水透气，家庭必备', 12.00, 200, NULL, 8, 5, 1, 156, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (25, '电子体温计', '快速测温，LCD显示，精准到0.1℃', 29.00, 50, NULL, 8, 5, 1, 34, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (26, '一次性医用口罩50只', '三层过滤，亲肤透气，独立包装', 15.00, 500, NULL, 8, 5, 1, 267, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (27, '维生素C片100粒', 'VC泡腾片，增强免疫力，日常保健', 28.00, 80, NULL, 8, 5, 1, 45, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `product` VALUES (28, '大拖鞋', '非常好使', 12.20, 7, NULL, NULL, NULL, 1, 1, NULL, NULL);
INSERT INTO `product` VALUES (30, '大拖鞋', '', 0.90, 6, NULL, NULL, 6, 1, 1, NULL, NULL);
INSERT INTO `product` VALUES (31, '电脑', 'aaaaa', 9000.00, 17, NULL, NULL, 6, 1, 3, NULL, NULL);
INSERT INTO `product` VALUES (32, '玫瑰花', '', 10.30, 0, NULL, NULL, 3, 1, 1, NULL, NULL);

-- ----------------------------
-- Table structure for tb_order
-- ----------------------------
DROP TABLE IF EXISTS `tb_order`;
CREATE TABLE `tb_order`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `user_id` bigint(0) NOT NULL,
  `merchant_id` bigint(0) DEFAULT NULL,
  `total_amount` decimal(10, 2) NOT NULL,
  `status` int(0) DEFAULT 0 COMMENT '0=待付款 1=已付款 2=已发货 3=已完成 4=已取消',
  `pay_method` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT 'wallet' COMMENT '支付方式：wallet=钱包',
  `receiver_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `receiver_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `receiver_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `order_no`(`order_no`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_order
-- ----------------------------
INSERT INTO `tb_order` VALUES (1, 'ORD20260601001', 1, 1, 29.80, 3, 'wallet', '张三', '13800001111', '1栋1单元101室', '请放门口', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (2, 'ORD20260601002', 2, 2, 55.80, 3, 'wallet', '李四', '13800002222', '1栋1单元102室', '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (3, 'ORD20260601003', 3, 3, 118.00, 3, 'wallet', '王五', '13800003333', '2栋1单元201室', '微辣，少放花椒', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (4, 'ORD20260601004', 4, 1, 79.80, 1, 'wallet', '赵六', '13800004444', '2栋1单元202室', '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (5, 'ORD20260601005', 5, 4, 113.00, 3, 'wallet', '孙七', '13800005555', '3栋1单元301室', '羊毛大衣和皮鞋一起送', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (6, 'ORD20260602001', 6, 5, 57.00, 4, 'wallet', '周八', '13800006666', '3栋1单元302室', '价格太贵了，已取消', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (7, 'ORD20260602002', 7, 2, 52.80, 2, 'wallet', '吴九', '13800007777', '3栋2单元401室', '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (8, 'ORD20260602003', 1, 5, 74.00, 3, 'wallet', '张三', '13800001111', '1栋1单元101室', '放快递柜即可', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (9, 'ORD20260603001', 9, 3, 70.00, 2, 'wallet', '刘一', '13800009999', '4栋1单元501室', '不要香菜', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (10, 'ORD20260603002', 10, 1, 20.50, 0, 'wallet', '陈二', '13800001010', '4栋1单元502室', '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (11, 'ORD20260603003', 2, 2, 85.80, 3, 'wallet', '李四', '13800002222', '1栋1单元102室', '送前电话联系', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (12, 'ORD20260603004', 3, 4, 45.00, 3, 'wallet', '王五', '13800003333', '2栋1单元201室', '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (13, 'ORD20260603005', 4, 5, 30.00, 2, 'wallet', '赵六', '13800004444', '2栋1单元202室', '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (14, 'ORD20260604001', 5, 1, 38.80, 0, 'wallet', '孙七', '13800005555', '3栋1单元301室', '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (15, 'ORD20260604002', 6, 3, 86.00, 1, 'wallet', '周八', '13800006666', '3栋1单元302室', '少放辣，不吃花椒', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `tb_order` VALUES (16, 'ORD202606051018404306', 11, NULL, 12.20, 4, 'wallet', '', '', '1栋1层1户', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (17, 'ORD202606051020005591', 11, NULL, 0.90, 1, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (18, 'ORD202606051021124134', 11, NULL, 9000.00, 1, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (19, 'ORD202606051038089094', 11, 6, 18000.00, 2, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (20, 'ORD202606051048588453', 1, 1, 38.90, 1, 'wallet', '', '', '1栋1层1户', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (21, 'ORD202606051106196271', 1, 1, 3.50, 1, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (22, 'ORD202606051526525277', 1, 2, 59.90, 1, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (23, 'ORD202606051710385504', 2, 1, 2.00, 4, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (24, 'ORD202606051710591376', 2, 2, 99.70, 1, 'wallet', '', '', '1栋1层1户', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (25, 'ORD202606051723037494', 2, 1, 2.00, 1, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (26, 'ORD202606052101399694', 1, 1, 3.50, 1, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (27, 'ORD202606061401398966', 1, 3, 10.30, 1, 'wallet', '', '', '', '', NULL, NULL);
INSERT INTO `tb_order` VALUES (28, 'ORD202606061502482898', 1, 1, 2.00, 0, 'wallet', '', '', '', '', NULL, NULL);

SET FOREIGN_KEY_CHECKS = 1;
