import os
import platform
import subprocess
import uuid
import re
import unicodedata
import soundfile as sf
import time
import threading
from TTS.api import TTS

class GenerationTimeout(Exception):
    pass

class ChatTTS:
    def __init__(self, model_name="tts_models/en/ljspeech/tacotron2-DDC", gpu=False, max_seconds=30, gen_timeout=20):
        """
        gen_timeout: 生成最大超时时间（秒），超时中断
        """
        print("Loading TTS model...")
        self.tts = TTS(model_name=model_name, progress_bar=False, gpu=gpu)
        self.max_seconds = max_seconds
        self.gen_timeout = gen_timeout
        self.generated_files = []  # 本会话生成的音频文件路径列表

    def _play_audio(self, file_path):
        system = platform.system()
        try:
            if system == "Windows":
                subprocess.run(['powershell', '-c', f'(New-Object Media.SoundPlayer "{file_path}").PlaySync()'])
            elif system == "Darwin":  # macOS
                subprocess.run(["afplay", file_path])
            else:  # Linux
                subprocess.run(["aplay", file_path])
        except Exception as e:
            print(f"[TTS] Error playing audio: {e}")

    def clean_text_for_tts(self, text):
        text = unicodedata.normalize("NFKC", text)
        text = ''.join(ch for ch in text if ch.isprintable())
        text = re.sub(r"[’‘]", "'", text)
        text = re.sub(r"[“”]", '"', text)
        text = re.sub(r"[^a-zA-Z0-9.,!?;:'\"()\- ]+", " ", text)
        return text.strip()

    def _generate_audio(self, text, filename):
        """
        内部调用同步生成函数，放入子线程超时控制
        """
        self.tts.tts_to_file(text=text, file_path=filename)

    def speak(self, text):
        safe_text = self.clean_text_for_tts(text)
        if not safe_text:
            print("[TTS] Skipped: Empty or invalid text after cleaning.")
            return

        filename = f"./chat_output/{uuid.uuid4().hex}.wav"
        self.generated_files.append(filename)

        thread = threading.Thread(target=self._generate_audio, args=(safe_text, filename))
        thread.start()
        thread.join(timeout=self.gen_timeout)

        if thread.is_alive():
            print(f"[TTS] Generation timeout after {self.gen_timeout} seconds, skipping this audio.")
            # 线程仍在跑，无法强制杀死，只能提示并跳过
            # 考虑用进程代替线程实现强杀
            return

        if not os.path.exists(filename):
            print("[TTS] Audio file not generated.")
            return

        # 检测音频时长
        data, samplerate = sf.read(filename)
        duration = len(data) / samplerate
        if duration > self.max_seconds:
            print(f"[TTS] Aborted: Audio too long ({duration:.2f}s). Skipping playback.")
            return

        self._play_audio(filename)
        print(f"[TTS] Played: {safe_text}")

    def split_text_for_tts(self, text, max_len=150):
        sentences = re.split(r'(?<=[.?!])\s+', text)
        processed = []
        for sent in sentences:
            if len(sent) > max_len:
                chunks = re.split(r'(?<=,)\s+', sent)
                processed.extend(chunks)
            else:
                processed.append(sent)
        return [s.strip() for s in processed if s.strip()]

    def clear_all_generated_files(self):
        """统一删除本会话所有音频文件"""
        for f in self.generated_files:
            try:
                if os.path.exists(f):
                    os.remove(f)
            except Exception as e:
                print(f"[TTS] Failed to delete {f}: {e}")
        self.generated_files.clear()
