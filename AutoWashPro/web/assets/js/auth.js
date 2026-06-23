const BASE_URL = "/AutoWashPro";

function getMessage(response) {
    return response.message || response.mess || "Unknown response";
}

function showMessage(message, type = "success") {
    const box = document.getElementById("messageBox");
    if (!box)
        return;

    box.textContent = message;
    box.className = `message ${type}`;
}

async function postJson(url, data) {
    const response = await fetch(BASE_URL + url, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        credentials: "same-origin",
        body: JSON.stringify(data)
    });

    return response.json();
}

function redirectByRole(roleCode) {
    if (roleCode === "CUSTOMER") {
        window.location.href = "customer-home.jsp";
    } else if (roleCode === "ADMIN") {
        window.location.href = "service-package-management.jsp";
    } else if (roleCode === "STAFF") {
        showMessage("Staff page will be implemented in Iteration 2", "success");
    } else if (roleCode === "MANAGER") {
        showMessage("Manager page will be implemented in Iteration 3", "success");
    } else {
        showMessage("Unknown role", "error");
    }
}

const loginForm = document.getElementById("loginForm");
if (loginForm) {
    loginForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const data = {
            emailOrPhone: document.getElementById("emailOrPhone").value.trim(),
            password: document.getElementById("password").value
        };

        try {
            const result = await postJson("/api/auth/login", data);

            if (result.success) {
                showMessage(getMessage(result), "success");
                setTimeout(function () {
                    redirectByRole(result.data.roleCode);
                }, 500);
            } else {
                showMessage(getMessage(result), "error");
            }
        } catch (error) {
            showMessage("Cannot connect to server", "error");
            console.error(error);
        }
    });
}

const registerForm = document.getElementById("registerForm");
if (registerForm) {
    registerForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const data = {
            fullName: document.getElementById("fullName").value.trim(),
            email: document.getElementById("email").value.trim(),
            phoneNumber: document.getElementById("phoneNumber").value.trim(),
            password: document.getElementById("password").value,
            confirmPassword: document.getElementById("confirmPassword").value
        };

        try {
            const result = await postJson("/api/auth/register", data);

            if (result.success) {
                showMessage(getMessage(result) + ". Redirecting to login...", "success");

                setTimeout(function () {
                    window.location.href = "login.jsp";
                }, 1000);
            } else {
                showMessage(getMessage(result), "error");
            }
        } catch (error) {
            showMessage("Cannot connect to server", "error");
            console.error(error);
        }
    });
}