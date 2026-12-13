# Credit Card API - Node.js client

A dependency-free sample client for the Jakarta REST API in this project.

## Prerequisites

- Node.js 18 or newer
- The Java WAR deployed to a Jakarta EE application server

Start the browser client:

```powershell
cd ClientNodeJS
npm start
```

Open `http://localhost:3000`. The Node server serves the page and proxies its API calls to the Java REST service, so browser CORS configuration is not needed.

The default Java API URL is:

```text
http://localhost:8080/creditCardProject-1.0-SNAPSHOT/api/cardValidator
```

Set `CARD_API_URL` if the Java application uses a different host, port, or context path. For example, the IntelliJ `war exploded` deployment may use this URL:

```powershell
$env:CARD_API_URL = "http://localhost:8080/creditCardProject_war_exploded/api/cardValidator"
npm start
```

To use the command-line client instead:

```powershell
npm run cli -- list
```

Available commands:

```powershell
npm start -- demo
npm start -- list
npm start -- get 42
npm start -- validate 42 26598 VISA
npm start -- create 42 26598 VISA
```

The client demonstrates:

- `GET /cardValidator` - list cards
- `GET /cardValidator/{id}/` - get a card
- `POST /cardValidator` with JSON - validate a card
- `POST /cardValidator/create` with XML - create a card
