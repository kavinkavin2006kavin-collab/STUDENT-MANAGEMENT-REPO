/* =========================================================
   add-student.js
   ---------------------------------------------------------
   Logic for the "Add Student" page:
     - Protects the page
     - Validates the form fields
     - Sends a POST request to /students using fetch()
   ========================================================= */

requireLogin();
showUsername();

document.getElementById("logoutBtn").addEventListener("click", function (event) {
    event.preventDefault();
    logout();
});

const addStudentForm = document.getElementById("addStudentForm");
const alertSuccess = document.getElementById("formAlertSuccess");
const alertError = document.getElementById("formAlertError");

// Simple email format check (basic validation on the frontend;
// the backend also validates using @Email as a second safety net)
function isValidEmail(email) {
    return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
}

addStudentForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const nameInput = document.getElementById("name");
    const emailInput = document.getElementById("email");
    const courseInput = document.getElementById("course");

    const nameError = document.getElementById("nameError");
    const emailError = document.getElementById("emailError");
    const courseError = document.getElementById("courseError");

    // Reset alerts/errors
    [nameError, emailError, courseError].forEach(el => el.style.display = "none");
    alertSuccess.style.display = "none";
    alertError.style.display = "none";

    const name = nameInput.value.trim();
    const email = emailInput.value.trim();
    const course = courseInput.value.trim();

    // ---------- Basic frontend validation ----------
    let hasError = false;
    if (name === "") {
        nameError.style.display = "block";
        hasError = true;
    }
    if (email === "" || !isValidEmail(email)) {
        emailError.style.display = "block";
        hasError = true;
    }
    if (course === "") {
        courseError.style.display = "block";
        hasError = true;
    }
    if (hasError) return;

    // ---------- Send data to backend ----------
    fetch(`${API_BASE_URL}/students`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name, email, course })
    })
        .then(async (response) => {
            const data = await response.json();
            if (response.ok) {
                alertSuccess.textContent = `Student "${data.name}" added successfully!`;
                alertSuccess.style.display = "block";
                addStudentForm.reset();
            } else {
                // Handle validation errors returned by the backend
                const message = data.fieldErrors
                    ? Object.values(data.fieldErrors).join(", ")
                    : (data.message || "Failed to add student.");
                alertError.textContent = message;
                alertError.style.display = "block";
            }
        })
        .catch((error) => {
            alertError.textContent = "Could not reach the server. Is the backend running on port 8080?";
            alertError.style.display = "block";
            console.error("Add student error:", error);
        });
});
