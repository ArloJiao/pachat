# PaChat Server

PaChat 服务端是一个 Spring Boot 应用，提供用户注册、登录、聊天会话和聊天消息接口。默认监听 `8123` 端口，接口前缀为 `/api`。

## 环境要求

- JDK 21
- Maven 3.9+
- PostgreSQL 12+
- DeepSeek API Key

## 配置

公开仓库不内置真实 API Key 或数据库连接信息。运行前通过环境变量提供本地配置。

| 变量 | 说明 | 默认值 |
| --- | --- | --- |
| `DEEPSEEK_API_KEY` | DeepSeek API Key | 空 |
| `DEEPSEEK_BASE_URL` | DeepSeek API 地址 | `https://api.deepseek.com` |
| `DEEPSEEK_CHAT_MODEL` | DeepSeek 聊天模型 | `deepseek-chat` |
| `DEEPSEEK_CHAT_TEMPERATURE` | DeepSeek 温度参数 | `0.8` |
| `SPRING_DATASOURCE_URL` | PostgreSQL JDBC 地址 | `jdbc:postgresql://localhost:5432/pachat` |
| `SPRING_DATASOURCE_USERNAME` | PostgreSQL 用户名 | `pachat` |
| `SPRING_DATASOURCE_PASSWORD` | PostgreSQL 密码 | 空 |

PowerShell 示例：

```powershell
$env:DEEPSEEK_API_KEY="your-deepseek-api-key"
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/pachat"
$env:SPRING_DATASOURCE_USERNAME="pachat"
$env:SPRING_DATASOURCE_PASSWORD="your-db-password"
```

Linux/macOS 示例：

```bash
export DEEPSEEK_API_KEY="your-deepseek-api-key"
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/pachat"
export SPRING_DATASOURCE_USERNAME="pachat"
export SPRING_DATASOURCE_PASSWORD="your-db-password"
```

也可以在本地创建 `application-local.yml` 或 `.env` 保存私有配置，这些文件已加入 `.gitignore`，不要提交到公开仓库。

## 初始化数据库

先创建数据库：

```sql
CREATE DATABASE pachat;
```

连接到 `pachat` 数据库后执行业务表初始化 SQL：

```sql
CREATE TABLE IF NOT EXISTS sys_user (
  uid BIGINT PRIMARY KEY,
  username VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS chat_session_metadata (
  id BIGINT PRIMARY KEY,
  session_id VARCHAR(64) NOT NULL UNIQUE,
  uid BIGINT NOT NULL,
  chat_llm_type VARCHAR(32) NOT NULL,
  create_time TIMESTAMP,
  update_time TIMESTAMP
);

CREATE TABLE IF NOT EXISTS chat_prompt (
  id BIGINT PRIMARY KEY,
  session_id VARCHAR(64) NOT NULL,
  message TEXT,
  timestamp TIMESTAMP,
  role VARCHAR(32)
);
```

Spring AI 的聊天记忆表由 `spring.ai.chat.memory.repository.jdbc.initialize-schema=always` 自动初始化。

## 启动服务

在 `pachat_server` 目录执行：

```bash
mvn spring-boot:run
```

启动成功后访问：

```text
http://localhost:8123/api
```

接口文档地址：

```text
http://localhost:8123/api/doc.html
http://localhost:8123/api/swagger-ui.html
```

## 配合客户端使用

服务端启动后，进入 `pachat_cli` 目录安装依赖并使用命令行客户端：

```bash
pip install -r requirements.txt
python main.py
```

进入 `pachat>` 后执行：

```text
register 用户名 密码
login 用户名 密码
chatmode ds
```

进入聊天模式后直接输入消息，输入 `exit` 或 `quit` 退出当前聊天。

如果服务端不在本机，设置客户端环境变量：

```bash
export PACHAT_BASE_URL=http://your-server:8123/api
```

Windows PowerShell：

```powershell
$env:PACHAT_BASE_URL="http://your-server:8123/api"
```
