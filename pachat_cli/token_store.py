import json
import os
from config import TOKEN_FILE

def save_token(token: str):
    with open(TOKEN_FILE, "w") as f:
        json.dump({"token": token}, f)

def load_token() -> str:
    if not os.path.exists(TOKEN_FILE):
        return ""
    with open(TOKEN_FILE) as f:
        return json.load(f).get("token", "")
    
def clear_token():
    if os.path.exists(TOKEN_FILE):
        os.remove(TOKEN_FILE)