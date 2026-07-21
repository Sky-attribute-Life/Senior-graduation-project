CREATE DATABASE IF NOT EXISTS public_opinion_analysis DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE public_opinion_analysis;

CREATE TABLE IF NOT EXISTS sys_permission (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(80) NOT NULL UNIQUE,
  name VARCHAR(80) NOT NULL,
  module VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS sys_role (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(50) NOT NULL UNIQUE,
  name VARCHAR(80) NOT NULL,
  description VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS sys_user (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  nickname VARCHAR(255),
  avatar VARCHAR(255),
  phone VARCHAR(255),
  bio VARCHAR(500),
  status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS sys_user_role (
  user_id BIGINT NOT NULL,
  role_id BIGINT NOT NULL,
  PRIMARY KEY (user_id, role_id),
  CONSTRAINT fk_user_role_user FOREIGN KEY (user_id) REFERENCES sys_user(id),
  CONSTRAINT fk_user_role_role FOREIGN KEY (role_id) REFERENCES sys_role(id)
);

CREATE TABLE IF NOT EXISTS sys_role_permission (
  role_id BIGINT NOT NULL,
  permission_id BIGINT NOT NULL,
  PRIMARY KEY (role_id, permission_id),
  CONSTRAINT fk_role_permission_role FOREIGN KEY (role_id) REFERENCES sys_role(id),
  CONSTRAINT fk_role_permission_permission FOREIGN KEY (permission_id) REFERENCES sys_permission(id)
);

CREATE TABLE IF NOT EXISTS data_source (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  platform VARCHAR(255),
  type VARCHAR(255),
  url VARCHAR(255),
  collected_at DATETIME,
  remark VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS opinion_data (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  content VARCHAR(1000) NOT NULL,
  keyword VARCHAR(255),
  source_platform VARCHAR(255),
  data_type VARCHAR(255),
  clean_status VARCHAR(255) DEFAULT 'RAW',
  collected_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS sentiment_result (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  opinion_data_id BIGINT,
  content VARCHAR(1000),
  sentiment VARCHAR(255),
  score DOUBLE,
  keywords VARCHAR(255),
  analyzed_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS warning_rule (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255),
  keywords VARCHAR(255),
  negative_ratio_threshold DOUBLE,
  growth_threshold INT,
  enabled BIT DEFAULT 1
);

CREATE TABLE IF NOT EXISTS warning_info (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  warning_type VARCHAR(255),
  level VARCHAR(255),
  related_text VARCHAR(1000),
  status VARCHAR(255) DEFAULT 'PENDING',
  warning_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS opinion_report (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255),
  content VARCHAR(2000),
  category VARCHAR(255),
  sentiment VARCHAR(255),
  suggestion VARCHAR(255),
  status VARCHAR(255) DEFAULT 'DRAFT',
  published_at DATETIME
);

INSERT IGNORE INTO sys_permission (id, code, name, module) VALUES
  (1, 'dashboard:view', '查看数据看板', '可视化分析'),
  (2, 'opinion:manage', '管理舆情数据', '舆情数据采集'),
  (3, 'sentiment:analyze', '情感分类分析', '情感分类'),
  (4, 'warning:manage', '管理舆情预警', '舆情预警'),
  (5, 'report:manage', '管理舆情信息', '舆情信息'),
  (6, 'system:manage', '管理用户角色权限', '系统管理');

INSERT IGNORE INTO sys_role (id, code, name, description) VALUES
  (1, 'ADMIN', '系统管理员', '拥有全部功能权限'),
  (2, 'ANALYST', '舆情分析员', '负责舆情数据分析和预警处理'),
  (3, 'USER', '普通用户', '可查看看板和维护个人信息');

INSERT IGNORE INTO sys_role_permission (role_id, permission_id) VALUES
  (1,1),(1,2),(1,3),(1,4),(1,5),(1,6),
  (2,1),(2,2),(2,3),(2,4),(2,5),
  (3,1);

INSERT IGNORE INTO sys_user (id, username, password, nickname, phone, bio, status) VALUES
  (1, 'admin', '123456', '系统管理员', '13800000000', '默认管理员账号', 'ACTIVE');

INSERT IGNORE INTO sys_user_role (user_id, role_id) VALUES (1, 1);

INSERT IGNORE INTO data_source (id, platform, type, url, collected_at, remark) VALUES
  (1, '新闻评论', 'NEWS', 'https://news.example.com', NOW(), '示例新闻评论来源'),
  (2, '社交平台', 'SOCIAL', 'https://social.example.com', NOW(), '示例社交平台来源');

INSERT IGNORE INTO opinion_data (id, content, keyword, source_platform, data_type, clean_status, collected_at) VALUES
  (1, '产品服务体验很好，公众反馈积极，整体满意度提升。', '服务体验', '新闻评论', 'COMMENT', 'CLEANED', NOW()),
  (2, '系统故障引发大量投诉，负面舆情风险需要持续监测。', '系统故障', '社交平台', 'POST', 'CLEANED', NOW()),
  (3, '多数用户保持中性态度，关注后续处理结果。', '处理结果', '论坛留言', 'FORUM', 'CLEANED', NOW());

INSERT IGNORE INTO sentiment_result (id, opinion_data_id, content, sentiment, score, keywords, analyzed_at) VALUES
  (1, 1, '产品服务体验很好，公众反馈积极，整体满意度提升。', 'POSITIVE', 0.3, '产品服务,体验很好,公众反馈', NOW()),
  (2, 2, '系统故障引发大量投诉，负面舆情风险需要持续监测。', 'NEGATIVE', -0.4, '系统故障,大量投诉,负面舆情', NOW()),
  (3, 3, '多数用户保持中性态度，关注后续处理结果。', 'NEUTRAL', 0.0, '多数用户,中性态度,处理结果', NOW());

INSERT IGNORE INTO warning_rule (id, name, keywords, negative_ratio_threshold, growth_threshold, enabled) VALUES
  (1, '负面舆情比例预警', '投诉,故障,风险', 0.4, 30, 1);

INSERT IGNORE INTO warning_info (id, warning_type, level, related_text, status, warning_time) VALUES
  (1, '负面舆情监测', 'HIGH', '系统故障引发大量投诉，负面舆情风险需要持续监测。', 'PENDING', NOW());

INSERT IGNORE INTO opinion_report (id, title, content, category, sentiment, suggestion, status, published_at) VALUES
  (1, '服务体验舆情日报', '当前服务体验相关舆情整体偏正面。', '日报', 'POSITIVE', '继续跟踪用户反馈。', 'PUBLISHED', NOW());
