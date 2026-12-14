-- 本地 H2 预览示例数据（幂等：重复启动不会产生重复行）
MERGE INTO gear_item (name, category, brand, condition_level, description, location, contact, status, max_borrow_days, create_time, update_time) KEY(name) VALUES
('索尼 A6400 相机', '摄影摄像', 'Sony', '九成新', '含18-135镜头，电池充满，适合活动拍摄。', '东区宿舍楼下', 'wx_camera123', '可借用', 3, DATEADD('MINUTE', -25, CURRENT_TIMESTAMP), DATEADD('MINUTE', -25, CURRENT_TIMESTAMP)),
('大疆 Mini 3 无人机', '摄影摄像', 'DJI', '八成新', '可飞约25分钟，适合航拍校园。注意安全。', '图书馆门口', 'qq666666', '可借用', 2, DATEADD('HOUR', -3, CURRENT_TIMESTAMP), DATEADD('HOUR', -3, CURRENT_TIMESTAMP)),
('便携投影仪', '电子产品', '极米', '九成新', '1080P，适合宿舍看电影或小组演示。', '西区食堂', 'phone13900001111', '可借用', 5, DATEADD('DAY', -1, CURRENT_TIMESTAMP), DATEADD('DAY', -1, CURRENT_TIMESTAMP)),
('羽毛球拍套装', '运动器材', '尤尼克斯', '可用', '两支拍+球，适合日常运动。', '体育馆', 'wx_sport888', '可借用', 7, DATEADD('DAY', -2, CURRENT_TIMESTAMP), DATEADD('DAY', -2, CURRENT_TIMESTAMP));