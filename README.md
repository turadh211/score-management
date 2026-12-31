# 大学成绩管理系统

Spring Boot 4 + Vue 3 + MySQL + MyBatis 实现的高校学生成绩管理系统，包含管理员、教师、学生三种角色。

## 技术栈

| 层次 | 技术 |
| --- | --- |
| 后端 | Spring Boot 4.0.11、MyBatis 4.1.0、Spring MVC、Java 17 |
| 前端 | Vue 3、Vite 6、Element Plus、Axios、Vue Router |
| 数据库 | MySQL 8.0 |
| 部署 | Docker、Docker Compose、Nginx |

## 目录结构

```
score-management/
├── backend/                 Spring Boot 后端
│   ├── pom.xml
│   ├── Dockerfile
│   ├── docker-settings.xml  Maven 阿里云镜像配置
│   └── src/main/
│       ├── java/com/example/score/
│       └── resources/       配置与 MyBatis 映射文件
├── frontend/                Vue 3 前端
│   ├── package.json
│   ├── Dockerfile
│   ├── nginx.conf
│   └── src/
├── sql/init.sql             建表语句与测试数据
├── docker-compose.yml       一键部署编排文件
└── README.md
```

## 演示账号

| 角色 | 账号 | 密码 |
| --- | --- | --- |
| 管理员 | admin | admin123 |
| 教师 | teacher | teacher123 |
| 学生 | student | student123 |

## 方式一：Docker 一键部署（推荐演示）

```bash
cd score-management
docker compose up -d --build
```

启动后访问：

- 系统首页：http://localhost:8081
- 后端接口：http://localhost:8082/api
- 健康检查：http://localhost:8082/api/health（app 与 db 都为 ok 表示容器和数据库正常）
- 数据库：localhost:3307，用户 root，密码 123456，库名 score_db

查看状态与日志：

```bash
docker compose ps
docker compose logs -f backend
```

停止服务：

```bash
docker compose down
```

彻底清空数据库并重新初始化：

```bash
docker compose down -v
docker compose up -d --build
```

Windows 上双击项目根目录的 `启动演示.bat` 也可以一键启动（自动拉起 WSL 里的容器并打开浏览器）。

部署要点说明：

- 三个容器全部在自定义网络内互通，前端 Nginx 用 `location /api/` 反向代理到 `http://backend:8080`
- 反向代理时通过 `proxy_set_header Origin ""` 去掉浏览器带来的 Origin 头，避免后端把容器内的同源请求判成跨域
- `sql/init.sql` 开头显式 `SET NAMES utf8mb4`，保证容器初始化数据时中文不乱码
- 端口避开了本机常用的 8080/3306，改用 8081/8082/3307，没有冲突

## 方式二：本地开发运行

先执行 `sql/init.sql` 建库建表：

```bash
mysql -uroot -p123456 < sql/init.sql
```

启动后端：

```bash
cd backend
mvn clean package
java -jar target/score-backend-1.0.0.jar
```

启动前端：

```bash
cd frontend
npm install
npm run dev
```

访问 http://localhost:5173。

## 主要功能

- 登录鉴权：Token 校验 + 按角色拦截接口
- 管理员：学生信息分页查询、新增、修改、删除，维护教师、专业、班级、课程
- 教师：按课程查看选课学生、录入与修改平时分和期末分，自动计算总评与等级
- 学生：查询本人各门课程成绩与等级
- 成绩统计：按课程统计平均分、最高分、最低分、及格率、各等级人数

## 成绩计算规则

总评成绩 = 平时成绩 × 30% + 期末成绩 × 70%，结果保留一位小数（四舍五入）。

等级按未取整的原始总评判定：90 分及以上优秀，80 分及以上良好，70 分及以上中等，60 分及以上及格，其余不及格。
