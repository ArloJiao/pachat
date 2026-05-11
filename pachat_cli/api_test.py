import requests
from config import BASE_URL

def login(username: str, password: str):
    resp = requests.post(f"{BASE_URL}/auth/login", 
                         json={"username": username, "password": password})
    # 在控制台输出响应结构
    print("--------------------------------")
    print(resp.json()['status'])
    print(resp.json()['msg'])
    print(resp.json()['data'])
    print(resp.json()['data']['token'])

def getModel():
    resp = requests.get(f"{BASE_URL}/chat/models")
    print(resp.url)
    print(resp)
    print(resp.text)
if __name__ == "__main__":
    login("qwe","qwe")
    getModel()