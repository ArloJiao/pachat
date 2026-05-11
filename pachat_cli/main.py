# import typer
# from rich import print
# from ai_cli_tool_pachat.api import login, get_models, chat, get_history
# from token_store import save_token

from cli_shell import PachatShell

if __name__ == "__main__":
    PachatShell().cmdloop()

# app = typer.Typer()

# @app.command()
# def do_login(username: str, password: str):
#     resp = login(username, password)
#     if resp.ok:
#         token = resp.json()["token"]
#         save_token(token)
#         print("[green]登录成功！[/green]")
#     else:
#         print(f"[red]登录失败: {resp.text}[/red]")

# @app.command()
# def models():
#     resp = get_models()
#     if resp.ok:
#         print("[cyan]可用模型：[/cyan]")
#         for m in resp.json():
#             print(f" - {m}")
#     else:
#         print(f"[red]获取失败: {resp.text}[/red]")

# @app.command()
# def send(message: str, model: str = "gpt-4"):
#     resp = chat(message, model)
#     if resp.ok:
#         print(f"[green]模型回复：[/green]{resp.json()['reply']}")
#     else:
#         print(f"[red]请求失败: {resp.text}[/red]")

# @app.command()
# def chat_mode(model: str = "gpt-4"):
#     print("[cyan]进入 AI 聊天模式，输入 'exit' 或 Ctrl+C 退出[/cyan]")
#     try:
#         while True:
#             user_input = input("你：").strip()
#             if user_input.lower() in ["exit", "quit"]:
#                 break
#             resp = chat(user_input, model)
#             if resp.ok:
#                 print(f"AI：{resp.json()['reply']}")
#             else:
#                 print(f"[red]请求失败: {resp.text}[/red]")
#     except KeyboardInterrupt:
#         print("[cyan]退出聊天模式[/cyan]")

# @app.command()
# def history():
#     resp = get_history()
#     if resp.ok:
#         for i, item in enumerate(resp.json()):
#             print(f"[{i+1}] You: {item['user']}")
#             print(f"     Bot: {item['bot']}")
#     else:
#         print(f"[red]查询失败: {resp.text}[/red]")
