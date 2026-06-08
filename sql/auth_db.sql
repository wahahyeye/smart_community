/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80025
 Source Host           : localhost:3306
 Source Schema         : auth_db

 Target Server Type    : MySQL
 Target Server Version : 80025
 File Encoding         : 65001

 Date: 06/06/2026 15:55:34
*/
CREATE DATABASE IF NOT EXISTS `auth_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `auth_db`;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `role` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT 'ADMIN',
  `status` int(0) DEFAULT 1,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'admin', 'admin123', '系统管理员', NULL, 'ADMIN', 1, '2026-06-04 16:01:15', '2026-06-04 16:01:15');
INSERT INTO `admin` VALUES (2, 'manager', 'manager123', '物业经理', '13900001111', 'MANAGER', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `admin` VALUES (3, 'operator', 'operator123', '客服专员', '13900002222', 'OPERATOR', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `admin` VALUES (4, 'auditor', 'auditor123', '审核专员', '13900003333', 'OPERATOR', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');

-- ----------------------------
-- Table structure for merchant
-- ----------------------------
DROP TABLE IF EXISTS `merchant`;
CREATE TABLE `merchant`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `store_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `status` int(0) DEFAULT 1,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of merchant
-- ----------------------------
INSERT INTO `merchant` VALUES (1, '便民超市', 'shop001', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13900139001', '社区1号楼底商', '社区便民超市，提供日常用品、食品饮料、粮油调味', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `merchant` VALUES (2, '鲜果坊', 'shop002', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13900139002', '社区2号楼底商', '新鲜水果，品质保证，产地直供', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `merchant` VALUES (3, '美食餐厅', 'shop003', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13900139003', '社区3号楼底商', '正宗川菜，麻辣鲜香，美味可口', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `merchant` VALUES (4, '洁美干洗', 'shop004', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13900139004', '社区4号楼底商', '专业干洗护理，上门取送，贴心服务', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `merchant` VALUES (5, '康宁药店', 'shop005', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13900139005', '社区5号楼底商', '常用药品、医疗器械、保健滋补，专业药师咨询', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `merchant` VALUES (6, '好再来超市', 'shop009', '$2a$10$tKxOI8GDT0NNAWllRAbCl.g8MfEvyOFpZ.zYyPAlWYlrOa8p2NSEy', '13774091702', 'aaaaaa', 'aaaaaa', 1, NULL, NULL);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `avatar` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` int(0) DEFAULT 1 COMMENT '1=启用 0=禁用',
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'zhangsan', '$2a$10$ca.De9fWIoXrq9YIVxv1fOaeCkrRFGLyNV3ukIO2Pq4dWtxHsjNrO', '13800001111', 'zhangsan@community.com', '张三', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (2, 'lisi', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800002222', 'lisi@community.com', '李四', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (3, 'wangwu', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800003333', 'wangwu@community.com', '王五', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (4, 'zhaoliu', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800004444', 'zhaoliu@community.com', '赵六', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (5, 'sunqi', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800005555', 'sunqi@community.com', '孙七', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (6, 'zhouba', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800006666', 'zhouba@community.com', '周八', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (7, 'wujiu', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800007777', 'wujiu@community.com', '吴九', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (8, 'zhengshi', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800008888', 'zhengshi@community.com', '郑十', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (9, 'liuyi', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800009999', 'liuyi@community.com', '刘一', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (10, 'chener', '$2a$10$rGJlYjbgSuSxBaE3WHYkpeTnh0ixCdQWdY2.DxLBmVajX.ZnKS3D.', '13800001010', 'chener@community.com', '陈二', '', 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `user` VALUES (11, 'jick', '$2a$10$Sv.pEz1NPIKti6pPVdMMXO5HRatR/i/op5bIxbYzb7qvaWYF5lhmG', '13745678911', NULL, NULL, NULL, 1, NULL, NULL);

SET FOREIGN_KEY_CHECKS = 1;
