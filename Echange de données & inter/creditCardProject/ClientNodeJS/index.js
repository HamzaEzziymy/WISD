"use strict";

const BASE_URL =
  process.env.CARD_API_URL ||
  "http://localhost:8080/creditCardProject-1.0-SNAPSHOT/api/cardValidator";

function printJson(value) {
  console.log(JSON.stringify(value, null, 2));
}

async function request(path, options = {}) {
  const url = `${BASE_URL.replace(/\/+$/, "")}${path}`;
  const response = await fetch(url, options);
  const contentType = response.headers.get("content-type") || "";
  let body;

  if (contentType.includes("application/json")) {
    body = await response.json();
  } else if (response.status !== 204) {
    body = await response.text();
  }

  if (!response.ok) {
    throw new Error(
      `Request to ${url} failed: ${response.status} ${response.statusText}${body ? ` - ${JSON.stringify(body)}` : ""}`,
    );
  }

  return { status: response.status, headers: response.headers, body };
}

async function findAll() {
  return (await request("")).body;
}

async function getCreditCard(id) {
  return (await request(`/${encodeURIComponent(id)}/`)).body;
}

async function validateCreditCard(creditCard) {
  return (
    await request("", {
      method: "POST",
      headers: { "Content-Type": "application/json", Accept: "application/json" },
      body: JSON.stringify(creditCard),
    })
  ).body;
}

async function createCreditCard(creditCard) {
  const xml = [
    '<?xml version="1.0" encoding="UTF-8"?>',
    "<creditCard>",
    `<creditCardId>${creditCard.creditCardId}</creditCardId>`,
    `<number>${creditCard.number}</number>`,
    `<type>${creditCard.type}</type>`,
    "</creditCard>",
  ].join("");

  const response = await request("/create", {
    method: "POST",
    headers: { "Content-Type": "application/xml", Accept: "application/json" },
    body: xml,
  });

  return {
    status: response.status,
    location: response.headers.get("location"),
  };
}

async function demo() {
  const sample = { creditCardId: 42, number: 26598, type: "VISA" };

  console.log("GET all cards");
  printJson(await findAll());

  console.log("\nGET card 42");
  printJson(await getCreditCard(42));

  console.log("\nPOST validate card");
  printJson(await validateCreditCard(sample));

  console.log("\nPOST create card (XML)");
  printJson(await createCreditCard(sample));
}

async function main() {
  const action = process.argv[2] || "demo";

  try {
    if (action === "demo") {
      await demo();
      return;
    }

    if (action === "list") {
      printJson(await findAll());
      return;
    }

    if (action === "get") {
      const id = process.argv[3];
      if (!id) throw new Error("Usage: node index.js get <id>");
      printJson(await getCreditCard(id));
      return;
    }

    if (action === "validate") {
      const card = {
        creditCardId: Number(process.argv[3] || 42),
        number: Number(process.argv[4] || 26598),
        type: process.argv[5] || "VISA",
      };
      printJson(await validateCreditCard(card));
      return;
    }

    if (action === "create") {
      const card = {
        creditCardId: Number(process.argv[3] || 42),
        number: Number(process.argv[4] || 26598),
        type: process.argv[5] || "VISA",
      };
      printJson(await createCreditCard(card));
      return;
    }

    throw new Error(
      "Unknown action. Use: demo | list | get <id> | validate [id number type] | create [id number type]",
    );
  } catch (error) {
    console.error(error.message);
    process.exitCode = 1;
  }
}

module.exports = {
  findAll,
  getCreditCard,
  validateCreditCard,
  createCreditCard,
};

if (require.main === module) {
  main();
}
