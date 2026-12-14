# 校园装备共享平台

## 项目简介
这是一个面向大学生的**装备共享平台**。同学们可以发布自己闲置的相机、无人机、投影仪、运动器材、工具等，供其他同学借用，实现资源共享、互帮互助。

主题与前一个“时尚交换”完全不同：侧重实用装备借用而非衣物交换。

## 技术栈
- Spring Boot **4.1.1**
- Java **21**
- MySQL 8
- Maven
- Thymeleaf + Bootstrap 5
- Spring Data JPA

## 项目结构
```
src/main/java/com/campus/gearshare/
├── controller/GearItemController.java
├── entity/GearItem.java
├── repository/GearItemRepository.java
├── service/GearItemService.java
└── GearShareApplication.java
src/main/resources/
├── application.yml
├── templates/   # index / list / add / edit / view
└── static/css/style.css
```

## 核心功能（CRUD）
- **新增**：发布可借用装备
- **查询**：列表展示 + 名称模糊搜索 + 详情查看
- **修改**：编辑信息、标记已借出 / 可借用
- **删除**：删除装备

所有操作通过页面完成，并与 MySQL 真实交互。

## 拓展功能
- 首页展示可借用装备
- 条件搜索
- 借用状态管理
- 最长借用天数
- 表单验证
- 蓝色科技风格界面

## 运行步骤
1. 创建数据库：
   ```sql
   CREATE DATABASE gear_share CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
2. 修改 `application.yml` 中的数据库用户名和密码。
3. 运行：
   ```bash
   mvn spring-boot:run
   ```
4. 访问：http://localhost:8080

## 现场演示建议
介绍主题、分层结构，完整演示新增、查询、修改、删除及状态切换。

## AI 使用说明
基础代码借助 AI 生成，本人独立完成选题、需求设计、数据库设计、页面优化与调试验证。

---
**功能完整、界面清晰、主题新颖，适合期中考核。**
