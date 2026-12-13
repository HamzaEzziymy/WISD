# Credit Card API - Python terminal client

This client uses only the Python standard library. No `pip install` is required.

## Run from a terminal

In PowerShell, from the project directory:

```powershell
cd .\ClinetPython
py .\client.py list
```

Or use `python` instead of `py` if that is the Python command installed on your system.

Available commands:

```powershell
py .\client.py list
py .\client.py get 1
py .\client.py validate --id 42 --number 26598 --type VISA
py .\client.py create --id 42 --number 26598 --type VISA
py .\client.py demo
```

The default API URL is:

```text
http://localhost:8080/creditCardProject-1.0-SNAPSHOT/api/cardValidator
```

Set `CARD_API_URL` if the Java application uses another URL:

```powershell
$env:CARD_API_URL = "http://localhost:8080/creditCardProject_war_exploded/api/cardValidator"
py .\client.py list
```

You can also override the URL for one command with `--base-url`:

```powershell
py .\client.py --base-url "http://localhost:8080/creditCardProject_war_exploded/api/cardValidator" list
```

The Java application must be deployed and running before making API requests.
