const API_URL =
  "http://localhost:8080/PhoneValidationREST-1.0-SNAPSHOT/api/phone/validate";

const form = document.querySelector("#validation-form");
const phoneInput = document.querySelector("#phone-number");
const submitButton = document.querySelector("#submit-button");
const result = document.querySelector("#result");

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const number = phoneInput.value.trim();

  if (!number) {
    result.className = "error";
    result.textContent = "Please enter a phone number.";
    return;
  }

  result.className = "pending";
  result.textContent = "Checking your number...";
  submitButton.disabled = true;

  try {
    const url = new URL(API_URL);
    url.searchParams.set("number", number);

    const response = await fetch(url);
    if (!response.ok) {
      throw new Error(`The API returned HTTP ${response.status}.`);
    }

    const answer = (await response.text()).trim().toLowerCase();
    if (answer !== "true" && answer !== "false") {
      throw new Error("The API returned an unexpected response.");
    }

    if (answer === "true") {
      result.className = "success";
      result.textContent = `Valid number: ${number} is accepted.`;
    } else {
      result.className = "invalid";
      result.textContent = `Invalid number: ${number} is not accepted.`;
    }
  } catch (error) {
    result.className = "error";
    result.textContent =
      `Could not validate the number. Check that the API is running and allows CORS. ${error.message}`;
  } finally {
    submitButton.disabled = false;
  }
});
