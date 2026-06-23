const BASE_URL = "/AutoWashPro";

function getMessage(response) {
    return response.message || response.mess || "Unknown response";
}

function showMessage(message, type = "success") {
    const box = document.getElementById("messageBox");
    box.textContent = message;
    box.className = `message ${type}`;
}

async function requestJson(url, options = {}) {
    const response = await fetch(BASE_URL + url, {
        credentials: "same-origin",
        ...options
    });

    return response.json();
}

function getSlotFormData() {
    return {
        slotDate: document.getElementById("slotDate").value,
        startTime: document.getElementById("startTime").value,
        endTime: document.getElementById("endTime").value,
        capacity: Number(document.getElementById("capacity").value),
        status: document.getElementById("status").value
    };
}

function formatDate(value) {
    if (!value) return "";

    if (typeof value === "string") {
        return value;
    }

    if (value.year && value.month && value.day) {
        const month = String(value.month).padStart(2, "0");
        const day = String(value.day).padStart(2, "0");
        return `${value.year}-${month}-${day}`;
    }

    return "";
}

function formatTime(value) {
    if (!value) return "";

    if (typeof value === "string") {
        return value.substring(0, 5);
    }

    if (value.hour !== undefined && value.minute !== undefined) {
        const hour = String(value.hour).padStart(2, "0");
        const minute = String(value.minute).padStart(2, "0");
        return `${hour}:${minute}`;
    }

    return "";
}

async function loadSlots() {
    try {
        const result = await requestJson("/api/admin/slots", {
            method: "GET"
        });

        if (!result.success) {
            showMessage(getMessage(result), "error");

            if (getMessage(result) === "Not logged in" || getMessage(result) === "Access denied") {
                setTimeout(function () {
                    window.location.href = "login.jsp";
                }, 1000);
            }

            return;
        }

        renderSlots(result.data);
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function renderSlots(slots) {
    const tbody = document.getElementById("slotTableBody");
    tbody.innerHTML = "";

    slots.forEach(function (slot) {
        const slotDate = formatDate(slot.slotDate);
        const startTime = formatTime(slot.startTime);
        const endTime = formatTime(slot.endTime);

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${slot.slotId}</td>
            <td>${slotDate}</td>
            <td>${startTime}</td>
            <td>${endTime}</td>
            <td>${slot.capacity}</td>
            <td>${slot.status}</td>
            <td>
                <button type="button" onclick='editSlot(${JSON.stringify(slot)})'>Edit</button>
                <button type="button" class="danger" onclick="deleteSlot(${slot.slotId})">Delete</button>
            </td>
        `;

        tbody.appendChild(row);
    });
}

async function saveSlot(event) {
    event.preventDefault();

    const slotId = document.getElementById("slotId").value;
    const data = getSlotFormData();

    const isUpdate = slotId !== "";

    const url = isUpdate
        ? `/api/admin/slots?id=${slotId}`
        : "/api/admin/slots";

    const method = isUpdate ? "PUT" : "POST";

    try {
        const result = await requestJson(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(data)
        });

        if (result.success) {
            showMessage(getMessage(result), "success");
            resetForm();
            renderSlots(result.data);
        } else {
            showMessage(getMessage(result), "error");
        }
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function editSlot(slot) {
    document.getElementById("formTitle").textContent = "Update Slot";
    document.getElementById("slotId").value = slot.slotId;
    document.getElementById("slotDate").value = formatDate(slot.slotDate);
    document.getElementById("startTime").value = formatTime(slot.startTime);
    document.getElementById("endTime").value = formatTime(slot.endTime);
    document.getElementById("capacity").value = slot.capacity;
    document.getElementById("status").value = slot.status;
}

async function deleteSlot(slotId) {
    if (!confirm("Are you sure you want to delete this slot?")) {
        return;
    }

    try {
        const result = await requestJson(`/api/admin/slots?id=${slotId}`, {
            method: "DELETE"
        });

        if (result.success) {
            showMessage(getMessage(result), "success");
            renderSlots(result.data);
        } else {
            showMessage(getMessage(result), "error");
        }
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function resetForm() {
    document.getElementById("formTitle").textContent = "Add Slot";
    document.getElementById("slotId").value = "";
    document.getElementById("slotForm").reset();
    document.getElementById("status").value = "ACTIVE";
}

async function logout() {
    await requestJson("/api/auth/logout", {
        method: "POST"
    });

    window.location.href = "login.jsp";
    
}

document.getElementById("slotForm").addEventListener("submit", saveSlot);
document.getElementById("resetButton").addEventListener("click", resetForm);
document.getElementById("logoutLink").addEventListener("click", function (event) {
    event.preventDefault();
    logout();
});

loadSlots();