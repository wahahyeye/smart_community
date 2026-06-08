/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80025
 Source Host           : localhost:3306
 Source Schema         : community_db

 Target Server Type    : MySQL
 Target Server Version : 80025
 File Encoding         : 65001

 Date: 06/06/2026 15:55:46
*/
CREATE DATABASE IF NOT EXISTS `community_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `community_db`;
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for complaint
-- ----------------------------
DROP TABLE IF EXISTS `complaint`;
CREATE TABLE `complaint`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL,
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `images` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `status` int(0) DEFAULT 0 COMMENT '0=待处理 1=已处理',
  `handle_result` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of complaint
-- ----------------------------
INSERT INTO `complaint` VALUES (1, 1, '小区晚上广场舞噪音太大，每天晚上7点到9点半音响声音特别大，严重干扰了正常休息，尤其家里有小孩和老人。希望物业能够管理。', NULL, 0, '已约谈广场舞组织者，要求控制音量在55分贝以下，并将活动时间调整为19:00-21:00。安排保安每晚巡查监督执行情况。', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (2, 2, '2号楼电梯频繁故障，一个月内坏了3次，每次维修都要等半天。强烈要求物业对电梯进行全面检修，不要再敷衍了事！', NULL, 1, '已联系电梯维保公司进行全面检修，更换了老化的控制系统板卡配件。现已恢复正常运行，并将维保频次从每月1次增加到每月2次。', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (3, 3, '小区绿化长期无人打理，草坪上杂草丛生，有些都长到半人高了。花坛里的花都枯死了也没人换。绿化费收了到底干了什么？', NULL, 0, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (4, 4, '地下车库照明严重不足，尤其是B区拐角处，晚上根本看不清路。存在很大安全隐患，小孩和老人很容易摔倒。', NULL, 1, '已更换B区全部损坏灯具，并在拐角盲区新增3组LED人体感应灯。后续将安排每两周巡检一次地下车库照明。', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (5, 5, '快递柜经常满柜，快递都被堆在地上，最近已经丢失了两次包裹。希望能增加快递柜数量，或设置专门的快递存放货架。', NULL, 0, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (6, 6, '楼下商铺开了一家居酒屋，深夜12点还有客人大声喧哗、猜拳喝酒，严重扰民！多次沟通无果，希望物业出面解决。', NULL, 1, '已约谈商铺负责人，明确营业时间限早10点至晚10点。晚间安排保安巡查值守，后续未再出现深夜噪音投诉。', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (7, 7, '楼道内有电动车违规拉线充电，飞线充电现象严重，存在极大的火灾隐患！请物业严查并制止此类危险行为！', NULL, 1, '已在全小区张贴禁止楼道充电的通知，安排保安逐楼清理违规充电线。同时小区新增2处智能充电桩共20个充电口，引导业主安全充电。', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (8, 8, '小区大门口车辆乱停乱放，早晚高峰期严重堵塞通道，消防车通道都被占用了，万一发生火灾怎么办？', NULL, 0, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (9, 9, '楼上邻居深夜经常拖动家具，噪音非常大，多次上门沟通无果态度还很差。希望物业出面正式调解一下。', NULL, 1, '已上门与楼上业主正式沟通，提醒注意邻里关系和谐，建议给家具脚加装软垫。楼上业主承诺今后注意减少噪音。', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (10, 10, '小区儿童游乐设施螺丝松动，滑梯扶手明显摇晃，存在严重安全隐患，我已经告知孩子暂时不要去玩了，请尽快维修！', NULL, 0, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `complaint` VALUES (11, 1, '[投诉] test1\n\naaaaaaaaaaa', NULL, 0, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for fee_config
-- ----------------------------
DROP TABLE IF EXISTS `fee_config`;
CREATE TABLE `fee_config`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `fee_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `fee_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `unit_price` decimal(10, 2) NOT NULL,
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` int(0) DEFAULT 1,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of fee_config
-- ----------------------------
INSERT INTO `fee_config` VALUES (1, 'property', '物业管理费', 280.00, '元/月/户', 1, '2026-06-04 16:14:37');
INSERT INTO `fee_config` VALUES (2, 'parking', '车位管理费', 170.00, '元/月/位', 1, '2026-06-04 16:14:37');
INSERT INTO `fee_config` VALUES (3, 'water', '水费', 3.50, '元/吨', 1, '2026-06-04 16:14:37');
INSERT INTO `fee_config` VALUES (4, 'electric', '电费', 0.68, '元/度', 1, '2026-06-04 16:14:37');
INSERT INTO `fee_config` VALUES (5, 'gas', '燃气费', 2.80, '元/立方米', 1, '2026-06-04 16:14:37');
INSERT INTO `fee_config` VALUES (6, 'other', '垃圾处理费', 85.00, '元/月/户', 1, '2026-06-04 16:14:37');
INSERT INTO `fee_config` VALUES (7, 'other', '公共维修基金', 50.00, '元/月/户', 1, '2026-06-04 16:14:37');

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `sort` int(0) DEFAULT 0,
  `status` int(0) DEFAULT 1,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notice
-- ----------------------------
INSERT INTO `notice` VALUES (1, '端午节放假及安全温馨提示', '尊敬的各位业主：端午节假期安排如下：2026年6月10日至12日放假，共3天。假期期间物业服务中心值班时间：9:00-17:00。请各位业主外出前关好门窗、水电气阀门，注意防火防盗。祝大家端午安康！', 1, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `notice` VALUES (2, '社区亲子嘉年华活动通知', '本周六（6月7日）下午3:00在社区中心广场举办\"欢乐亲子嘉年华\"活动。内容包括亲子运动会、手工DIY、才艺表演等，现场准备了精美礼品。欢迎各位业主带小朋友积极参与！', 2, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `notice` VALUES (3, '垃圾分类投放温馨提示', '为响应城市环保号召，请各位业主按照垃圾分类标准投放垃圾：可回收物投蓝色桶、厨余垃圾投绿色桶、有害垃圾投红色桶、其他垃圾投灰色桶。分类投放点位于每栋楼北侧。感谢配合！', 3, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `notice` VALUES (4, '消防演练重要通知', '为增强全体业主消防安全意识，定于6月15日（周日）上午10:00在小区中心广场进行消防应急演练。届时将有消防车进入小区，请各位业主不要惊慌，积极配合疏散演练。消防安全，人人有责！', 4, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `notice` VALUES (5, '地下车库B区清洗通知', '物业将于6月14日（周六）上午8:00-12:00对地下车库B区进行地面清洗作业。届时该区域暂停车辆通行，请B区车主提前将车辆移至指定临时停车区。给您带来不便，敬请谅解。', 1, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `notice` VALUES (6, '上半年物业费缴纳提醒', '尊敬的业主：2026年上半年（1-6月）物业费缴纳截止日期为6月30日。您可通过社区APP在线缴纳或前往物业服务中心办理。逾期将产生每日千分之三的滞纳金，请尽快完成缴纳。', 2, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `notice` VALUES (7, '小区绿化养护喷洒农药公告', '为防治病虫害，物业将于6月18日至20日对小区绿化带进行农药喷洒作业。请各位业主在此期间关闭门窗，看管好儿童和宠物，不要触碰绿化植物。如遇雨天则顺延。', 3, 1, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `notice` VALUES (8, '中秋社区文艺晚会节目征集', '为丰富社区文化生活，拟于中秋节举办\"月圆人团圆\"社区文艺晚会。现面向全体业主征集节目，包括歌舞、小品、相声、器乐等。报名截止日期：8月31日，报名请联系物业服务中心。', 4, 0, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `notice` VALUES (9, 'aaa', 'aaaaaaaaaaa', 0, 1, NULL, NULL);

-- ----------------------------
-- Table structure for park_application
-- ----------------------------
DROP TABLE IF EXISTS `park_application`;
CREATE TABLE `park_application`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL,
  `park_space_id` bigint(0) DEFAULT NULL,
  `plate_number` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `applicant_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `applicant_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` int(0) DEFAULT 0 COMMENT '0=待审批 1=已通过 2=已拒绝',
  `reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of park_application
-- ----------------------------
INSERT INTO `park_application` VALUES (1, 1, 1, '京A88888', '张三', '13800001111', 1, '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (2, 2, 2, '京B66666', '李四', '13800002222', 1, '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (3, 3, 3, '京C12345', '王五', '13800003333', 1, '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (4, 4, 6, '京D11111', '赵六', '13800004444', 1, '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (5, 5, 8, '京E22222', '孙七', '13800005555', 1, 'SUV需要大车位', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (6, 6, 11, '京F33333', '周八', '13800006666', 1, '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (7, 7, 15, '京G99999', '吴九', '13800007777', 1, '', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (8, 8, 4, '京H44444', '郑十', '13800008888', 0, '刚买车，急需车位', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (9, 9, 5, '京I55555', '刘一', '13800009999', 2, '该业主已申请其他车位', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (10, 10, 7, '京J77777', '陈二', '13800001010', 0, '刚搬入社区，需要固定车位', '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `park_application` VALUES (11, 1, NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL);
INSERT INTO `park_application` VALUES (12, 1, NULL, '辽A-11233', NULL, NULL, 0, NULL, NULL, NULL);
INSERT INTO `park_application` VALUES (13, 1, 4, '鄂A12345', 'aa', '', 1, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for park_space
-- ----------------------------
DROP TABLE IF EXISTS `park_space`;
CREATE TABLE `park_space`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `space_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `location` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` int(0) DEFAULT 0 COMMENT '0=空闲 1=已占用',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of park_space
-- ----------------------------
INSERT INTO `park_space` VALUES (1, 'A-001', '地下车库A区1号', '标准', 1, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (2, 'A-002', '地下车库A区2号', '标准', 1, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (3, 'A-003', '地下车库A区3号', '标准', 1, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (4, 'A-004', '地下车库A区4号', '标准', 0, '右侧靠柱，空间略窄', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (5, 'A-005', '地下车库A区5号', '标准', 0, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (6, 'A-006', '地下车库A区6号', '标准', 1, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (7, 'A-007', '地下车库A区7号', '标准', 0, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (8, 'A-008', '地下车库A区8号', '大型', 1, '适合SUV/MPV停放', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (9, 'B-001', '地下车库B区1号', '标准', 0, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (10, 'B-002', '地下车库B区2号', '标准', 0, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (11, 'B-003', '地下车库B区3号', '标准', 1, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (12, 'B-004', '地下车库B区4号', '标准', 0, '', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (13, 'B-005', '地下车库B区5号', '大型', 0, '近电梯口，位置便利', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (14, 'C-001', '地面停车场C区1号', '标准', 0, '露天车位', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (15, 'C-002', '地面停车场C区2号', '标准', 1, '露天车位', '2026-06-04 16:14:37');
INSERT INTO `park_space` VALUES (16, 'C-003', '地面停车场C区3号', '标准', 0, '露天车位，有树荫遮挡', '2026-06-04 16:14:37');

-- ----------------------------
-- Table structure for property_payment
-- ----------------------------
DROP TABLE IF EXISTS `property_payment`;
CREATE TABLE `property_payment`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL,
  `fee_config_id` bigint(0) DEFAULT NULL,
  `amount` decimal(10, 2) NOT NULL,
  `status` int(0) DEFAULT 0 COMMENT '0=待缴费 1=已缴费',
  `pay_method` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT 'wallet' COMMENT '支付方式',
  `note` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `pay_time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 34 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of property_payment
-- ----------------------------
INSERT INTO `property_payment` VALUES (1, 1, 1, 200.00, 1, 'wallet', NULL, '2026-06-01 09:30:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (2, 1, 2, 150.00, 1, 'wallet', NULL, '2026-06-01 09:31:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (3, 1, 6, 15.00, 1, 'wallet', NULL, '2026-06-01 09:32:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (4, 2, 1, 200.00, 1, 'wallet', NULL, '2026-05-28 14:20:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (5, 2, 2, 150.00, 1, 'wallet', NULL, '2026-05-28 14:21:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (6, 3, 1, 200.00, 1, 'wallet', NULL, '2026-06-02 10:15:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (7, 3, 2, 150.00, 0, 'wallet', NULL, NULL, '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (8, 4, 1, 200.00, 1, 'wallet', NULL, '2026-06-03 16:40:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (9, 4, 6, 15.00, 0, 'wallet', NULL, NULL, '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (10, 5, 1, 200.00, 1, 'wallet', NULL, '2026-06-01 08:00:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (11, 5, 2, 150.00, 1, 'wallet', NULL, '2026-06-01 08:01:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (12, 6, 1, 200.00, 0, 'wallet', NULL, NULL, '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (13, 7, 1, 200.00, 1, 'wallet', NULL, '2026-05-30 11:30:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (14, 7, 2, 150.00, 0, 'wallet', NULL, NULL, '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (15, 8, 1, 200.00, 0, 'wallet', NULL, NULL, '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (16, 9, 1, 200.00, 1, 'wallet', NULL, '2026-06-03 09:15:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (17, 9, 2, 150.00, 1, 'wallet', NULL, '2026-06-03 09:16:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (18, 10, 1, 200.00, 1, 'wallet', NULL, '2026-06-01 12:00:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (19, 10, 6, 15.00, 0, 'wallet', NULL, NULL, '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (20, 5, 7, 50.00, 1, 'wallet', NULL, '2026-06-01 08:05:00', '2026-06-04 16:14:37');
INSERT INTO `property_payment` VALUES (21, 1, NULL, 200.00, 1, 'wallet', NULL, '2026-06-05 16:30:43', NULL);
INSERT INTO `property_payment` VALUES (22, 1, NULL, 200.00, 1, 'wallet', NULL, '2026-06-05 16:35:21', NULL);
INSERT INTO `property_payment` VALUES (23, 1, NULL, 150.00, 1, 'wallet', NULL, '2026-06-05 16:35:25', NULL);
INSERT INTO `property_payment` VALUES (24, 1, NULL, 50.00, 1, 'wallet', NULL, '2026-06-05 16:35:39', NULL);
INSERT INTO `property_payment` VALUES (25, 2, NULL, 150.00, 1, 'wallet', NULL, '2026-06-05 16:40:08', NULL);
INSERT INTO `property_payment` VALUES (26, 2, NULL, 150.00, 1, 'wallet', NULL, '2026-06-05 16:40:19', NULL);
INSERT INTO `property_payment` VALUES (27, 2, NULL, 50.00, 1, 'wallet', NULL, '2026-06-05 16:40:24', NULL);
INSERT INTO `property_payment` VALUES (28, 2, NULL, 50.00, 1, 'wallet', NULL, '2026-06-05 16:40:38', NULL);
INSERT INTO `property_payment` VALUES (29, 2, NULL, 50.00, 1, 'wallet', NULL, '2026-06-05 16:41:22', NULL);
INSERT INTO `property_payment` VALUES (30, 2, NULL, 150.00, 1, 'wallet', NULL, '2026-06-05 16:42:00', NULL);
INSERT INTO `property_payment` VALUES (31, 2, NULL, 150.00, 1, 'wallet', NULL, '2026-06-05 16:42:05', NULL);
INSERT INTO `property_payment` VALUES (32, 2, NULL, 200.00, 1, 'wallet', NULL, '2026-06-05 16:42:08', NULL);
INSERT INTO `property_payment` VALUES (33, 2, NULL, 150.00, 1, 'wallet', NULL, '2026-06-05 16:42:13', NULL);
INSERT INTO `property_payment` VALUES (34, 2, NULL, 200.00, 1, 'alipay', '', '2026-06-05 17:09:29', NULL);
INSERT INTO `property_payment` VALUES (35, 2, NULL, 200.00, 1, 'wallet', '', '2026-06-05 20:20:44', NULL);
INSERT INTO `property_payment` VALUES (36, 2, NULL, 200.00, 1, 'wallet', '', '2026-06-05 20:20:58', NULL);
INSERT INTO `property_payment` VALUES (37, 2, NULL, 150.00, 1, 'wallet', '', '2026-06-05 20:22:02', NULL);
INSERT INTO `property_payment` VALUES (38, 2, NULL, 50.00, 1, 'wallet', '', '2026-06-05 20:23:48', NULL);
INSERT INTO `property_payment` VALUES (39, 2, NULL, 50.00, 1, 'alipay', '', '2026-06-05 20:24:04', NULL);
INSERT INTO `property_payment` VALUES (40, 2, NULL, 50.00, 1, 'wallet', '', '2026-06-05 20:24:11', NULL);
INSERT INTO `property_payment` VALUES (41, 2, NULL, 50.00, 1, 'wallet', '', '2026-06-05 20:25:55', NULL);
INSERT INTO `property_payment` VALUES (42, 2, 6, 65.00, 1, 'wallet', '', '2026-06-05 20:52:49', NULL);
INSERT INTO `property_payment` VALUES (43, 1, 6, 50.00, 1, 'wallet', '', '2026-06-05 20:53:50', NULL);
INSERT INTO `property_payment` VALUES (44, 1, 6, 60.00, 1, 'wallet', '', '2026-06-05 20:54:31', NULL);
INSERT INTO `property_payment` VALUES (45, 1, 1, 60.00, 1, 'wallet', '', '2026-06-05 20:54:33', NULL);
INSERT INTO `property_payment` VALUES (46, 3, 1, 60.00, 1, 'wallet', '', '2026-06-05 21:03:08', NULL);
INSERT INTO `property_payment` VALUES (47, 3, 2, 150.00, 1, 'wallet', '', '2026-06-05 21:03:12', NULL);
INSERT INTO `property_payment` VALUES (48, 3, 6, 125.00, 1, 'wallet', '', '2026-06-05 21:03:15', NULL);
INSERT INTO `property_payment` VALUES (49, 3, 2, 20.00, 1, 'wallet', '', '2026-06-05 21:04:28', NULL);
INSERT INTO `property_payment` VALUES (50, 3, 1, 20.00, 1, 'wallet', '', '2026-06-05 21:10:05', NULL);
INSERT INTO `property_payment` VALUES (51, 1, 1, 20.00, 1, 'wallet', '', '2026-06-05 21:14:48', NULL);
INSERT INTO `property_payment` VALUES (52, 1, 2, 20.00, 1, 'wallet', '', '2026-06-05 21:20:29', NULL);
INSERT INTO `property_payment` VALUES (53, 2, 2, 20.00, 1, 'wallet', '', '2026-06-06 13:59:22', NULL);
INSERT INTO `property_payment` VALUES (54, 1, 6, 10.00, 1, 'wallet', '一键缴费', '2026-06-06 14:31:53', NULL);

-- ----------------------------
-- Table structure for repair_application
-- ----------------------------
DROP TABLE IF EXISTS `repair_application`;
CREATE TABLE `repair_application`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL,
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `images` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `contact_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` int(0) DEFAULT 0 COMMENT '0=待处理 1=已接单 2=已完成 3=已取消',
  `handle_result` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `handle_images` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci,
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime(0) DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of repair_application
-- ----------------------------
INSERT INTO `repair_application` VALUES (1, 1, '厨房水龙头漏水', '厨房水槽下方冷水管接口处持续滴水，地面已经形成积水，需要尽快维修。', NULL, '1栋1单元101室厨房', '张三', '13800001111', 2, '已更换老化密封圈，紧固接口，测试无渗漏。', NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (2, 2, '客厅空调不制冷', '客厅柜式空调（美的3匹）开机后只出自然风，完全不制冷。已自行清洗滤网但无效，怀疑制冷剂泄漏。', NULL, '1栋1单元102室客厅', '李四', '13800002222', 1, NULL, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (3, 3, '楼道照明灯全部不亮', '2栋1单元3层楼道照明灯全部不亮，晚上出行非常危险，老人小孩容易摔倒。', NULL, '2栋1单元3层楼道', '王五', '13800003333', 0, NULL, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (4, 4, '主卧电路故障', '主卧室所有插座都没电，但其他房间正常。电闸没有跳闸，怀疑是墙内线路断路。', NULL, '2栋1单元202室主卧', '赵六', '13800004444', 1, NULL, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (5, 5, '电梯异响严重', '3栋电梯运行时发出尖锐金属摩擦声，且关门时经常出现卡顿反弹，存在安全隐患。', NULL, '3栋1单元电梯', '孙七', '13800005555', 2, '已联系电梯维保公司检修，更换曳引机轴承和门机控制器，运行恢复正常。', NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (6, 6, '卫生间墙面渗水', '卫生间靠卧室一侧墙面出现大面积水渍，墙皮开始脱落，怀疑墙内水管渗漏。', NULL, '3栋1单元302室卫生间', '周八', '13800006666', 0, NULL, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (7, 7, '门禁对讲系统故障', '室内对讲机无法接听，访客按门铃后屏幕不显示，也无法远程开门，已经三天了。', NULL, '3栋2单元401室玄关', '吴九', '13800007777', 1, NULL, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (8, 1, '热水器不出热水', '燃气热水器显示正常点火但出水管只有冷水，冬天洗澡非常不便。', NULL, '1栋1单元101室阳台', '张三', '13800001111', 2, '检查发现燃气阀门未完全打开，进水量不足。已调整阀门并确认水温恢复正常。', NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (9, 8, '窗户密封不严', '客厅推拉窗关闭后有明显缝隙，冬天漏风严重，需要更换密封条或调整窗框。', NULL, '3栋2单元402室客厅', '郑十', '13800008888', 3, NULL, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (10, 9, '阳台地漏堵塞', '阳台地漏排水非常缓慢，下雨天会积水漫入室内，怀疑管道被杂物堵塞。', NULL, '4栋1单元501室阳台', '刘一', '13800009999', 0, NULL, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (11, 10, '地下车库存水', '地下车库B区通道存在大片积水，疑为排水泵故障，车辆通行困难且存在安全隐患。', NULL, '地下车库B区通道', '陈二', '13800001010', 1, NULL, NULL, '2026-06-04 16:14:37', '2026-06-04 16:14:37');
INSERT INTO `repair_application` VALUES (12, 1, '冰箱', '全坏', NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL);
INSERT INTO `repair_application` VALUES (13, 1, '冰箱', '全坏', NULL, NULL, NULL, NULL, 0, NULL, NULL, NULL, NULL);
INSERT INTO `repair_application` VALUES (14, 1, '水管漏了', 'aaaaaaaaaa', '', 'aaaaa', 'jick', '13774091750', 0, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for visitor
-- ----------------------------
DROP TABLE IF EXISTS `visitor`;
CREATE TABLE `visitor`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL,
  `visitor_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `visitor_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `id_card` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `visit_reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `visit_time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` int(0) DEFAULT 0 COMMENT '0=待审批 1=已通过',
  `create_time` datetime(0) DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of visitor
-- ----------------------------
INSERT INTO `visitor` VALUES (1, 1, '张明', '15800001111', '110101197501011111', '亲友探访 - 张三父亲，周末来看望孙子', '2026-06-07 10:00:00', 1, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (2, 2, '李华', '15800002222', '110101198002022222', '亲友探访 - 李四姐姐', '2026-06-08 15:00:00', 1, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (3, 3, '王师傅', '15800003333', '110101198503033333', '家电维修 - 上门维修空调', '2026-06-06 09:00:00', 1, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (4, 4, '顺丰快递', '95338', NULL, '快递配送 - 大件快递送货上门', '2026-06-05 14:30:00', 1, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (5, 5, '孙丽', '15800005555', '110101199505055555', '亲友探访 - 孙七表妹', '2026-06-09 18:00:00', 0, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (6, 6, '周建', '15800006666', '110101197806066666', '亲友探访 - 周八兄弟', '2026-06-07 11:00:00', 1, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (7, 7, '宏达装修队', '15800007777', NULL, '装修施工 - 3栋2单元401室翻新装修', '2026-06-06 08:00:00', 1, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (8, 8, '郑芳', '15800008888', '110101199008088888', '亲友探访 - 郑十妻子', '2026-06-10 09:00:00', 0, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (9, 9, '美团外卖', '10109777', NULL, '外卖配送 - 午餐', '2026-06-05 12:00:00', 1, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (10, 10, '陈明', '15800001010', '110101199510101010', '亲友探访 - 陈二弟弟', '2026-06-08 10:30:00', 0, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (11, 1, '京东快递', '950618', NULL, '快递配送 - 大件家电送货上门', '2026-06-06 14:00:00', 1, '2026-06-04 16:14:37');
INSERT INTO `visitor` VALUES (12, 3, '李师傅', '15800003334', '110101197203034567', '管道维修 - 疏通厨房下水道', '2026-06-07 13:00:00', 1, '2026-06-04 16:14:37');

SET FOREIGN_KEY_CHECKS = 1;
