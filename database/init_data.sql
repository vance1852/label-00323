-- 数据初始化脚本
SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

USE personal_website;

-- 插入默认管理员账号 (密码: admin123)
INSERT INTO `user` (`username`, `password`, `nickname`, `email`, `bio`, `github`) VALUES 
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZRGdjGj/n3.rsQ0fBXuKecHGqwzWS', 'Zhang Mingyuan', 'zhangmingyuan@example.com', 'Senior full-stack developer with 8 years of experience. Focused on Vue/React frontend architecture, Java/Node.js backend development, and cloud-native technologies.', 'https://github.com/zhangmingyuan');

-- 插入默认分类
INSERT INTO `category` (`name`, `description`, `sort_order`) VALUES 
('Frontend', 'Vue, React, TypeScript and other frontend technologies', 1),
('Backend', 'Java, Spring Boot, Node.js and other backend technologies', 2),
('Database', 'MySQL, Redis, MongoDB and other database technologies', 3),
('DevOps', 'Docker, K8s, CI/CD and deployment', 4),
('Architecture', 'System architecture, design patterns, best practices', 5),
('Tech Notes', 'Technical thoughts and career growth', 6);

-- 插入技能数据
INSERT INTO `skill` (`name`, `proficiency`, `icon`, `category`, `sort_order`) VALUES 
('Vue.js', 95, 'logos:vue', 'Frontend', 1),
('React', 88, 'logos:react', 'Frontend', 2),
('TypeScript', 92, 'logos:typescript-icon', 'Frontend', 3),
('JavaScript', 95, 'logos:javascript', 'Frontend', 4),
('Nuxt.js', 90, 'logos:nuxt-icon', 'Frontend', 5),
('Tailwind CSS', 88, 'logos:tailwindcss-icon', 'Frontend', 6),
('Java', 90, 'logos:java', 'Backend', 7),
('Spring Boot', 92, 'logos:spring-icon', 'Backend', 8),
('Node.js', 85, 'logos:nodejs-icon', 'Backend', 9),
('Python', 75, 'logos:python', 'Backend', 10),
('MySQL', 90, 'logos:mysql', 'Database', 11),
('Redis', 85, 'logos:redis', 'Database', 12),
('MongoDB', 78, 'logos:mongodb-icon', 'Database', 13),
('Docker', 88, 'logos:docker-icon', 'DevOps', 14),
('Kubernetes', 75, 'logos:kubernetes', 'DevOps', 15),
('Git', 92, 'logos:git-icon', 'Tools', 16);

-- 插入工作经历
INSERT INTO `experience` (`company`, `position`, `description`, `start_date`, `end_date`, `sort_order`) VALUES 
('ByteDance', 'Senior Frontend Engineer', 'Led frontend architecture design for TikTok e-commerce. Improved page load speed by 40%. Led a team of 5 frontend developers.', '2022-03-01', NULL, 1),
('Alibaba', 'Full-stack Developer', 'Developed Taobao merchant backend system. Handled millions of orders daily using Vue.js + Spring Boot.', '2019-07-01', '2022-02-28', 2),
('Meituan', 'Frontend Developer', 'Developed Meituan merchant H5 pages. Built internal CLI tools and component library.', '2017-06-01', '2019-06-30', 3),
('Startup', 'Junior Developer', 'Full-stack development from scratch. Gained rich project experience.', '2016-07-01', '2017-05-31', 4);

-- 插入文章数据
INSERT INTO `article` (`title`, `summary`, `content`, `cover_image`, `category_id`, `user_id`, `view_count`, `status`, `published_at`) VALUES 
('Vue 3 Composition API Best Practices', 'Deep dive into Vue 3 Composition API design philosophy and best practices', '# Vue 3 Composition API Best Practices\n\n## Introduction\n\nVue 3 Composition API is a major paradigm shift that allows better code organization and reuse.\n\n## Why Composition API?\n\n1. **Logic scattering**: Same feature code scattered across data, methods, computed\n2. **Reuse difficulty**: Mixins have naming conflicts\n3. **Limited TypeScript support**\n\n## Core Concepts\n\n### reactive and ref\n\n```javascript\nimport { reactive, ref } from \"vue\"\n\nconst count = ref(0)\nconst state = reactive({ name: \"John\", age: 25 })\n```\n\n## Summary\n\nComposition API makes Vue code more flexible and maintainable.', 'https://images.unsplash.com/photo-1614741118887-7a4ee193a5fa?w=800&h=400&fit=crop', 1, 1, 2847, 1, '2025-12-15 10:30:00'),
('Spring Boot 3 + GraalVM Native Compilation', 'Explore Spring Boot 3 native compilation to reduce startup time from seconds to milliseconds', '# Spring Boot 3 + GraalVM Native Compilation\n\n## Introduction\n\nSpring Boot 3 officially supports GraalVM native compilation.\n\n## Performance Comparison\n\n| Metric | JVM Mode | Native Mode |\n|--------|----------|-------------|\n| Startup | 2.5s | 0.05s |\n| Memory | 512MB | 64MB |\n\n## Summary\n\nNative compilation is essential for cloud-native and serverless scenarios.', 'https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=800&h=400&fit=crop', 2, 1, 1923, 1, '2025-12-10 14:20:00'),
('Redis Cache Design and Optimization', 'Practical guide to Redis cache architecture design and optimization', '# Redis Cache Design and Optimization\n\n## Cache Design Principles\n\n### Cache Granularity\n\n- **Coarse-grained**: Cache entire objects\n- **Fine-grained**: Cache only hot fields\n\n## Common Issues\n\n### Cache Penetration\n\nSolution: Bloom filter or cache null values\n\n### Cache Avalanche\n\nSolution: Random expiration times or multi-level cache', 'https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=800&h=400&fit=crop', 3, 1, 3156, 1, '2025-12-05 09:15:00'),
('Docker Containerization Best Practices', 'From Dockerfile to production deployment', '# Docker Containerization Best Practices\n\n## Dockerfile Optimization\n\n### Multi-stage Build\n\n```dockerfile\nFROM node:18-alpine AS builder\nWORKDIR /app\nCOPY . .\nRUN npm run build\n\nFROM nginx:alpine\nCOPY --from=builder /app/dist /usr/share/nginx/html\n```\n\n## Summary\n\nContainerization is the standard for modern application deployment.', 'https://images.unsplash.com/photo-1629654297299-c8506221ca97?w=800&h=400&fit=crop', 4, 1, 2234, 1, '2025-11-28 16:45:00'),
('Microservices Architecture Design', 'From monolith to microservices evolution', '# Microservices Architecture Design\n\n## When to Use Microservices?\n\n1. Team size > 10 people\n2. High business complexity\n3. Need for tech stack diversity\n4. Independent scaling requirements\n\n## Service Splitting Principles\n\nUse DDD to guide splitting:\n- Identify bounded contexts\n- Define aggregate roots\n- Clarify service boundaries', 'https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800&h=400&fit=crop', 5, 1, 4521, 1, '2025-11-20 11:30:00'),
('Frontend Performance Optimization Guide', 'Comprehensive guide to improving frontend application performance', '# Frontend Performance Optimization Guide\n\n## Loading Performance\n\n### Code Splitting\n\n```javascript\nconst Home = () => import(\"./views/Home.vue\")\n```\n\n### Resource Compression\n\n- Enable Gzip/Brotli\n- Use WebP images\n- Tree Shaking\n\n## Runtime Performance\n\n- Virtual lists for large data\n- Debounce and throttle', 'https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=800&h=400&fit=crop', 1, 1, 3892, 1, '2025-11-15 08:00:00');
