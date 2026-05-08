# 中文说唱韵脚检索工具 (Rap Rhyme Finder)

帮助 Rapper 找韵脚写歌词的工具。输入中文单字/词组/短句/句子，自动返回单押和双押的韵脚匹配结果。

## 功能

- 中文单字押韵查询
- 词组押韵查询
- 短句/句子韵脚匹配
- 单押（韵母相同）与双押（韵母+声调相同）分组展示
- 拼音分解对照
- 搜索历史记录
- 韵脚收藏与一键复制

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端 | Spring Boot 2.7.18 + JPA |
| 数据库 | PostgreSQL (Docker) |
| 缓存 | Redis (Docker) |
| 前端 | Vue 3 + Vite + Axios |
| 构建 | Maven (JDK 1.8) |
| 拼音 | pinyin4j |

## 快速开始

### 环境要求

- JDK 1.8
- Node.js v20+
- Maven 3.6+
- Docker（运行 PostgreSQL + Redis）

### 1. 启动基础设施

```bash
# PostgreSQL
docker run -d --name postgres -p 5432:5432 \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=rhyme_finder \
  postgres:14

# Redis
docker run -d --name redis -p 6379:6379 redis:7
```

### 2. 初始化数据库

```bash
# 建表
docker exec -i postgres psql -U postgres -d rhyme_finder < sql/schema.sql

# 导入种子数据（3500常用汉字 + 词组语料）
docker exec -i postgres psql -U postgres -d rhyme_finder < sql/seed.sql
```

### 3. 启动后端

```bash
mvn spring-boot:run
```

后端运行在 http://localhost:8080

### 4. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端运行在 http://localhost:5173

## API 接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/rhyme/find` | 韵脚查找 |
| GET | `/api/rhyme/history` | 搜索历史 |
| POST | `/api/rhyme/favorite` | 收藏韵脚 |
| GET | `/api/rhyme/favorite` | 收藏列表 |
| DELETE | `/api/rhyme/favorite/{id}` | 取消收藏 |

### 韵脚查找请求示例

```json
POST /api/rhyme/find
{
  "text": "希望",
  "type": "all"
}
```

响应包含 `inputAnalysis`（拼音分解）、`singleRhyme`（单押结果）、`doubleRhyme`（双押结果），各含 characters/words/phrases/sentences 分组。

## 项目结构

```
unknowproj/
├── pom.xml                 # Maven 配置
├── frontend/               # Vue 3 前端（根目录）
│   └── src/
│       ├── App.vue
│       ├── api/            # API 封装
│       └── components/     # 组件
├── sql/
│   ├── schema.sql          # 数据库 DDL
│   └── seed.sql            # 种子数据
└── src/
    └── main/java/org/example/unknowproj/
        ├── config/         # 配置类
        ├── controller/     # API 接口
        ├── service/        # 业务逻辑
        ├── dao/            # 数据访问
        ├── entity/         # 实体类
        ├── dto/            # 数据传输对象
        └── common/         # 公共模块
```
