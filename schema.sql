-- 校园装备共享平台 数据库初始化脚本
-- 请先创建数据库：CREATE DATABASE gear_share CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE gear_share;

CREATE TABLE IF NOT EXISTS gear_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    brand VARCHAR(50),
    condition_level VARCHAR(50) NOT NULL,
    description VARCHAR(500),
    location VARCHAR(200),
    contact VARCHAR(100) NOT NULL,
    status VARCHAR(20) DEFAULT '可借用',
    max_borrow_days INT DEFAULT 7,
    create_time DATETIME,
    update_time DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 示例测试数据
INSERT INTO gear_item (name, category, brand, condition_level, description, location, contact, status, max_borrow_days, create_time, update_time) VALUES
('索尼 A6400 相机', '摄影摄像', 'Sony', '九成新', '含18-135镜头，电池充满，适合活动拍摄。', '东区宿舍楼下', 'wx_camera123', '可借用', 3, NOW(), NOW()),
('大疆 Mini 3 无人机', '摄影摄像', 'DJI', '八成新', '可飞约25分钟，适合航拍校园。注意安全。', '图书馆门口', 'qq666666', '可借用', 2, NOW(), NOW()),
('便携投影仪', '电子产品', '极米', '九成新', '1080P，适合宿舍看电影或小组演示。', '西区食堂', 'phone13900001111', '可借用', 5, NOW(), NOW()),
('羽毛球拍套装', '运动器材', '尤尼克斯', '可用', '两支拍+球，适合日常运动。', '体育馆', 'wx_sport888', '可借用', 7, NOW(), NOW());
