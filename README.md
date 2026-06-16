# 生猪养殖档案管理系统

基于需求文档实现的前后端分离课程项目。后端使用 Spring Boot + Spring MVC + MyBatis + MySQL，前端使用 Vue 3 + Vite + Element Plus + ECharts。

## 功能范围

- RBAC 登录鉴权：系统管理员、养殖管理员、饲养员、场长/财务。
- 基础数据：圈舍管理、疫苗药品字典。
- 生猪档案：批次管理、耳标唯一的个体档案、组合查询。
- 日常事件：免疫记录、转群记录、治疗/称重/饲喂调整等其他事件。
- 核心事务：转群时插入转群记录、更新个体圈舍、同步原圈舍和目标圈舍存栏数，后端使用 `@Transactional` 保证一致性。
- 出栏统计：出栏记录、状态更新、圈舍存栏更新、按批次或时间范围统计收入、成本和预估利润。

## 数据库初始化

本机已检测到 MySQL80 服务。MySQL 客户端路径通常为：

```powershell
C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe
```

导入建表和演示数据：

```powershell
$mysql = "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"
& $mysql --default-character-set=utf8mb4 -u root -p -e "source D:/生猪养殖/sql/schema.sql"
& $mysql --default-character-set=utf8mb4 -u root -p -e "source D:/生猪养殖/sql/data.sql"
```

默认数据库名：`pig_farm_archive`。

## 启动后端

```powershell
cd backend
$env:DB_USERNAME="root"
$env:DB_PASSWORD="你的MySQL密码"
# 如需自定义连接串，使用 PIG_DB_URL，避免与其他项目的 DB_URL 冲突。
mvn spring-boot:run
```

后端默认端口：`http://localhost:8080`。

Swagger 地址：`http://localhost:8080/swagger-ui/index.html`。

## 启动前端

```powershell
cd frontend
npm install
npm run dev
```

前端默认地址：`http://localhost:5173`，开发环境会将 `/api` 代理到后端 `8080` 端口。

## 演示账号

所有演示账号默认密码均为：`123456`。

| 用户名 | 角色 |
| --- | --- |
| admin | 系统管理员 |
| breeder | 养殖管理员 |
| feeder | 饲养员 |
| manager | 场长/财务 |

## 验证命令

```powershell
cd backend
mvn test

cd ..\frontend
npm run build
```

当前项目已通过后端单元测试和前端生产构建。
