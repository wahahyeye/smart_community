# 东软智慧社区平台 - 分布式微服务架构 v2.0.0

## 项目结构

```
smart-community-cloud/
├── pom.xml                          # 父 POM (Spring Cloud + Alibaba 依赖管理)
│
├── smart-community-common/          # 公共模块
│   └── src/.../common/
│       ├── Result.java              # 统一响应封装
│       ├── PageResult.java          # 分页响应
│       ├── annotation/NoAuth.java   # 免认证注解
│       ├── config/                  # MyBatisPlus, Redis, MinIO, Knife4j
│       ├── exception/               # BusinessException, GlobalExceptionHandler
│       ├── interceptor/             # AuthInterceptor
│       ├── util/                    # JwtUtil, TokenService, MinioUtil, ExcelExportUtil
│       └── feign/                   # AuthFeignClient, FileFeignClient (服务间调用)
│
├── smart-community-gateway/         # 网关 :8080
│       Spring Cloud Gateway + Nacos + Sentinel + JWT 认证
│
├── smart-community-auth/            # 认证服务 :8081
│       用户/管理员/商家 注册登录、Token 签发
│       数据库: auth_db
│
├── smart-community-user/            # 用户服务 :8082
│       用户信息管理、钱包管理
│       数据库: user_db
│
├── smart-community-mall/            # 商城服务 :8083
│       商品管理、分类、购物车、订单
│       数据库: mall_db
│
├── smart-community-service/         # 社区服务 :8084
│       公告、车位、报修、投诉、物业缴费、访客
│       数据库: community_db
│
├── smart-community-admin/           # 管理服务 :8085
│       仪表盘统计、聚合查询、审批编排
│
└── smart-community-file/            # 文件服务 :8086
        文件上传/下载/删除 (MinIO)
```

## 技术栈

| 组件 | 版本 / 方案 |
|------|-------------|
| Spring Boot | 3.5.6 |
| Spring Cloud | 2024.0.0 |
| Spring Cloud Alibaba | 2023.0.1.0 |
| Nacos | 注册中心 + 配置中心 (:8848) |
| Spring Cloud Gateway | API 网关 (:8080) |
| OpenFeign + LoadBalancer | 服务间调用 |
| Sentinel | 限流熔断 |
| MyBatis Plus | 3.5.6 |
| MySQL | 8.0+ (4 个独立数据库) |
| Redis | 缓存 + 分布式 Token |
| MinIO | 对象存储 |
| Knife4j | API 文档 |

## 启动前准备

### 1. 启动基础设施
```bash
# Nacos
startup.cmd -m standalone

# MySQL (确保 4 个数据库已创建)
# 执行 init-databases.sql

# Redis
redis-server

# MinIO
minio server D:/minio-data --console-address :9001
```

### 2. 初始化数据库
```bash
mysql -u root -p < init-databases.sql
```

### 3. 编译项目
```bash
cd smart-community-cloud
mvn clean install -DskipTests
```

### 4. 启动服务 (按顺序)
```bash
# 1. 公共模块
cd smart-community-common && mvn install -DskipTests

# 2. 网关
cd smart-community-gateway && mvn spring-boot:run

# 3. 业务服务 (可任意顺序)
cd smart-community-auth && mvn spring-boot:run      # :8081
cd smart-community-user && mvn spring-boot:run      # :8082
cd smart-community-mall && mvn spring-boot:run      # :8083
cd smart-community-service && mvn spring-boot:run   # :8084
cd smart-community-admin && mvn spring-boot:run     # :8085
cd smart-community-file && mvn spring-boot:run      # :8086
```

## 请求路径（通过网关 :8080）

| 前缀 | 目标服务 | 说明 |
|------|----------|------|
| `/api/auth/**` | auth-service | 认证登录 |
| `/api/user/**` | user-service | 用户信息 |
| `/api/mall/**` | mall-service | 商城 |
| `/api/community/**` | community-service | 社区服务 |
| `/api/admin/**` | admin-service | 管理后台 |
| `/api/file/**` | file-service | 文件 |

## API 示例

```bash
# 用户注册
curl -X POST http://localhost:8080/api/auth/user/register \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"123456","phone":"13800138000","email":"test@test.com"}'

# 用户登录
curl -X POST http://localhost:8080/api/auth/user/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"123456"}'

# 查看商品列表（无需 Token，白名单）
curl http://localhost:8080/api/mall/product/list?page=1&size=10

# 查看公告（无需 Token，白名单）
curl http://localhost:8080/api/community/notice/list
```

## 与单体版本的对应关系

| 单体 (Backend-java) | 分布式 (smart-community-cloud) |
|---------------------|-------------------------------|
| UserController (注册/登录) | auth/controller/AuthController |
| UserController (信息) | user/controller/UserController |
| CartController | mall/controller/MallController |
| OrderController | mall/controller/MallController |
| Product 相关 | mall/controller/MallController |
| UserProductController | mall/controller/MallController |
| UserNoticeController / AdminNoticeController | service/controller/CommunityController |
| ParkSpace 相关 | service/controller/CommunityController |
| Repair 相关 | service/controller/CommunityController |
| Complaint 相关 | service/controller/CommunityController |
| FeeConfig / Payment | service/controller/CommunityController |
| Visitor 相关 | service/controller/CommunityController |
| AdminDashboardController | admin/controller/AdminDashboardController |
| UploadController | file/controller/FileController |
