# CLI AI Chat tool --PaChat

命令行ai聊天工具

## 配置

公开仓库不内置真实 API Key 或数据库连接信息。运行前通过环境变量提供本地配置：

| 变量 | 说明 | 默认值 |
| --- | --- | --- |
| `DEEPSEEK_API_KEY` | DeepSeek API Key | 空 |
| `DEEPSEEK_BASE_URL` | DeepSeek API 地址 | `https://api.deepseek.com` |
| `DEEPSEEK_CHAT_MODEL` | DeepSeek 聊天模型 | `deepseek-chat` |
| `DEEPSEEK_CHAT_TEMPERATURE` | DeepSeek 温度参数 | `0.8` |
| `SPRING_DATASOURCE_URL` | PostgreSQL JDBC 地址 | `jdbc:postgresql://localhost:5432/pachat` |
| `SPRING_DATASOURCE_USERNAME` | PostgreSQL 用户名 | `pachat` |
| `SPRING_DATASOURCE_PASSWORD` | PostgreSQL 密码 | 空 |

也可以在本地创建 `application-local.yml` 或 `.env` 保存私有配置，这些文件已加入 `.gitignore`。
