const BASE_URL = "/AutoWashPro";

function getMessage(response) {
    return response.message || response.mess || "Unknown response";
}

function showMessage(message, type = "success") {
    const box = document.getElementById("messageBox");
    if (!box) return;

    box.textContent = message;
    box.className = `message ${type}`;
}

async function getJson(url) {
    const response = await fetch(BASE_URL + url, {
        method: "GET",
        credentials: "same-origin"
    });

    return response.json();
}

async function logout() {
    await fetch(BASE_URL + "/api/auth/logout", {
        method: "POST",
        credentials: "same-origin"
    });

    window.location.href = "login.jsp";
}

async function loadCustomerHome() {
    try {
        const result = await getJson("/api/customer/home");

        if (!result.success) {
            showMessage(getMessage(result), "error");

            if (getMessage(result) === "Not logged in" || getMessage(result) === "Access denied") {
                setTimeout(function () {
                    window.location.href = "login.jsp";
                }, 1000);
            }

            return;
        }

        const data = result.data;

        document.getElementById("customerName").textContent = data.fullName;
        document.getElementById("vehicleCount").textContent = data.vehicleCount;
        document.getElementById("serviceCount").textContent = data.activeServices.length;

        renderServices(data.activeServices);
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
            <td>${service.serviceCode}</td>
            <td>${service.serviceName}</td>
            <td>${service.price}</td>
            <td>${service.durationMinutes} minutes</td>
            <td>${service.status}</td>
        `;

        tbody.appendChild(row);
    });
}

document.getElementById("logoutLink").addEventListener("click", function (event) {
    event.preventDefault();
    logout();
});

loadCustomerHome();