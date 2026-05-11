# AI CLI Tool

一个命令行工具，用于调用后端 AI 聊天系统接口。

## 安装依赖

```bash
pip install -r requirements.txt
```

## 服务端地址

客户端默认请求本机服务端：

```text
http://localhost:8123/api
```

如果服务端部署在其他地址，可以设置环境变量：

```bash
export PACHAT_BASE_URL=http://your-server:8123/api
```

Windows PowerShell：

```powershell
$env:PACHAT_BASE_URL="http://your-server:8123/api"
```

## 启动

```bash
python main.py
```

进入交互式命令行后会看到：

```text
pachat>
```

首次使用先注册账号，再登录。

## 命令用法

### 注册

```text
register 用户名 密码
```

### 登录

```text
login 用户名 密码
```

### 聊天

当前服务端支持 DeepSeek，对应模型参数为 `ds`。

```text
chatmode ds
```

进入聊天模式后直接输入消息，输入 `exit` 或 `quit` 退出当前聊天。

### 查看聊天历史

```text
history
```

### 退出客户端

```text
exit
```
