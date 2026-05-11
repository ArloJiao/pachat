import cmd
import requests
from faster_whisper import WhisperModel
from sts.tts import ChatTTS
from api import register, login, chat_mode, chat, history
from token_store import load_token, save_token, clear_token

class PachatShell(cmd.Cmd):
    intro = "欢迎使用 PaChat CLI。输入 help 或 ? 查看命令。\n聊天请先登录。"
    prompt = "pachat> "
    tts_engine = ChatTTS(gpu=False)
    whisper = WhisperModel("base.en", compute_type="int8")


    def do_register(self, arg):
        "注册：register <username> <password>"
        try:
            username, password = arg.split()
            resp = register(username, password)
            if resp.status_code != 200:
                print(f"服务异常 HTTP {resp.status_code}")
                print(resp.text)
                return
            data = resp.json()
            if data['status'] != 0:
                print(data['msg'])
                return
            print(f"{data['msg']}!\nuid: {data['data']['registerUid']}")
            print("请登录")
        except requests.exceptions.RequestException as e:
            print(f"网络错误: {e}")
        except Exception as e:
            print(f"注册失败: {e}")


    def do_login(self, arg):
        "登录: login <username> <password>"
        try:
            username, password = arg.split()
            resp = login(username, password)

            # 如果 HTTP 状态码不是 200，说明后端抛出异常了
            if resp.status_code != 200:
                print(f"服务异常: HTTP {resp.status_code}")
                print(resp.text)
                return
            
            data = resp.json()
            if data.get('status') != 0:
                print(data['msg'])
                return
            # 登录成功处理
            token = data['data']['token']
            save_token(token)
            print(data['msg'])

        except requests.exceptions.RequestException as e:
            print(f"网络错误: {e}")
        except Exception as e:
            print(f"登录失败: {e}")

    # def do_chat(self, arg):
    #     "发送聊天消息: chat <message>"
    #     token = load_token()
    #     if not token:
    #         print("请先登录。")
    #         return
    #     try:
    #         reply = chat(arg, token)
    #         print(f"AI 回复: {reply}")
    #     except Exception as e:
    #         print(f"出错: {e}")

    def do_chatmode(self, arg):
        "选择大模型开始新会话: chat_mode <llm_type> ['gpt', 'ds', 'qw']"
        "输入 exit 离开模式"
        try:
            llm_type = arg.strip()
            resp = chat_mode(llm_type)

            if resp.status_code != 200:
                print(f"服务异常: HTTP {resp.status_code}")
                print(resp.text)
                return
            
            data = resp.json()
            if data.get('status') != 0:
                print(data['msg'])
                return
            
            session_id = data['data']['sessionId']
            print(f"开启 {llm_type} 新会话 {session_id}")

        except requests.exceptions.RequestException as e:
            print(f"网络错误: {e}")
        except Exception as e:
            print(f"登录失败: {e}")

        token = load_token()
        if not token:
            print("请先登录。")
            return

        print("进入聊天模式，输入 exit 退出。")
        while True:
            user_input = input("You：").strip()
            if user_input.lower() in ['exit', 'quit']:
                print("退出聊天模式。")
                # 会话结束，统一删除音频
                self.tts_engine.clear_all_generated_files()
                break
            if not user_input:
                continue
            try:
                print("waiting for reply...")
                resp = chat(session_id, user_input)
                if resp.status_code != 200:
                    print(f"服务异常: HTTP {resp.status_code}")
                    print(resp.text)
                    continue
                data = resp.json()
                if data.get('status') != 0:
                    print(data['msg'])
                    continue
                reply = data['data']['reply']
                print(f"AI：{reply}")
                reply_clean = self.tts_engine.clean_text_for_tts(reply)
                for chunk in self.tts_engine.split_text_for_tts(reply_clean):
                    self.tts_engine.speak(chunk)
            except requests.exceptions.RequestException as e:
                print(f"网络错误: {e}")
            except Exception as e:
                print(f"系统异常: {e}")

    def do_history(self, arg):
        "查看聊天历史: history"
        token = load_token()
        if not token:
            print("请先登录。")
            return
        try:
            items = history(token)
            for i, item in enumerate(items, 1):
                print(f"{i}. {item['question']} -> {item['answer']}")
        except Exception as e:
            print(f"获取历史失败: {e}")

    def do_logout(self, arg):
        "登出账号"
        clear_token()
        print("已登出。")

    def do_exit(self, arg):
        "退出 CLI"
        return True

    def emptyline(self):
        pass
