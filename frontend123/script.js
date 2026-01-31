// Initialize complaints from localStorage or empty array
let complaints = JSON.parse(localStorage.getItem("complaints")) || [];
let id = complaints.length ? complaints[complaints.length - 1].id + 1 : 1;

// Show the selected section
function showSection(section) {
    document.querySelectorAll(".section").forEach(s => s.classList.remove("active"));
    document.getElementById(section).classList.add("active");
}

// Open admin login modal
function openAdminLogin() {
    document.getElementById("adminModal").style.display = "flex";
}

// Admin login
function adminLogin() {
    const pass = document.getElementById("adminPassword").value;
    if (pass === "admin123") {
        document.getElementById("adminModal").style.display = "none";
        showSection("admin");
        renderAdmin();
    } else {
        alert("Incorrect password");
    }
}

// Submit complaint
document.getElementById("complaintForm").addEventListener("submit", e => {
    e.preventDefault();
    const c = {
        id: id++,
        name: name.value,
        title: title.value,
        description: description.value,
        category: category.value,
        priority: priority.value,
        status: "Open",
        assigned: "Not assigned"
    };
    complaints.push(c);
    localStorage.setItem("complaints", JSON.stringify(complaints));
    e.target.reset();
    renderReporter();
});

// Render complaints for reporter
function renderReporter() {
    const box = document.getElementById("reporterList");
    box.innerHTML = "";
    complaints.forEach(c => {
        box.innerHTML += `
        <div class="card">
            <strong>${c.title}</strong><br>
            ${c.description}<br>
            <small>Status: ${c.status} | Priority: ${c.priority} | Assigned: ${c.assigned}</small>
        </div>`;
    });
}

// Render complaints for admin with buttons
function renderAdmin() {
    const box = document.getElementById("adminList");
    box.innerHTML = "";
    complaints.forEach(c => {
        box.innerHTML += `
        <div class="card">
            <strong>${c.title}</strong> (${c.category})<br>
            ${c.description}<br>
            <small>Reporter: ${c.name} | Status: ${c.status} | Assigned: ${c.assigned}</small>
            <div style="margin-top:10px;">
                <button class="admin-btn assign" onclick="assignComplaint(${c.id})">Assign</button>
                <button class="admin-btn status" onclick="updateStatus(${c.id})">Change Status</button>
                <button class="admin-btn delete" onclick="deleteComplaint(${c.id})">Delete</button>
            </div>
        </div>`;
    });
}

// Assign complaint
function assignComplaint(cid) {
    const admin = prompt("Assign to (enter name):");
    if (admin) {
        const c = complaints.find(c => c.id === cid);
        c.assigned = admin;
        localStorage.setItem("complaints", JSON.stringify(complaints));
        renderAdmin();
        renderReporter();
    }
}

// Update status
function updateStatus(cid) {
    const status = prompt("Enter new status (Open, In Progress, Resolved):");
    if (status) {
        const c = complaints.find(c => c.id === cid);
        c.status = status;
        localStorage.setItem("complaints", JSON.stringify(complaints));
        renderAdmin();
        renderReporter();
    }
}

// Delete complaint
function deleteComplaint(cid) {
    if (confirm("Are you sure you want to delete this complaint?")) {
        complaints = complaints.filter(c => c.id !== cid);
        localStorage.setItem("complaints", JSON.stringify(complaints));
        renderAdmin();
        renderReporter();
    }
}

// Initial render
renderReporter();



