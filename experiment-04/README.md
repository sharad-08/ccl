# Experiment 4 — Build a Python Post Office Finder

## 4.1 Aim

Build a Flask web application that finds post office details for an Indian PIN code.

## 4.2 Requirements

Python 3, Flask, a browser, and internet access for the postal API.

## 4.3 Theory

Flask serves an HTML form. The user submits a six-digit PIN. The app reads the API’s JSON response and renders the matching post office details in an HTML template.

| Term | Simple meaning |
|---|---|
| Flask | The Python framework used to handle browser requests. |
| JSON | The data format returned by the postal API. |
| Template | HTML that inserts values such as the post office name. |
| `app.yaml` | Selects the Python runtime for App Engine deployment. |

## 4.4 Procedure

1. **Prepare the Python environment.** Open this experiment folder in a terminal and create a virtual environment if needed.
2. **Install and run the app.** Install the Python packages and start the local server.
3. **Test both kinds of input.** Open `http://localhost:8080` and test `451113` and `abc`. Check the terminal logs and stop the server with **Ctrl + C**.
4. **Try the legacy launcher if provided.** If your lab uses the legacy GAE Launcher, add the supplied Hello World app and use **Run**, **Browse**, **Logs**, and **Stop**.
5. **Install dependencies and run the app.** Use the terminal in this folder. If your system uses `python3`, substitute it for `python`.

   Files: [main.py](main.py), [app.yaml](app.yaml), [requirements.txt](requirements.txt), and [HTML templates](templates/).

   ```bash
   python -m pip install -r requirements.txt
   python main.py
   ```

   [Supplied lab manual](manual.txt)

## 4.5 Expected Output

A matching PIN shows the first returned post office’s name, block, district, and state. Input `abc` displays a validation error.

## 4.6 Result

After completing the experiment, record your actual result. Example:

> The Post Office Finder was run locally and tested with valid and invalid PIN codes.

## 4.7 Precautions

Use spaces in YAML. Confirm internet access if a valid PIN lookup fails.
