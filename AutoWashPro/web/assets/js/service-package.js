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

function getServiceFormData() {
    return {
        serviceCode: document.getElementById("serviceCode").value.trim(),
        serviceName: document.getElementById("serviceName").value.trim(),
        description: document.getElementById("description").value.trim(),
        price: Number(document.getElementById("price").value),
        durationMinutes: Number(document.getElementById("durationMinutes").value),
        status: document.getElementById("status").value
    };
}

async function loadServices() {
    try {
        const result = await requestJson("/api/admin/services", {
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

        renderServices(result.data);
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function renderServices(services) {
    const tbody = document.getElementById("serviceTableBody");
    tbody.innerHTML = "";

    services.forEach(function (service) {
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${service.serviceId}</td>
            <td>${service.serviceCode}</td>
            <td>${service.serviceName}</td>
            <td>${service.price}</td>
            <td>${service.durationMinutes}</td>
            <td>${service.status}</td>
            <td>${service.description || ""}</td>
            <td>
                <button type="button" onclick='editService(${JSON.stringify(service)})'>Edit</button>
                <button type="button" class="danger" onclick="deleteService(${service.serviceId})">Delete</button>
            </td>
        `;

        tbody.appendChild(row);
    });
}

async function saveService(event) {
    event.preventDefault();

    const serviceId = document.getElementById("serviceId").value;
    const data = getServiceFormData();

    const isUpdate = serviceId !== "";

    const url = isUpdate
        ? `/api/admin/services?id=${serviceId}`
        : "/api/admin/services";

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
            renderServices(result.data);
        } else {
            showMessage(getMessage(result), "error");
        }
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function editService(service) {
    document.getElementById("formTitle").textContent = "Update Service Package";
    document.getElementById("serviceId").value = service.serviceId;
    document.getElementById("serviceCode").value = service.serviceCode;
    document.getElementById("serviceName").value = service.serviceName;
    document.getElementById("description").value = service.description || "";
    document.getElementById("price").value = service.price;
    document.getElementById("durationMinutes").value = service.durationMinutes;
    document.getElementById("status").value = service.status;
}

async function deleteService(serviceId) {
    if (!confirm("Are you sure you want to delete this service package?")) {
        return;
    }

    try {
        const result = await requestJson(`/api/admin/services?id=${serviceId}`, {
            method: "DELETE"
        });

        if (result.success) {
            showMessage(getMessage(result), "success");
            renderServices(result.data);
        } else {
            showMessage(getMessage(result), "error");
        }
    } catch (error) {
        showMessage("Cannot connect to server", "error");
        console.error(error);
    }
}

function resetForm() {
    document.getElementById("formTitle").textContent = "Add Service Package";
    document.getElementById("serviceId").value = "";
    document.getElementById("serviceForm").reset();
    document.getElementById("status").value = "ACTIVE";
}

async function logout() {
    await requestJson("/api/auth/logout", {
        method: "POST"
    });

    window.location.href = "login.jsp";
}

document.getElementById("serviceForm").addEventListener("submit", saveService);
document.getElementById("resetButton").addEventListener("click", resetForm);
document.getElementById("logoutLink").addEventListener("click", function (event) {
    event.preventDefault();
    logout();
});

loadServices();