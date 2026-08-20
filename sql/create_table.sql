-- =============================================
-- 用户表 (user)
-- =============================================
CREATE TABLE IF NOT EXISTS `user` (
    `id`              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `username`        VARCHAR(50)  NOT NULL              COMMENT '用户名',
    `password`        VARCHAR(255) NOT NULL              COMMENT '密码（加密存储）',
    `nickname`        VARCHAR(50)  DEFAULT NULL          COMMENT '昵称',
    `email`           VARCHAR(100) DEFAULT NULL          COMMENT '邮箱',
    `phone`           VARCHAR(20)  DEFAULT NULL          COMMENT '手机号',
    `avatar`          VARCHAR(500) DEFAULT NULL          COMMENT '头像URL',
    `role`            VARCHAR(20)  NOT NULL DEFAULT 'user' COMMENT '角色: admin / user',
    `status`          TINYINT      NOT NULL DEFAULT 1    COMMENT '状态: 0-禁用, 1-启用',
    `last_login_time` DATETIME     DEFAULT NULL          COMMENT '最后登录时间',
    `create_time`      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `is_delete`         TINYINT      NOT NULL DEFAULT 0    COMMENT '逻辑删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_email` (`email`),
    KEY `idx_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- =============================================
-- 图片表 (picture)
-- =============================================
CREATE TABLE IF NOT EXISTS `picture` (
    `id`              BIGINT       NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
    `url`             VARCHAR(512) NOT NULL                 COMMENT '图片URL',
    `thumbnail_url`   varchar(512) NULL                     COMMENT '缩略图 url'
    `name`            VARCHAR(128) NOT NULL                 COMMENT '图片名称',
    `introduction`    VARCHAR(512) NULL                     COMMENT '简介',
    `category`        VARCHAR(64)  NULL                     COMMENT '分类',
    `tags`            VARCHAR(512) NULL                     COMMENT '标签（JSON数组）',
    `pic_size`        BIGINT       NULL                     COMMENT '图片体积',
    `pic_width`       INT          NULL                     COMMENT '图片宽度',
    `pic_height`      INT          NULL                     COMMENT '图片高度',
    `pic_scale`       DOUBLE       NULL                     COMMENT '图片宽高比例',
    `pic_format`      VARCHAR(32)  NULL                     COMMENT '图片格式',
    `user_id`         BIGINT       NOT NULL                 COMMENT '创建用户ID',
    `review_status`   INT          NOT NULL DEFAULT 0       COMMENT '审核状态：0-待审核; 1-通过; 2-拒绝',
    `review_message`  VARCHAR(512) NULL                     COMMENT '审核信息',
    `reviewer_id`     BIGINT       NULL                     COMMENT '审核人ID',
    `review_time`     DATETIME     NULL                     COMMENT '审核时间',
    `spaceId`         bigint       NULL                     COMMENT '空间 id（为空表示公共空间）'
    `create_time`     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `edit_time`       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '编辑时间',
    `update_time`     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `is_delete`       TINYINT      NOT NULL DEFAULT 0       COMMENT '是否删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_name` (`name`),
    KEY `idx_introduction` (`introduction`),
    KEY `idx_category` (`category`),
    KEY `idx_tags` (`tags`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_review_status` (`review_status`)
    KEY `idx_spaceId` (`spaceId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='图片表';


-- =============================================
-- 空间表
-- =============================================
CREATE TABLE IF NOT EXISTS `space` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `space_name`  VARCHAR(128) NULL                     COMMENT '空间名称',
    `space_level` INT          NULL DEFAULT 0           COMMENT '空间级别：0-普通版 1-专业版 2-旗舰版',
    `max_size`    BIGINT       NULL DEFAULT 0           COMMENT '空间图片的最大总大小',
    `max_count`   BIGINT       NULL DEFAULT 0           COMMENT '空间图片的最大数量',
    `total_size`  BIGINT       NULL DEFAULT 0           COMMENT '当前空间下图片的总大小',
    `total_count` BIGINT       NULL DEFAULT 0           COMMENT '当前空间下的图片数量',
    `user_id`     BIGINT       NOT NULL                 COMMENT '创建用户ID',
    `space_type`  INT          NOT NULL DEFAULT 0       COMMENT '空间类型：0-私有 1-团队';
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `edit_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '编辑时间',
    `update_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `is_delete`   TINYINT      NOT NULL DEFAULT 0       COMMENT '是否删除: 0-未删除, 1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_space_name` (`space_name`),
    KEY `idx_space_level` (`space_level`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='空间表';


-- =============================================
-- 空间成员表
-- =============================================
CREATE TABLE IF NOT EXISTS `space_user` (
    `id`          BIGINT       NOT NULL  AUTO_INCREMENT COMMENT '主键ID',
    `space_id`    BIGINT       NOT NULL                 COMMENT '空间ID',
    `user_id`     BIGINT       NOT NULL                 COMMENT '用户ID',
    `space_role`  VARCHAR(128) NULL DEFAULT 'viewer'    COMMENT '空间角色：viewer/editor/admin',
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_space_id_user_id` (`space_id`, `user_id`),
    KEY `idx_space_id` (`space_id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='空间成员表';