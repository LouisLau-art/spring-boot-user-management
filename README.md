# Spring Boot 用户管理系统

## 项目概述

一个基于Spring Boot的简单用户管理系统，包含用户注册、登录、查询等功能。

**项目地址**：https://github.com/LouisLau-art/spring-boot-user-management

## 技术栈

- **Spring Boot 3.2.0** - Web应用开发框架
- **Spring Security 6.2.0** - 安全认证框架
- **Spring Data JPA** - 数据访问层框架
- **H2 2.2.224** - 内存数据库
- **BCrypt** - 密码加密工具
- **JWT (io.jsonwebtoken 0.11.5)** - 令牌认证
- **Java 21** - 开发语言

## 功能特性

### 1. 用户注册 (`POST /api/auth/register`)
- 姓名校验：2-50字符
- 邮箱格式校验
- 密码强度校验：6-20字符
- 邮箱唯一性校验
- 密码加密存储(BCrypt)

### 2. 用户登录 (`POST /api/auth/login`)
- 邮箱和密码验证
- JWT Token生成
- 24小时有效期

### 3. 用户查询 (`GET /api/db/users`)
- 获取所有用户列表
- 根据邮箱查询用户

## 项目结构

```
src/main/java/com/example/
├── config/              # 配置类
│   └── SecurityConfig.java        # Spring Security配置
├── controller/          # 控制层
│   ├── AuthController.java        # 认证接口
│   └── DatabaseUserController.java# 用户查询接口
├── dto/                 # 数据传输对象
│   ├── LoginRequest.java          # 登录请求DTO
│   ├── LoginResponse.java         # 登录响应DTO
│   └── RegisterRequest.java       # 注册请求DTO
├── entity/              # 实体类
│   └── User.java                  # 用户实体
├── exception/           # 异常处理
│   ├── BusinessException.java     # 业务异常
│   └── GlobalExceptionHandler.java# 全局异常处理
├── repository/          # 数据访问层
│   └── UserRepository.java        # 用户数据访问
├── service/             # 服务层
│   └── AuthService.java           # 认证服务
├── util/                # 工具类
│   └── JwtUtil.java               # JWT工具类
└── DemoApplication.java            # 应用启动类
```

## 运行方式

### 1. 编译项目
```bash
mvn clean compile
```

### 2. 运行项目
```bash
mvn spring-boot:run
```

### 3. 访问应用
- 应用地址：http://localhost:8081
- H2数据库控制台：http://localhost:8081/h2-console
  - 用户名：sa
  - 密码：（空）

## API测试示例

### 用户注册
```bash
curl -X POST -H "Content-Type: application/json" -d '{"name":"测试用户","email":"test@example.com","password":"123456"}' http://localhost:8081/api/auth/register
```

### 用户登录
```bash
curl -X POST -H "Content-Type: application/json" -d '{"email":"test@example.com","password":"123456"}' http://localhost:8081/api/auth/login
```

### 获取所有用户
```bash
curl -X GET http://localhost:8081/api/db/users
```

## 问题报告

详细的问题分析报告请查看项目根目录下的`问题分析报告.md`文件。

## 许可证

MIT License