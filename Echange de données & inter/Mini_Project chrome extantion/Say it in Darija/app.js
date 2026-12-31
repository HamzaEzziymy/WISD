const API_URL = "https://openrouter.ai/api/v1/chat/completions";
const MODEL = "openrouter/free";

const sourceText = document.querySelector("#source-text");
const sourceLanguage = document.querySelector("#source-language");
const apiKeyInput = document.querySelector("#api-key");
const translateButton = document.querySelector("#translate-button");
const translation = document.querySelector("#translation");
const outputHint = document.querySelector("#output-hint");
const errorMessage = document.querySelector("#error-message");
const copyButton = document.querySelector("#copy-button");
const forgetKeyButton = document.querySelector("#forget-key-button");
const sessionStorage = globalThis.chrome?.storage?.session;

document.querySelector("#char-count").textContent = `0 / ${sourceText.maxLength.toLocaleString()}`;
const sessionKeyReady = restoreSessionKey();

sourceText.addEventListener("input", () => {
  document.querySelector("#char-count").textContent =
    `${sourceText.value.length.toLocaleString()} / ${sourceText.maxLength.toLocaleString()}`;
});

document.querySelector("#clear-button").addEventListener("click", () => {
  sourceText.value = "";
  sourceText.dispatchEvent(new Event("input"));
  sourceText.focus();
  clearError();
});

apiKeyInput.addEventListener("change", saveApiKey);

forgetKeyButton.addEventListener("click", async () => {
  apiKeyInput.value = "";
  if (!sessionStorage) return;

  try {
    await sessionStorage.remove("openRouterApiKey");
    clearError();
  } catch {
    showError("Chrome could not remove the saved session key. Try closing and reopening the popup.");
  }
});

document.querySelector("#copy-button").addEventListener("click", async () => {
  const result = translation.textContent.trim();
  if (!result || copyButton.disabled) return;

  try {
    await navigator.clipboard.writeText(result);
    outputHint.textContent = "Copied to clipboard";
    window.setTimeout(() => {
      outputHint.textContent = "Darija · Moroccan Arabic";
    }, 1600);
  } catch {
    showError("Could not copy the translation. Please select and copy it manually.");
  }
});

translateButton.addEventListener("click", translate);

sourceText.addEventListener("keydown", (event) => {
  if ((event.ctrlKey || event.metaKey) && event.key === "Enter") translate();
});

async function translate() {
  clearError();
  await sessionKeyReady;
  const text = sourceText.value.trim();
  const apiKey = apiKeyInput.value.trim();

  if (!text) {
    showError("Enter some text to translate.");
    sourceText.focus();
    return;
  }
  if (!apiKey) {
    showError("Add your OpenRouter API key below to start translating.");
    document.querySelector(".api-settings details").open = true;
    apiKeyInput.focus();
    return;
  }

  setLoading(true);
  try {
    const saved = await saveApiKey();
    if (!saved) return;

    const response = await fetch(API_URL, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${apiKey}`,
      },
      body: JSON.stringify({
        model: MODEL,
        messages: [
          {
            role: "system",
            content:
              "You are an expert translator of Moroccan Darija (Moroccan Arabic). Translate the user's text into natural, everyday Moroccan Darija. Preserve the original meaning and tone. Write Darija in Arabic script by default. If the source text is Arabic, use clear Moroccan Darija rather than Modern Standard Arabic. Return only the translation, without quotation marks, labels, explanations, or transliteration.",
          },
          {
            role: "user",
            content: `Translate this text from ${sourceLanguage.value} into Moroccan Darija:\n\n${text}`,
          },
        ],
      }),
    });

    const data = await response.json().catch(() => null);
    if (!response.ok) {
      const detail = data?.error?.message;
      throw new Error(detail || `OpenRouter returned HTTP ${response.status}.`);
    }

    const result = data?.choices?.[0]?.message?.content;
    if (typeof result !== "string" || !result.trim()) {
      throw new Error("OpenRouter returned an empty translation. Please try again.");
    }

    translation.textContent = result.trim();
    translation.className = "translation-result";
    translation.setAttribute("dir", "auto");
    copyButton.disabled = false;
  } catch (error) {
    showError(
      error instanceof TypeError
        ? "Could not reach OpenRouter. Check your internet connection and try again."
        : error.message,
    );
  } finally {
    setLoading(false);
  }
}

async function restoreSessionKey() {
  if (!sessionStorage) return;
  try {
    const stored = await sessionStorage.get("openRouterApiKey");
    if (stored.openRouterApiKey && !apiKeyInput.value) {
      apiKeyInput.value = stored.openRouterApiKey;
    }
  } catch {
    showError("Chrome could not read the temporary API key. Try reloading the extension.");
  }
}

async function saveApiKey() {
  if (!sessionStorage) return true;
  try {
    const apiKey = apiKeyInput.value.trim();
    if (apiKey) {
      await sessionStorage.set({ openRouterApiKey: apiKey });
    } else {
      await sessionStorage.remove("openRouterApiKey");
    }
    return true;
  } catch {
    showError("Chrome could not save the temporary API key. Check the extension storage permission.");
    return false;
  }
}

function setLoading(isLoading) {
  translateButton.disabled = isLoading;
  translateButton.querySelector("span").textContent = isLoading ? "Translating…" : "Translate";
  if (isLoading) {
    translation.textContent = "Finding the right words…";
    translation.className = "translation-placeholder";
    translation.removeAttribute("dir");
    copyButton.disabled = true;
  }
}

function clearError() {
  errorMessage.textContent = "";
  errorMessage.hidden = true;
}

function showError(message) {
  errorMessage.textContent = message;
  errorMessage.hidden = false;
}
