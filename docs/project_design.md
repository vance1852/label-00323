# 个人官网 - 项目设计文档

## 1. 系统架构

```mermaid
flowchart TD
    subgraph Client["客户端"]
        Browser["浏览器"]
    end

    subgraph Frontend["前端 - Nuxt 3"]
        Pages["Pages"]
        Components["Components"]
        Composables["Composables"]
        Store["Pinia Store"]
        Middleware["Auth Middleware"]
    end

    subgraph Backend["后端 - Spring Boot"]
        Controller["Controller Layer"]
        Service["Service Layer"]
        Mapper["Mapper Layer"]
        Security["JWT Security"]
    end

    subgraph Database["数据库"]
        MySQL["MySQL 8.0"]
    end

    Browser --> Pages
    Pages --> Components
    Pages --> Composables
    Composables --> Store
    Middleware --> Security
    Store --> Controller
    Controller --> Service
    Service --> Mapper
    Mapper --> MySQL
```

## 2. ER 图

```mermaid
erDiagram
    USER {
        bigint id PK
        varchar username
        varchar password
        varchar nickname
        varchar avatar
        varchar email
        text bio
        datetime created_at
        datetime updated_at
    }

    ARTICLE {
        bigint id PK
        varchar title
        text content
        varchar cover_image
        bigint category_id FK
        bigint user_id FK
        int view_count
        int status
        datetime published_at
        datetime created_at
        datetime updated_at
    }

    CATEGORY {
        bigint id PK
        varchar name
        varchar description
        int sort_order
        datetime created_at
    }

    SKILL {
        bigint id PK
        varchar name
        int proficiency
        varchar icon
        int sort_order
    }

    EXPERIENCE {
        bigint id PK
        varchar company
        varchar position
        varchar description
        date start_date
        date end_date
        int sort_order
    }

    USER ||--o{ ARTICLE : writes
    CATEGORY ||--o{ ARTICLE : contains
```

## 3. 接口清单

### 3.1 认证模块 (AuthController)

| Method | Endpoint          | Description      |
| ------ | ----------------- | ---------------- |
| POST   | /api/auth/login   | 用户登录         |
| POST   | /api/auth/logout  | 用户登出         |
| GET    | /api/auth/profile | 获取当前用户信息 |

### 3.2 文章模块 (ArticleController)

| Method | Endpoint          | Description        |
| ------ | ----------------- | ------------------ |
| GET    | /api/articles     | 获取文章列表(分页) |
| GET    | /api/articles/:id | 获取文章详情       |
| POST   | /api/articles     | 创建文章           |
| PUT    | /api/articles/:id | 更新文章           |
| DELETE | /api/articles/:id | 删除文章           |

### 3.3 分类模块 (CategoryController)

| Method | Endpoint            | Description  |
| ------ | ------------------- | ------------ |
| GET    | /api/categories     | 获取所有分类 |
| POST   | /api/categories     | 创建分类     |
| PUT    | /api/categories/:id | 更新分类     |
| DELETE | /api/categories/:id | 删除分类     |

### 3.4 个人信息模块 (ProfileController)

| Method | Endpoint             | Description  |
| ------ | -------------------- | ------------ |
| GET    | /api/profile         | 获取个人简介 |
| PUT    | /api/profile         | 更新个人简介 |
| GET    | /api/skills          | 获取技能列表 |
| POST   | /api/skills          | 添加技能     |
| PUT    | /api/skills/:id      | 更新技能     |
| DELETE | /api/skills/:id      | 删除技能     |
| GET    | /api/experiences     | 获取经历列表 |
| POST   | /api/experiences     | 添加经历     |
| PUT    | /api/experiences/:id | 更新经历     |
| DELETE | /api/experiences/:id | 删除经历     |

## 4. UI/UX 规范

### 4.1 色彩系统

| 用途           | 色值    | 说明        |
| -------------- | ------- | ----------- |
| Primary        | #3B82F6 | 主色调-蓝色 |
| Primary Dark   | #1D4ED8 | 主色调深色  |
| Secondary      | #10B981 | 辅助色-绿色 |
| Background     | #F8FAFC | 页面背景    |
| Card           | #FFFFFF | 卡片背景    |
| Text Primary   | #1E293B | 主文字      |
| Text Secondary | #64748B | 次要文字    |
| Border         | #E2E8F0 | 边框色      |

### 4.2 字体规范

- 标题字体: Inter, system-ui
- 正文字体: Inter, system-ui
- 代码字体: JetBrains Mono, monospace

### 4.3 间距规范

- xs: 4px
- sm: 8px
- md: 16px
- lg: 24px
- xl: 32px
- 2xl: 48px

### 4.4 圆角规范

- 按钮: 8px
- 卡片: 12px
- 输入框: 8px
- 头像: 50%

### 4.5 阴影规范

- Card Shadow: 0 1px 3px rgba(0,0,0,0.1)
- Hover Shadow: 0 4px 12px rgba(0,0,0,0.15)
