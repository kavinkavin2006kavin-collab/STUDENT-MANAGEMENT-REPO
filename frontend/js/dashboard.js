/* =========================================================
   dashboard.js
   ---------------------------------------------------------
   Logic for the Dashboard page:
     - Protects the page (redirects to login if not authed)
     - Shows the logged-in username
     - Wires up the logout button
   ========================================================= */

requireLogin();     // from auth.js - redirect if not logged in
showUsername();     // from auth.js - display username in navbar

document.getElementById("logoutBtn").addEventListener("click", function (event) {
    event.preventDefault();
    logout(); // from auth.js
});
