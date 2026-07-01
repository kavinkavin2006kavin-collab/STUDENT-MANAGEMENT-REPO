/* =========================================================
   login.js
   ---------------------------------------------------------
   Handles the login form: basic validation + calling the
   backend's POST /login API using fetch().
   ========================================================= */

// If the user is already logged in, skip the login page.
if (localStorage.getItem("authToken")) {
    window.location.href = "dashboard.html";
}

const loginForm = document.getElementById("loginForm");
const loginAlert = document.getElementById("loginAlert");

loginForm.addEventListener("submit", function (event) {
    event.preventDefault(); // stop the page from reloading

    const usernameInput = document.getElementById("username");
    const passwordInput = document.getElementById("password");
    const usernameError = document.getElementById("usernameError");
    const passwordError = document.getElementById("passwordError");

    // Reset previous error states
    usernameError.style.display = "none";
    passwordError.style.display = "none";
    loginAlert.style.display = "none";

    const username = usernameInput.value.trim();
    const password = passwordInput.value.trim();

    // ---------- Basic frontend validation ----------
    let hasError = false;
    if (username === "") {
        usernameError.style.display = "block";
        hasError = true;
    }
    if (password === "") {
        passwordError.style.display = "block";
        hasError = true;
    }
    if (hasError) return;

    // ---------- Call backend login API ----------
    fetch(`${API_BASE_URL}/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username: username, password: password })
    })
        .then(async (response) => {
            const data = await response.json();
            if (response.ok && data.success) {
                // Save token + username so protected pages know we're logged in
                localStorage.setItem("authToken", data.token);
                localStorage.setItem("username", username);
                window.location.href = "dashboard.html";
            } else {
                loginAlert.textContent = data.message || "Invalid username or password";
                loginAlert.style.display = "block";
            }
        })
        .catch((error) => {
            loginAlert.textContent = "Could not reach the server. Is the backend running on port 8080?";
            loginAlert.style.display = "block";
            console.error("Login error:", error);
        });
});
