# PaChat

PaChat 是一套命令行 AI 聊天系统，包含命令行客户端和服务端：

- `pachat_cli`: Python 命令行程序，用于登录、查询模型、发送消息和查看聊天历史。
- `pachat_server`: Spring Boot 服务端程序，提供认证和聊天接口。

## 目录结构

```text
pachat/
├── pachat_cli/      # 命令行客户端
└── pachat_server/   # 服务端
```

## 快速开始

服务端配置和启动方式见 `pachat_server/README.md`。

客户端依赖安装和命令用法见 `pachat_cli/README.md`。

最小启动流程：

1. 准备 PostgreSQL 数据库和 DeepSeek API Key。
2. 按 `pachat_server/README.md` 配置环境变量并初始化数据库。
3. 在 `pachat_server` 中运行 `mvn spring-boot:run`。
4. 在 `pachat_cli` 中安装依赖，运行 `python main.py` 进入交互式命令行，然后注册、登录并开始聊天。

## 配置安全

仓库不内置真实 API Key、数据库地址或密码。请通过环境变量、本地 `.env` 或本地 Spring 配置文件提供私有配置。

## License

MIT
