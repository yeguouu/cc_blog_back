-- =============================================================
-- 测试数据插入脚本（MySQL）
-- 说明：执行顺序遵循外键依赖，先分类后文章/项目，先资源分类后条目。
-- 密码统一为明文 admin123 的 SHA-256 值。
-- =============================================================

-- ---------------------------------------------------------------
-- 1. 用户表 user（5 条）
-- ---------------------------------------------------------------
INSERT INTO `user` (`username`, `password`, `nickname`, `email`, `role`, `avatar`, `token`, `created_at`, `updated_at`) VALUES
('admin',  '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', '管理员',  'admin@example.com',  'admin',  'https://cdn.example.com/avatar/admin.png',  NULL, NOW(), NOW()),
('editor', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', '小编',    'editor@example.com', 'editor', 'https://cdn.example.com/avatar/editor.png', NULL, NOW(), NOW()),
('tom',    '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', '汤姆',    'tom@example.com',    'user',   'https://cdn.example.com/avatar/tom.png',    NULL, NOW(), NOW()),
('jerry',  '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', '杰瑞',    'jerry@example.com',  'user',   'https://cdn.example.com/avatar/jerry.png',  NULL, NOW(), NOW()),
('alice',  '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', '爱丽丝',  'alice@example.com',  'user',   'https://cdn.example.com/avatar/alice.png',  NULL, NOW(), NOW());

-- ---------------------------------------------------------------
-- 2. 分类表 category（5 条，id=1~5）
-- ---------------------------------------------------------------
INSERT INTO `category` (`name`, `description`) VALUES
('后端开发', '服务端、数据库、架构相关文章'),
('前端开发', 'Vue、React、CSS 等前端技术'),
('运维部署', 'Docker、CI/CD、服务器运维'),
('读书笔记', '技术书籍与随笔'),
('生活随记', '日常生活与感悟');

-- ---------------------------------------------------------------
-- 3. 文章表 article（5 条，引用 category 1~5）
-- ---------------------------------------------------------------
INSERT INTO `article` (`title`, `content`, `summary`, `cover_url`, `category_id`, `status`, `view_count`, `created_at`, `updated_at`) VALUES
('Spring Boot 入门实战', '<p>本文介绍 Spring Boot 的核心概念与快速上手。</p>', 'Spring Boot 快速入门指南', 'https://cdn.example.com/cover/springboot.png', 1, 1, 128, NOW(), NOW()),
('MyBatis-Plus 分页详解', '<p>讲解 MyBatis-Plus 分页插件的配置与使用。</p>', '分页插件配置与实践',       'https://cdn.example.com/cover/mp.png',        1, 1, 96,  NOW(), NOW()),
('Vue3 组合式 API 指南',  '<p>Composition API 的用法与最佳实践。</p>',        'Vue3 组合式 API 详解',     'https://cdn.example.com/cover/vue3.png',      2, 1, 210, NOW(), NOW()),
('Docker 容器化部署',    '<p>使用 Docker 部署 Spring Boot 应用。</p>',       '容器化部署实战',           'https://cdn.example.com/cover/docker.png',    3, 1, 75,  NOW(), NOW()),
('《重构》读书笔记',      '<p>整理《重构》一书的核心要点。</p>',              '重构核心思想摘录',          NULL,                                          4, 0, 12,  NOW(), NOW());

-- ---------------------------------------------------------------
-- 4. 生活记录表 life_record（5 条，images/tags 为 JSON）
-- ---------------------------------------------------------------
INSERT INTO `life_record` (`content`, `date`, `images`, `tags`, `year`, `created_at`) VALUES
('周末去爬山，风景很美。', '2026-03-15', '["https://cdn.example.com/life/mountain1.jpg","https://cdn.example.com/life/mountain2.jpg"]', '["户外","登山"]',   2026, NOW()),
('尝试做了一次提拉米苏。', '2026-04-02', '["https://cdn.example.com/life/cake.jpg"]',                                                   '["美食","甜点"]',   2026, NOW()),
('参加了一场技术沙龙。',   '2026-05-20', '[]',                                                                                        '["技术","社交"]',   2026, NOW()),
('城市夜跑打卡 5 公里。',  '2025-11-08', '["https://cdn.example.com/life/run.jpg"]',                                                   '["运动","跑步"]',   2025, NOW()),
('读完一本好书，收获满满。', '2025-12-25', '["https://cdn.example.com/life/book.jpg"]',                                                 '["读书","随笔"]',   2025, NOW());

-- ---------------------------------------------------------------
-- 5. 项目表 project（5 条，tech_stack 为 JSON）
-- ---------------------------------------------------------------
INSERT INTO `project` (`title`, `description`, `cover_url`, `category_id`, `tech_stack`, `github_url`, `demo_url`, `status`, `view_count`, `created_at`, `updated_at`) VALUES
('个人博客系统',   '基于 Spring Boot + Vue3 的全栈博客。',      'https://cdn.example.com/proj/blog.png',    1, '["Spring Boot","MyBatis-Plus","Vue3","MySQL"]', 'https://github.com/example/blog',    'https://demo.example.com/blog',    1, 320, NOW(), NOW()),
('后台管理模板',   '通用中后台管理系统脚手架。',                'https://cdn.example.com/proj/admin.png',   2, '["Vue3","Element Plus","TypeScript","Vite"]',   'https://github.com/example/admin',   'https://demo.example.com/admin',   1, 158, NOW(), NOW()),
('CI/CD 流水线',   '基于 GitHub Actions 的自动化部署方案。',    'https://cdn.example.com/proj/cicd.png',    3, '["Docker","GitHub Actions","Nginx"]',           'https://github.com/example/cicd',    NULL,                               1, 64,  NOW(), NOW()),
('资源导航站',     '收藏与分类各类开发工具与资源。',            'https://cdn.example.com/proj/nav.png',     2, '["React","Next.js","Tailwind CSS"]',            'https://github.com/example/nav',     'https://demo.example.com/nav',     1, 89,  NOW(), NOW()),
('待办清单小工具', '一个轻量的本地待办事项应用。',              NULL,                                       1, '["Spring Boot","H2","Thymeleaf"]',              'https://github.com/example/todo',    NULL,                               0, 5,   NOW(), NOW());

-- ---------------------------------------------------------------
-- 6. 资源分类表 resource_category（4 条，id=1~4）
-- ---------------------------------------------------------------
INSERT INTO `resource_category` (`title`, `icon`, `sort`) VALUES
('开发工具', 'tool',     1),
('学习文档', 'book',     2),
('设计素材', 'picture',  3),
('效率软件', 'rocket',   4);

-- ---------------------------------------------------------------
-- 7. 资源条目表 resource_item（5 条，引用 resource_category 1~4）
-- ---------------------------------------------------------------
INSERT INTO `resource_item` (`category_id`, `name`, `description`, `url`, `tag`, `sort`) VALUES
(1, 'VS Code',      '强大的跨平台代码编辑器',       'https://code.visualstudio.com',  '编辑器', 1),
(1, 'Postman',      'API 调试与测试工具',           'https://www.postman.com',        '接口',   2),
(2, 'MDN Web Docs', '权威的前端技术文档',           'https://developer.mozilla.org',  '文档',   1),
(3, 'Figma',        '在线协作设计工具',             'https://www.figma.com',          '设计',   1),
(4, 'Notion',       '一体化笔记与协作平台',         'https://www.notion.so',          '效率',   1);
