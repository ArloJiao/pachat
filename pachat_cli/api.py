import requests
from config import BASE_URL
from token_store import load_token

def _headers():
    token = load_token()
    return {"Authorization": f"Bearer {token}"} if token else {}

def login(username: str, password: str):
    resp = requests.post(f"{BASE_URL}/auth/login", 
                         json={"username": username, "password": password})
    return resp

def register(username: str, password: str):
    resp = requests.post(f"{BASE_URL}/auth/register", 
                         json={"username": username, "password": password})
    return resp

def get_models():
    return requests.get(f"{BASE_URL}/chat/models", 
                        headers=_headers())

def chat_mode(llm_type: str):
    return requests.get(f"{BASE_URL}/chat/session/mode/start/{llm_type}",
                         headers=_headers())

def chat(session_id: str, user_prompt: str):
    return requests.get(f"{BASE_URL}/chat/with/deepseek",
                        json={"sessionId": session_id, "userPrompt": user_prompt},  
                        headers=_headers())

def history():
    return requests.get(f"{BASE_URL}/chat/history", 
                        headers=_headers())