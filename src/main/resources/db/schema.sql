-- =============================================================
-- 后端接口配套建表脚本（MySQL）
-- 说明：本脚本供参考执行，项目未配置自动初始化。
-- 字符集统一 utf8mb4。
-- =============================================================

-- 1. 用户表
CREATE TABLE IF NOT EXISTS `user` (
    `id`         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username`   VARCHAR(64)  NOT NULL COMMENT '用户名',
    `password`   VARCHAR(128) NOT NULL COMMENT '密码（SHA-256 加密）',
    `nickname`   VARCHAR(64)  DEFAULT NULL COMMENT '昵称',
    `email`      VARCHAR(128) DEFAULT NULL COMMENT '邮箱',
    `role`       VARCHAR(32)  DEFAULT NULL COMMENT '角色',
    `avatar`     VARCHAR(255) DEFAULT NULL COMMENT '头像地址',
    `token`      VARCHAR(64)  DEFAULT NULL COMMENT '当前登录 token',
    `created_at` DATETIME     DEFAULT NULL COMMENT '创建时间',
    `updated_at` DATETIME     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 种子数据：用户名 admin / 密码 admin123（SHA-256）
INSERT INTO `user` (`username`, `password`, `nickname`, `email`, `role`, `avatar`, `created_at`, `updated_at`)
VALUES ('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9',
        '管理员', 'admin@example.com', 'admin', NULL, NOW(), NOW());

-- 2. 分类表
CREATE TABLE IF NOT EXISTS `category` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name`        VARCHAR(64)  NOT NULL COMMENT '分类名称',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '分类描述',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分类表';

-- 3. 文章表
CREATE TABLE IF NOT EXISTS `article` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `title`       VARCHAR(255) NOT NULL COMMENT '标题',
    `content`     LONGTEXT     COMMENT '内容（HTML）',
    `summary`     VARCHAR(500) DEFAULT NULL COMMENT '摘要',
    `cover_url`   VARCHAR(255) DEFAULT NULL COMMENT '封面地址',
    `category_id` BIGINT       DEFAULT NULL COMMENT '分类ID',
    `status`      INT          DEFAULT 0 COMMENT '状态：1 已发布 / 0 草稿',
    `view_count`  INT          DEFAULT 0 COMMENT '浏览量',
    `created_at`  DATETIME     DEFAULT NULL COMMENT '创建时间',
    `updated_at`  DATETIME     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_category_id` (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章表';

-- 4. 生活记录表（images/tags 以 JSON 存储）
CREATE TABLE IF NOT EXISTS `life_record` (
    `id`         BIGINT   NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `content`    TEXT     COMMENT '内容',
    `date`       VARCHAR(32) DEFAULT NULL COMMENT '日期',
    `images`     JSON     DEFAULT NULL COMMENT '图片列表（JSON）',
    `tags`       JSON     DEFAULT NULL COMMENT '标签列表（JSON）',
    `year`       INT      DEFAULT NULL COMMENT '年份',
    `created_at` DATETIME DEFAULT NULL COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='生活记录表';

-- 5. 项目表（tech_stack 以 JSON 存储）
CREATE TABLE IF NOT EXISTS `project` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `title`       VARCHAR(255) NOT NULL COMMENT '标题',
    `description` TEXT         COMMENT '描述',
    `cover_url`   VARCHAR(255) DEFAULT NULL COMMENT '封面地址',
    `category_id` BIGINT       DEFAULT NULL COMMENT '分类ID',
    `tech_stack`  JSON         DEFAULT NULL COMMENT '技术栈（JSON）',
    `github_url`  VARCHAR(255) DEFAULT NULL COMMENT 'GitHub 地址',
    `demo_url`    VARCHAR(255) DEFAULT NULL COMMENT '演示地址',
    `status`      INT          DEFAULT 0 COMMENT '状态',
    `view_count`  INT          DEFAULT 0 COMMENT '浏览量',
    `created_at`  DATETIME     DEFAULT NULL COMMENT '创建时间',
    `updated_at`  DATETIME     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='项目表';

-- 6. 资源分类表
CREATE TABLE IF NOT EXISTS `resource_category` (
    `id`    BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `title` VARCHAR(64)  NOT NULL COMMENT '分类标题',
    `icon`  VARCHAR(64)  DEFAULT NULL COMMENT '图标',
    `sort`  INT          DEFAULT 0 COMMENT '排序',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资源分类表';

-- 7. 资源条目表
CREATE TABLE IF NOT EXISTS `resource_item` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `category_id` BIGINT       NOT NULL COMMENT '所属资源分类ID',
    `name`        VARCHAR(128) NOT NULL COMMENT '名称',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '描述',
    `url`         VARCHAR(255) DEFAULT NULL COMMENT '链接地址',
    `tag`         VARCHAR(64)  DEFAULT NULL COMMENT '标签',
    `sort`        INT          DEFAULT 0 COMMENT '排序',
    PRIMARY KEY (`id`),
    KEY `idx_resource_category_id` (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资源条目表';
