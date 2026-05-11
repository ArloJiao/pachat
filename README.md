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

## 配置安全

仓库不内置真实 API Key、数据库地址或密码。请通过环境变量、本地 `.env` 或本地 Spring 配置文件提供私有配置。

## License

MIT
