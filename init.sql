-- ====================================================
-- 签证申请信息采集与审核管理系统 - 数据库初始化脚本
-- 数据库：visa_management
-- MySQL 8.0.45
-- ====================================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS visa_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE visa_management;

-- ====================================================
-- 1. 用户表
-- ====================================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(255) NOT NULL COMMENT '密码（加密存储）',
  `role` VARCHAR(20) NOT NULL COMMENT '角色：APPLICANT-申请人，REVIEWER-审核员',
  `name` VARCHAR(50) NOT NULL COMMENT '真实姓名',
  `gender` VARCHAR(10) DEFAULT NULL COMMENT '性别',
  `birth_date` DATE DEFAULT NULL COMMENT '出生日期',
  `nationality` VARCHAR(50) DEFAULT NULL COMMENT '国籍',
  `passport_number` VARCHAR(50) DEFAULT NULL COMMENT '护照号码',
  `address` VARCHAR(255) DEFAULT NULL COMMENT '当前住址',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_role` (`role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- ====================================================
-- 2. 签证申请表
-- ====================================================
DROP TABLE IF EXISTS `visa_application`;
CREATE TABLE `visa_application` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `application_no` VARCHAR(50) NOT NULL COMMENT '申请编号（唯一）',
  `user_id` BIGINT NOT NULL COMMENT '申请人ID',
  `visa_type` VARCHAR(50) DEFAULT NULL COMMENT '签证类型：旅游/商务/探亲/留学',
  `departure_date` DATE DEFAULT NULL COMMENT '预计出发时间',
  `stay_duration` VARCHAR(50) DEFAULT NULL COMMENT '停留时间',
  `purpose` TEXT DEFAULT NULL COMMENT '赴美目的',
  `occupation` VARCHAR(100) DEFAULT NULL COMMENT '当前职业',
  `company_or_school` VARCHAR(200) DEFAULT NULL COMMENT '工作单位/学校',
  `education` VARCHAR(50) DEFAULT NULL COMMENT '学历',
  `travel_history` TEXT DEFAULT NULL COMMENT '国际旅行经历',
  `visa_reject_history` TEXT DEFAULT NULL COMMENT '拒签历史',
  `extra_info` TEXT DEFAULT NULL COMMENT '其他补充说明',
  `status` VARCHAR(20) NOT NULL DEFAULT 'DRAFT' COMMENT '状态：DRAFT-草稿，SUBMITTED-已提交，APPROVED-审核通过，REJECTED-审核拒绝，NEED_SUPPLEMENT-需补充资料',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `submit_time` DATETIME DEFAULT NULL COMMENT '提交时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_application_no` (`application_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_application_no` (`application_no`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='签证申请表';

-- ====================================================
-- 3. 审核记录表
-- ====================================================
DROP TABLE IF EXISTS `review_record`;
CREATE TABLE `review_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `application_id` BIGINT NOT NULL COMMENT '申请ID',
  `reviewer_id` BIGINT NOT NULL COMMENT '审核员ID',
  `reviewer_name` VARCHAR(50) NOT NULL COMMENT '审核员姓名',
  `review_result` VARCHAR(20) NOT NULL COMMENT '审核结果：APPROVED-通过，REJECTED-拒绝，NEED_SUPPLEMENT-需补充',
  `review_comment` TEXT DEFAULT NULL COMMENT '审核意见',
  `review_time` DATETIME NOT NULL COMMENT '审核时间',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_application_id` (`application_id`),
  KEY `idx_reviewer_id` (`reviewer_id`),
  KEY `idx_review_time` (`review_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='审核记录表';

-- ====================================================
-- 4. 插入测试数据
-- ====================================================

-- 插入测试用户（密码均为明文 123456）
INSERT INTO `user` (`username`, `password`, `role`, `name`, `gender`, `birth_date`, `nationality`, `passport_number`, `address`, `phone`, `email`) VALUES
('applicant1', '123456', 'APPLICANT', '张三', '男', '1990-05-15', '中国', 'E12345678', '北京市朝阳区XX街道XX号', '13800138001', 'zhangsan@example.com'),
('applicant2', '123456', 'APPLICANT', '李四', '女', '1992-08-20', '中国', 'E87654321', '上海市浦东新区XX路XX号', '13800138002', 'lisi@example.com'),
('reviewer1', '123456', 'REVIEWER', '王审核', '男', '1985-03-10', '中国', 'E11111111', '北京市海淀区XX大街XX号', '13900139001', 'reviewer1@example.com'),
('reviewer2', '123456', 'REVIEWER', '赵审核', '女', '1988-11-25', '中国', 'E22222222', '广州市天河区XX路XX号', '13900139002', 'reviewer2@example.com');

-- 插入测试申请数据
INSERT INTO `visa_application` (`application_no`, `user_id`, `visa_type`, `departure_date`, `stay_duration`, `purpose`, `occupation`, `company_or_school`, `education`, `travel_history`, `visa_reject_history`, `extra_info`, `status`, `submit_time`) VALUES
('VA202603160001', 1, '旅游', '2026-05-01', '15天', '前往美国旅游观光', '软件工程师', '某科技公司', '本科', '曾前往日本、韩国、泰国旅游', '无', '希望能够顺利获得签证', 'SUBMITTED', '2026-03-15 10:30:00'),
('VA202603160002', 2, '商务', '2026-06-10', '7天', '参加商务会议', '市场经理', '某贸易公司', '硕士', '曾前往欧洲多国出差', '无', '公司邀请函已准备', 'APPROVED', '2026-03-15 14:20:00'),
('VA202603160003', 1, '留学', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'DRAFT', NULL);

-- 插入审核记录
INSERT INTO `review_record` (`application_id`, `reviewer_id`, `reviewer_name`, `review_result`, `review_comment`, `review_time`) VALUES
(2, 3, '王审核', 'APPROVED', '材料齐全，符合商务签证要求，予以通过。', '2026-03-16 09:15:00');

-- ====================================================
-- 5. 查询验证
-- ====================================================
SELECT '用户表数据：' AS '';
SELECT * FROM `user`;

SELECT '申请表数据：' AS '';
SELECT * FROM `visa_application`;

SELECT '审核记录数据：' AS '';
SELECT * FROM `review_record`;

-- ====================================================
-- 测试账号说明
-- ====================================================
-- 申请人账号1：
--   用户名：applicant1
--   密码：123456
--   姓名：张三
--
-- 申请人账号2：
--   用户名：applicant2
--   密码：123456
--   姓名：李四
--
-- 审核员账号1：
--   用户名：reviewer1
--   密码：123456
--   姓名：王审核
--
-- 审核员账号2：
--   用户名：reviewer2
--   密码：123456
--   姓名：赵审核
-- ====================================================
