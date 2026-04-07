-- Computing Power Cloud Database Schema
-- Version: v1.1.1
-- Date: 2026-04-07

CREATE DATABASE IF NOT EXISTS cpc_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE cpc_db;

-- 1. 用户表
CREATE TABLE IF NOT EXISTS `users` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '加密后的密码',
    `email` VARCHAR(100) UNIQUE COMMENT '电子邮箱',
    `phone` VARCHAR(20) UNIQUE COMMENT '手机号',
    `balance` DECIMAL(10, 2) DEFAULT 0.00 COMMENT '账户余额',
    `status` TINYINT DEFAULT 1 COMMENT '用户状态: 0-禁用, 1-正常',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB COMMENT='用户基本信息表';

-- 2. 区域表
CREATE TABLE IF NOT EXISTS `regions` (
    `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '区域ID',
    `name` VARCHAR(50) NOT NULL UNIQUE COMMENT '区域名称',
    `description` VARCHAR(255) COMMENT '区域描述'
) ENGINE=InnoDB COMMENT='连接区域表';

-- 3. GPU资源表
CREATE TABLE IF NOT EXISTS `gpu_resources` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '资源ID',
    `name` VARCHAR(100) NOT NULL COMMENT 'GPU型号 (如 H800, RTX 4090)',
    `vram` VARCHAR(20) COMMENT '显存大小 (如 80GB)',
    `host` VARCHAR(100) COMMENT '主机名称 (如 Local5-H800-1)',
    `region_id` INT COMMENT '所属区域ID',
    `cpu_info` VARCHAR(100) COMMENT 'CPU信息 (如 6核/Intel 8460Y)',
    `ram_info` VARCHAR(50) COMMENT '内存信息 (如 140GB)',
    `system_disk` VARCHAR(50) COMMENT '系统盘大小 (如 50GB)',
    `data_disk` VARCHAR(50) COMMENT '数据盘大小 (如 800GB)',
    `total_gpu` INT DEFAULT 1 COMMENT '总GPU数量',
    `available_gpu` INT DEFAULT 1 COMMENT '可用GPU数量',
    `price` DECIMAL(10, 3) NOT NULL COMMENT '单价',
    `unit` VARCHAR(20) DEFAULT '卡/分钟' COMMENT '计费单位',
    `status` TINYINT DEFAULT 1 COMMENT '资源状态: 0-占用, 1-空闲, 2-维护',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`region_id`) REFERENCES `regions`(`id`)
) ENGINE=InnoDB COMMENT='GPU算力资源表';

-- 4. 订单表
CREATE TABLE IF NOT EXISTS `orders` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '订单ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `gpu_resource_id` BIGINT NOT NULL COMMENT 'GPU资源ID',
    `billing_type` VARCHAR(20) COMMENT '计费方式: minute, day, week, month',
    `start_time` DATETIME COMMENT '开始使用时间',
    `end_time` DATETIME COMMENT '结束使用时间',
    `total_price` DECIMAL(10, 2) COMMENT '订单总价',
    `status` TINYINT DEFAULT 1 COMMENT '订单状态: 1-运行中, 2-已结束, 3-欠费停机',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
    FOREIGN KEY (`user_id`) REFERENCES `users`(`id`),
    FOREIGN KEY (`gpu_resource_id`) REFERENCES `gpu_resources`(`id`)
) ENGINE=InnoDB COMMENT='算力租用订单表';

-- 插入初始区域数据
INSERT INTO `regions` (`name`) VALUES 
('安徽A区'), ('安徽B区'), ('北京A区'), ('北京B区'), ('华为昇腾专区'), 
('摩尔线程专区'), ('内蒙古B区'), ('西北B区'), ('A800专区'), ('海外');

-- 插入初始用户数据 (密码: 123456)
INSERT INTO `users` (`username`, `password`, `email`, `phone`, `balance`, `status`) VALUES 
('admin', '123456', 'admin@cpc.com', '13800000000', 1000.00, 1),
('user1', '123456', 'user1@cpc.com', '13811111111', 100.00, 1);

-- 插入初始GPU资源示例数据
INSERT INTO `gpu_resources` (`name`, `vram`, `host`, `region_id`, `cpu_info`, `ram_info`, `system_disk`, `data_disk`, `total_gpu`, `available_gpu`, `price`, `unit`, `status`) VALUES 
('H800', '80GB', 'Local5-H800-1', 1, '6核/Inte 8460Y', '140GB', '50GB', '800GB', 1, 1, 0.101, '卡/分钟', 1),
('RTX 4090', '24GB', 'Server-4090-A', 4, '16核/AMD 7950X', '64GB', '100GB', '2TB', 8, 4, 0.080, '卡/分钟', 1),
('RTX 3090', '24GB', 'Node-3090-01', 2, '8核/i9-12900K', '32GB', '50GB', '500GB', 1, 1, 0.040, '卡/分钟', 1),
('A100', '40GB', 'Compute-A100-B', 3, '32核/Platinum 8358', '128GB', '200GB', '1TB', 2, 0, 0.250, '卡/分钟', 0),
('H100', '80GB', 'AI-H100-Ultra', 8, '64核/Sapphire Rapids', '256GB', '500GB', '4TB', 4, 2, 0.500, '卡/分钟', 1),
('A800', '80GB', 'A800-Special-01', 9, '12核/Intel 8468V', '128GB', '100GB', '1.5TB', 1, 1, 0.150, '卡/分钟', 1),
('RTX 4090', '24GB', 'Global-4090-HK', 10, '16核/AMD 7950X', '64GB', '100GB', '2TB', 4, 4, 0.095, '卡/分钟', 1),
('华为昇腾 910B', '32GB', 'Ascend-910B-01', 5, '鲲鹏 920', '128GB', '100GB', '1TB', 8, 8, 0.120, '卡/分钟', 1);
