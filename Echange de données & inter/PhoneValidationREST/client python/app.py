import os
from urllib.error import HTTPError, URLError
from urllib.parse import urlencode
from urllib.request import urlopen

from flask import Flask, render_template, request

app = Flask(__name__)
API_URL = os.environ.get(
    "PHONE_VALIDATION_API_URL",
    "http://localhost:8080/PhoneValidationREST-1.0-SNAPSHOT/api/phone/validate",
)


@app.route("/", methods=["GET", "POST"])
def index():
    number = ""
    message = ""
    result_kind = ""

    if request.method == "POST":
        number = request.form.get("number", "").strip()
        if not number:
            message = "Please enter a phone number."
            result_kind = "error"
        else:
            query = urlencode({"number": number})
            try:
                with urlopen(f"{API_URL}?{query}", timeout=5) as response:
                    answer = response.read().decode("utf-8").strip().lower()

                if answer == "true":
                    message = f"Valid number: {number} is accepted."
                    result_kind = "success"
                elif answer == "false":
                    message = f"Invalid number: {number} is not accepted."
                    result_kind = "invalid"
                else:
                    message = "The API returned an unexpected response."
                    result_kind = "error"
            except HTTPError as error:
                message = f"The API returned HTTP {error.code}."
                result_kind = "error"
            except (URLError, TimeoutError) as error:
                message = f"Could not reach the API: {error.reason if isinstance(error, URLError) else error}"
                result_kind = "error"

    return render_template(
        "index.html",
        number=number,
        message=message,
        result_kind=result_kind,
    )


if __name__ == "__main__":
    app.run(host="127.0.0.1", port=5000, debug=False)
