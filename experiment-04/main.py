import json 
import urllib.request 
  
from flask import Flask, render_template, request 
  
app = Flask(__name__) 
  
API_URL = "https://api.postalpincode.in/pincode/" 
  
  
@app.route("/", methods=["GET", "POST"]) 
def index(): 
    if request.method == "GET": 
        return render_template("index.html") 
  
    pincode = request.form.get("zipCode", "").strip() 
    if not (pincode.isdigit() and len(pincode) == 6): 
        return render_template( 
            "index.html", error="Incorrect PIN code (a 6-digit number is required)") 
  
    try: 
        with urllib.request.urlopen(API_URL + pincode, timeout=10) as response: 
            data = json.loads(response.read().decode("utf-8")) 
    except Exception: 
        return render_template("error.html") 
  
    if data and data[0].get("Status") == "Success": 
        office = data[0]["PostOffice"][0] 
        return render_template( 
            "results.html", 
            post_office=office["State"], 
            name=office["Name"], 
            block=office["Block"], 
            district=office["District"], 
        ) 
    return render_template("error.html") 
  
  
if __name__ == "__main__": 
    app.run(host="127.0.0.1", port=8080, debug=False)
