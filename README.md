# 个人官网 - Personal Website

基于 Nuxt 3 + Spring Boot 3 的个人官网系统，包含个人简介、技术文章分享、后台管理等功能。

## How to Run

### 使用 Docker Compose (推荐)

```bash
# 进入项目目录
cd label-00323

# 启动所有服务
docker-compose up --build -d

# 查看日志
docker-compose logs -f
```

### 手动启动

1. **启动 MySQL**

```bash
# 创建数据库并执行 schema.sql
mysql -u root -p < database/schema.sql
```

2. **启动后端**

```bash
cd backend
mvn spring-boot:run
```

3. **启动前端**

```bash
cd frontend
npm install
npm run dev
```

## Services

| 服务     | 地址                  | 说明        |
| -------- | --------------------- | ----------- |
| 前端     | http://localhost:8081 | Nuxt 3 SSR  |
| 后端 API | http://localhost:8080 | Spring Boot |
| MySQL    | localhost:3306        | 数据库      |

## 测试账号

| 用户名 | 密码     |
| ------ | -------- |
| admin  | admin123 |

## 题目内容

帮我生成一个个人官网，技术栈用nuxt，登录页面要鉴权，主页菜单语个人简介，个人技术文章分享等

---

## 功能特性

### 前台功能

- 🏠 **首页** - 个人介绍、技能展示、最新文章
- 👤 **关于我** - 详细个人简介、技能专长、工作经历
- 📝 **技术文章** - 文章列表、分类筛选、搜索、详情阅读

### 后台管理

- 📊 **仪表盘** - 数据统计、快捷操作
- 📄 **文章管理** - 文章 CRUD、Markdown 编辑
- 📁 **分类管理** - 文章分类管理
- 👤 **个人资料** - 编辑个人信息、社交链接
- ⚡ **技能管理** - 技能展示管理

## 技术栈

### 前端

- **Nuxt 3** - Vue 3 全栈框架
- **Tailwind CSS** - 原子化 CSS 框架
- **Pinia** - 状态管理
- **TypeScript** - 类型安全

### 后端

- **Spring Boot 3** - Java 后端框架
- **MyBatis-Plus** - ORM 框架
- **JWT** - 身份认证
- **MySQL 8.0** - 数据库

## 项目结构

```
label-00323/
├── backend/                    # Spring Boot 后端
│   ├── src/main/java/
│   │   └── com/personal/website/
│   │       ├── config/         # 配置类
│   │       ├── controller/     # 控制器
│   │       ├── dto/            # 数据传输对象
│   │       ├── entity/         # 实体类
│   │       ├── exception/      # 异常处理
│   │       ├── mapper/         # MyBatis Mapper
│   │       ├── security/       # 安全配置
│   │       └── service/        # 业务逻辑
│   ├── Dockerfile
│   └── pom.xml
├── frontend/                   # Nuxt 3 前端
│   ├── assets/                 # 静态资源
│   ├── components/             # 组件
│   ├── composables/            # 组合式函数
│   ├── layouts/                # 布局
│   ├── middleware/             # 中间件
│   ├── pages/                  # 页面
│   ├── stores/                 # Pinia Store
│   ├── Dockerfile
│   └── nuxt.config.ts
├── database/
│   └── schema.sql              # 数据库初始化脚本
├── docs/
│   └── project_design.md       # 项目设计文档
├── docker-compose.yml
└── README.md
```

## API 接口

### 认证

- `POST /api/auth/login` - 用户登录
- `GET /api/auth/profile` - 获取当前用户

### 文章

- `GET /api/articles` - 文章列表
- `GET /api/articles/:id` - 文章详情
- `POST /api/articles` - 创建文章
- `PUT /api/articles/:id` - 更新文章
- `DELETE /api/articles/:id` - 删除文章

### 分类

- `GET /api/categories` - 分类列表
- `POST /api/categories` - 创建分类
- `PUT /api/categories/:id` - 更新分类
- `DELETE /api/categories/:id` - 删除分类

### 个人信息

- `GET /api/profile` - 获取个人信息
- `PUT /api/profile` - 更新个人信息
- `GET /api/skills` - 技能列表
- `GET /api/experiences` - 经历列表
