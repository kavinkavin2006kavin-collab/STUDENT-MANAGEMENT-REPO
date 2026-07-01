/* =========================================================
   auth.js
   ---------------------------------------------------------
   Shared helper included on every "protected" page
   (dashboard, add-student, view-students).

   It does two simple jobs:
     1) Defines the backend API base URL used by all pages.
     2) Checks if the user is logged in (a token exists in
        localStorage). If not, it redirects back to the
        login page.

   NOTE: This is a simple, beginner-friendly way to protect
   pages on the frontend. It is NOT real security (a user
   could edit localStorage manually) - real apps combine
   this with server-side checks (e.g. Spring Security).
   ========================================================= */

// Base URL of our Spring Boot backend.
// Change this if your backend runs on a different port.
const API_BASE_URL = "http://localhost:8080";

/**
 * Redirects to the login page if no auth token is found.
 * Call this at the top of every protected page.
 */
function requireLogin() {
    const token = localStorage.getItem("authToken");
    if (!token) {
        window.location.href = "index.html";
    }
}

/**
 * Logs the user out: calls the backend /logout endpoint,
 * clears localStorage, and redirects to the login page.
 */
function logout() {
    const token = localStorage.getItem("authToken");

    fetch(`${API_BASE_URL}/logout`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ token: token })
    }).finally(() => {
        localStorage.removeItem("authToken");
        localStorage.removeItem("username");
        window.location.href = "index.html";
    });
}

/**
 * Displays the logged-in username in the navbar, if an
 * element with id="navUsername" exists on the page.
 */
function showUsername() {
    const usernameEl = document.getElementById("navUsername");
    if (usernameEl) {
        usernameEl.textContent = localStorage.getItem("username") || "User";
    }
}
