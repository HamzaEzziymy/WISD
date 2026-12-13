"use strict";

const { createServer } = require("node:http");
const { readFile } = require("node:fs");
const path = require("node:path");

const BASE_URL =
  process.env.CARD_API_URL ||
  "http://localhost:8080/creditCardProject-1.0-SNAPSHOT/api/cardValidator";
const PORT = Number(process.env.CLIENT_PORT || 3000);
const MAX_BODY_SIZE = 32 * 1024;

function sendJson(response, status, value) {
  response.writeHead(status, { "Content-Type": "application/json; charset=utf-8" });
  response.end(JSON.stringify(value));
}

function readJson(request) {
  return new Promise((resolve, reject) => {
    let body = "";

    request.setEncoding("utf8");
    request.on("data", (chunk) => {
      body += chunk;
      if (body.length > MAX_BODY_SIZE) {
        const error = new Error("Request body is too large.");
        error.status = 413;
        reject(error);
        request.destroy();
      }
    });
    request.on("end", () => {
      try {
        const value = JSON.parse(body);
        if (!value || typeof value !== "object" || Array.isArray(value)) {
          throw new Error("Request body must be a JSON object.");
        }
        resolve(value);
      } catch (error) {
        error.status = 400;
        reject(error);
      }
    });
    request.on("error", reject);
  });
}

function escapeXml(value) {
  return String(value)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&apos;");
}

async function proxy(response, resourcePath, options) {
  const url = `${BASE_URL.replace(/\/+$/, "")}${resourcePath}`;
  const upstream = await fetch(url, options);
  const headers = {};
  const contentType = upstream.headers.get("content-type");
  const location = upstream.headers.get("location");

  if (contentType) headers["Content-Type"] = contentType;
  if (location) headers.Location = location;

  response.writeHead(upstream.status, headers);
  response.end(Buffer.from(await upstream.arrayBuffer()));
}

function handle(request, response) {
  const url = new URL(request.url, `http://${request.headers.host || "localhost"}`);

  if (request.method === "GET" && (url.pathname === "/" || url.pathname === "/index.html")) {
    readFile(path.join(__dirname, "index.html"), (error, html) => {
      if (error) {
        sendJson(response, 500, { error: "Could not load the HTML client." });
        return;
      }
      response.writeHead(200, { "Content-Type": "text/html; charset=utf-8" });
      response.end(html);
    });
    return;
  }

  if (request.method === "GET" && url.pathname === "/api/cards") {
    proxy(response, "", { headers: { Accept: "application/json" } }).catch((error) => {
      sendJson(response, 502, { error: `Could not reach the credit card API: ${error.message}` });
    });
    return;
  }

  const cardMatch = url.pathname.match(/^\/api\/cards\/([^/]+)$/);
  if (request.method === "GET" && cardMatch) {
    let id;
    try {
      id = decodeURIComponent(cardMatch[1]);
    } catch {
      sendJson(response, 400, { error: "Card ID is not a valid URL value." });
      return;
    }
    proxy(response, `/${encodeURIComponent(id)}/`, {
      headers: { Accept: "application/json" },
    }).catch((error) => {
      sendJson(response, 502, { error: `Could not reach the credit card API: ${error.message}` });
    });
    return;
  }

  if (request.method === "POST" && (url.pathname === "/api/validate" || url.pathname === "/api/create")) {
    readJson(request)
      .then((card) => {
        if (url.pathname === "/api/validate") {
          return proxy(response, "", {
            method: "POST",
            headers: {
              Accept: "application/json",
              "Content-Type": "application/json",
            },
            body: JSON.stringify(card),
          });
        }

        const xml = [
          '<?xml version="1.0" encoding="UTF-8"?>',
          "<creditCard>",
          `<creditCardId>${escapeXml(card.creditCardId)}</creditCardId>`,
          `<number>${escapeXml(card.number)}</number>`,
          `<type>${escapeXml(card.type)}</type>`,
          "</creditCard>",
        ].join("");

        return proxy(response, "/create", {
          method: "POST",
          headers: {
            Accept: "application/json",
            "Content-Type": "application/xml",
          },
          body: xml,
        });
      })
      .catch((error) => {
        if (!response.headersSent && !response.destroyed) {
          sendJson(response, error.status || 502, { error: error.message });
        }
      });
    return;
  }

  sendJson(response, 404, { error: "Route not found." });
}

const server = createServer(handle);

server.listen(PORT, () => {
  console.log(`Credit card client available at http://localhost:${PORT}`);
  console.log(`API endpoint: ${BASE_URL}`);
});
