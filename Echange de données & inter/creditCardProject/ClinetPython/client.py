#!/usr/bin/env python3
"""Terminal client for the creditCardProject REST API."""

import argparse
import json
import os
import sys
import urllib.error
import urllib.request
import xml.etree.ElementTree as ET


BASE_URL = os.environ.get(
    "CARD_API_URL",
    "http://localhost:8080/creditCardProject-1.0-SNAPSHOT/api/cardValidator",
).rstrip("/")


def request(path="", method="GET", body=None, content_type=None):
    url = f"{BASE_URL}{path}"
    headers = {"Accept": "application/json"}
    data = None

    if body is not None:
        data = body if isinstance(body, bytes) else body.encode("utf-8")
        if content_type:
            headers["Content-Type"] = content_type

    req = urllib.request.Request(url, data=data, headers=headers, method=method)

    try:
        with urllib.request.urlopen(req, timeout=10) as response:
            raw_body = response.read().decode("utf-8")
            content_type = response.headers.get("Content-Type", "")
            result = json.loads(raw_body) if raw_body and "json" in content_type else raw_body or None
            return response.status, response.headers, result
    except urllib.error.HTTPError as error:
        detail = error.read().decode("utf-8", errors="replace")
        raise RuntimeError(
            f"Request to {url} failed: HTTP {error.code} {error.reason}"
            + (f" - {detail}" if detail else "")
        ) from error
    except urllib.error.URLError as error:
        raise RuntimeError(f"Could not connect to {url}: {error.reason}") from error


def make_card(card_id, number, card_type):
    return {
        "creditCardId": card_id,
        "number": number,
        "type": card_type,
    }


def get_all():
    return request()[2]


def get_one(card_id):
    return request(f"/{card_id}/")[2]


def validate(card):
    payload = json.dumps(card).encode("utf-8")
    return request("", method="POST", body=payload, content_type="application/json")[2]


def create(card):
    root = ET.Element("creditCard")
    for key in ("creditCardId", "number", "type"):
        child = ET.SubElement(root, key)
        child.text = str(card[key])

    xml_body = ET.tostring(root, encoding="utf-8", xml_declaration=True)
    status, headers, _ = request(
        "/create",
        method="POST",
        body=xml_body,
        content_type="application/xml",
    )
    return {"status": status, "location": headers.get("Location")}


def print_result(result):
    print(json.dumps(result, indent=2, ensure_ascii=False))


def main():
    global BASE_URL
    parser = argparse.ArgumentParser(description="Call the creditCardProject REST API.")
    parser.add_argument(
        "--base-url",
        default=BASE_URL,
        help="API resource URL (default: CARD_API_URL or %(default)s)",
    )
    commands = parser.add_subparsers(dest="command", required=True)

    commands.add_parser("list", help="List all credit cards")

    get_parser = commands.add_parser("get", help="Get a credit card by ID")
    get_parser.add_argument("id", type=int)

    validate_parser = commands.add_parser("validate", help="Validate a card using JSON")
    create_parser = commands.add_parser("create", help="Create a card using XML")
    demo_parser = commands.add_parser("demo", help="Run list, get, validate, and create examples")

    for command_parser in (validate_parser, create_parser, demo_parser):
        command_parser.add_argument("--id", type=int, default=42)
        command_parser.add_argument("--number", type=int, default=26598)
        command_parser.add_argument("--type", default="VISA")

    args = parser.parse_args()
    BASE_URL = args.base_url.rstrip("/")

    try:
        if args.command == "list":
            print_result(get_all())
        elif args.command == "get":
            print_result(get_one(args.id))
        elif args.command == "validate":
            print_result(validate(make_card(args.id, args.number, args.type)))
        elif args.command == "create":
            print_result(create(make_card(args.id, args.number, args.type)))
        elif args.command == "demo":
            sample = make_card(args.id, args.number, args.type)
            print("GET all cards")
            print_result(get_all())
            print("\nGET card")
            print_result(get_one(args.id))
            print("\nPOST validate (JSON)")
            print_result(validate(sample))
            print("\nPOST create (XML)")
            print_result(create(sample))
    except (RuntimeError, ValueError) as error:
        print(f"Error: {error}", file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
