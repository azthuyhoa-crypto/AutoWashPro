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

function getVehicleFormData() {
    return {
        licensePlate: document.getElementById("licensePlate").value.trim(),
        vehicleType: document.getElementById("vehicleType").value,
        brand: document.getElementById("brand").value.trim(),
        model: document.getElementById("model").value.trim(),
        color: document.getElementById("color").value.trim()
    };
}

async function loadVehicles() {
    try {
        const result = await requestJson("/api/customer/vehicles", {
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

        renderVehicles(result.data);
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function renderVehicles(vehicles) {
    const tbody = document.getElementById("vehicleTableBody");
    tbody.innerHTML = "";

    vehicles.forEach(function (vehicle) {
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${vehicle.vehicleId}</td>
            <td>${vehicle.licensePlate}</td>
            <td>${vehicle.vehicleType}</td>
            <td>${vehicle.brand || ""}</td>
            <td>${vehicle.model || ""}</td>
            <td>${vehicle.color || ""}</td>
            <td>${vehicle.status}</td>
            <td>
                <button type="button" onclick='editVehicle(${JSON.stringify(vehicle)})'>Edit</button>
                <button type="button" class="danger" onclick="deleteVehicle(${vehicle.vehicleId})">Delete</button>
            </td>
        `;

        tbody.appendChild(row);
    });
}

async function saveVehicle(event) {
    event.preventDefault();

    const vehicleId = document.getElementById("vehicleId").value;
    const data = getVehicleFormData();

    const isUpdate = vehicleId !== "";

    const url = isUpdate
        ? `/api/customer/vehicles?id=${vehicleId}`
        : "/api/customer/vehicles";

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
            renderVehicles(result.data);
        } else {
            showMessage(getMessage(result), "error");
        }
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function editVehicle(vehicle) {
    document.getElementById("formTitle").textContent = "Update Vehicle";
    document.getElementById("vehicleId").value = vehicle.vehicleId;
    document.getElementById("licensePlate").value = vehicle.licensePlate;
    document.getElementById("vehicleType").value = vehicle.vehicleType;
    document.getElementById("brand").value = vehicle.brand || "";
    document.getElementById("model").value = vehicle.model || "";
    document.getElementById("color").value = vehicle.color || "";
}

async function deleteVehicle(vehicleId) {
    if (!confirm("Are you sure you want to delete this vehicle?")) {
        return;
    }

    try {
        const result = await requestJson(`/api/customer/vehicles?id=${vehicleId}`, {
            method: "DELETE"
        });

        if (result.success) {
            showMessage(getMessage(result), "success");
            renderVehicles(result.data);
        } else {
            showMessage(getMessage(result), "error");
        }
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function resetForm() {
    document.getElementById("formTitle").textContent = "Add Vehicle";
    document.getElementById("vehicleId").value = "";
    document.getElementById("vehicleForm").reset();
}

async function logout() {
    await requestJson("/api/auth/logout", {
        method: "POST"
    });

    window.location.href = "login.jsp";
}

document.getElementById("vehicleForm").addEventListener("submit", saveVehicle);
document.getElementById("resetButton").addEventListener("click", resetForm);
document.getElementById("logoutLink").addEventListener("click", function (event) {
    event.preventDefault();
    logout();
});

loadVehicles();