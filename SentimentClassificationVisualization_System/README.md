# Public Opinion Sentiment Analysis System

基于 Spring Boot + Vue + Ant Design Vue 的网络舆情情感分类与可视化分析系统。

## 目录

- `backend`: Spring Boot 后端，RESTful API，Controller / Service / Repository 三层结构。
- `frontend`: Vue 3 前端，后台管理布局，包含登录、看板、CRUD、情感分析等页面。
- `init.sql`: MySQL 初始化脚本，包含表结构、角色权限和示例数据。

## 启动

1. 在 MySQL 中执行 `init.sql`。
2. 双击 `start-backend.bat` 启动后端。
3. 双击 `start-frontend.bat` 启动前端。
4. 浏览器访问 `http://localhost:5173`。

默认账号：admin / 123456。
