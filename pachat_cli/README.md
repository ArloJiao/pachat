# AI CLI Tool

一个命令行工具，用于调用后端 AI 聊天系统接口。

## 安装依赖

```bash
pip install -r requirements.txt
```

## 命令用法

### 登录

```bash
python main.py do-login --username 用户名 --password 密码
```

### 获取模型列表

```bash
python main.py models
```

### 聊天（单条消息）

```bash
python main.py send "你好"
```

### 聊天（进入聊天模式）

```bash
python main.py chat-mode
```

### 查看聊天历史

```bash
python main.py history
```
