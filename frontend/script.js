const form = document.getElementById("contact-form");
const statusEl = document.getElementById("form-status");

const API_BASE = "http://localhost:8080";

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  statusEl.textContent = "Sending...";

  const formData = new FormData(form);
  const payload = {
    name: formData.get("name"),
    email: formData.get("email"),
    message: formData.get("message"),
  };

  try {
    const response = await fetch(`${API_BASE}/api/contact`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });

    if (!response.ok) {
      const error = await response.json().catch(() => ({}));
      throw new Error(error.message || "Failed to send message.");
    }

    form.reset();
    statusEl.textContent = "Message sent successfully!";
  } catch (error) {
    statusEl.textContent = error.message || "Something went wrong.";
  }
});

