import requests

prompt = "A futuristic city in the style of Gemini"
url = f"https://pollinations.ai/p/{prompt.replace(' ', '%20')}"

response = requests.get(url)
with open("output.jpg", "wb") as f:
    f.write(response.content)