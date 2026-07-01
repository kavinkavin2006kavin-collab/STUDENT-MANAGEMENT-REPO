/* =========================================================
   view-students.js
   ---------------------------------------------------------
   Logic for the "View Students" page:
     - Protects the page
     - Fetches all students (GET /students) and renders a table
     - Lets the user edit a row inline (PUT /students/{id})
     - Lets the user delete a row (DELETE /students/{id})
   ========================================================= */

requireLogin();
showUsername();

document.getElementById("logoutBtn").addEventListener("click", function (event) {
    event.preventDefault();
    logout();
});

const tableBody = document.getElementById("studentsTableBody");
const emptyState = document.getElementById("emptyState");
const alertSuccess = document.getElementById("tableAlertSuccess");
const alertError = document.getElementById("tableAlertError");
const refreshBtn = document.getElementById("refreshBtn");

function showSuccess(message) {
    alertError.style.display = "none";
    alertSuccess.textContent = message;
    alertSuccess.style.display = "block";
}

function showError(message) {
    alertSuccess.style.display = "none";
    alertError.textContent = message;
    alertError.style.display = "block";
}

/**
 * Fetches all students from the backend and renders the table.
 */
function loadStudents() {
    fetch(`${API_BASE_URL}/students`)
        .then(async (response) => {
            if (!response.ok) throw new Error("Failed to load students");
            return response.json();
        })
        .then((students) => renderTable(students))
        .catch((error) => {
            showError("Could not load students. Is the backend running on port 8080?");
            console.error("Load students error:", error);
        });
}

/**
 * Renders the student list into the HTML table.
 */
function renderTable(students) {
    tableBody.innerHTML = ""; // clear existing rows

    if (!students || students.length === 0) {
        emptyState.style.display = "block";
        return;
    }
    emptyState.style.display = "none";

    students.forEach((student) => {
        const row = document.createElement("tr");
        row.setAttribute("data-id", student.id);

        row.innerHTML = `
            <td>${student.id}</td>
            <td class="cell-name">${escapeHtml(student.name)}</td>
            <td class="cell-email">${escapeHtml(student.email)}</td>
            <td class="cell-course">${escapeHtml(student.course)}</td>
            <td class="actions-cell">
                <button class="btn btn-secondary btn-sm edit-btn">Edit</button>
                <button class="btn btn-danger btn-sm delete-btn">Delete</button>
            </td>
        `;

        tableBody.appendChild(row);
    });

    // Wire up Edit and Delete buttons for every row
    document.querySelectorAll(".edit-btn").forEach(btn => {
        btn.addEventListener("click", handleEditClick);
    });
    document.querySelectorAll(".delete-btn").forEach(btn => {
        btn.addEventListener("click", handleDeleteClick);
    });
}

/**
 * Escapes HTML special characters to prevent broken markup
 * or basic script injection when displaying student data.
 */
function escapeHtml(text) {
    const div = document.createElement("div");
    div.textContent = text;
    return div.innerHTML;
}

/**
 * Turns a table row into editable input fields when
 * "Edit" is clicked.
 */
function handleEditClick(event) {
    const row = event.target.closest("tr");
    const id = row.getAttribute("data-id");

    const nameCell = row.querySelector(".cell-name");
    const emailCell = row.querySelector(".cell-email");
    const courseCell = row.querySelector(".cell-course");
    const actionsCell = row.querySelector(".actions-cell");

    const currentName = nameCell.textContent;
    const currentEmail = emailCell.textContent;
    const currentCourse = courseCell.textContent;

    nameCell.innerHTML = `<input type="text" class="edit-input" value="${currentName}">`;
    emailCell.innerHTML = `<input type="email" class="edit-input" value="${currentEmail}">`;
    courseCell.innerHTML = `<input type="text" class="edit-input" value="${currentCourse}">`;

    actionsCell.innerHTML = `
        <button class="btn btn-success btn-sm save-btn">Save</button>
        <button class="btn btn-secondary btn-sm cancel-btn">Cancel</button>
    `;

    actionsCell.querySelector(".save-btn").addEventListener("click", () => saveEdit(id, row));
    actionsCell.querySelector(".cancel-btn").addEventListener("click", () => loadStudents());
}

/**
 * Sends the updated values to the backend via PUT /students/{id}.
 */
function saveEdit(id, row) {
    const name = row.querySelector(".cell-name input").value.trim();
    const email = row.querySelector(".cell-email input").value.trim();
    const course = row.querySelector(".cell-course input").value.trim();

    // Basic validation before sending
    if (name === "" || email === "" || course === "") {
        showError("All fields are required to update a student.");
        return;
    }

    fetch(`${API_BASE_URL}/students/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name, email, course })
    })
        .then(async (response) => {
            const data = await response.json();
            if (response.ok) {
                showSuccess(`Student "${data.name}" updated successfully!`);
                loadStudents();
            } else {
                const message = data.fieldErrors
                    ? Object.values(data.fieldErrors).join(", ")
                    : (data.message || "Failed to update student.");
                showError(message);
            }
        })
        .catch((error) => {
            showError("Could not reach the server while updating.");
            console.error("Update student error:", error);
        });
}

/**
 * Deletes a student after asking for confirmation.
 */
function handleDeleteClick(event) {
    const row = event.target.closest("tr");
    const id = row.getAttribute("data-id");
    const name = row.querySelector(".cell-name").textContent;

    const confirmed = confirm(`Are you sure you want to delete "${name}"?`);
    if (!confirmed) return;

    fetch(`${API_BASE_URL}/students/${id}`, { method: "DELETE" })
        .then((response) => {
            if (response.ok) {
                showSuccess(`Student "${name}" deleted successfully.`);
                loadStudents();
            } else {
                showError("Failed to delete student.");
            }
        })
        .catch((error) => {
            showError("Could not reach the server while deleting.");
            console.error("Delete student error:", error);
        });
}

// Refresh button
refreshBtn.addEventListener("click", loadStudents);

// Load students as soon as the page opens
loadStudents();
