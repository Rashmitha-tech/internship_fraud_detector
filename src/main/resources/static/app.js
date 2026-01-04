// Login Form
document.addEventListener("DOMContentLoaded", () => {

    const loginForm = document.getElementById("loginForm");
    if(loginForm){
        loginForm.addEventListener("submit", async e => {
            e.preventDefault();
            const data = {
                email: e.target.email.value,
                password: e.target.password.value
            };
            const res = await fetch("/api/auth/register", {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify(data)
            });
            if(res.ok){
                const user = await res.json();
                if(user.role === "STUDENT") window.location.href = "student-dashboard.html";
                else if(user.role === "COMPANY") window.location.href = "company-dashboard.html";
                else window.location.href = "admin-dashboard.html";
            } else {
                document.getElementById("errorMsg").textContent = "Invalid credentials!";
            }
        });
    }

    // Register Form
    const registerForm = document.getElementById("registerForm");
    if(registerForm){
        registerForm.addEventListener("submit", async e => {
            e.preventDefault();
            const data = {
                name: e.target.name.value,
                email: e.target.email.value,
                password: e.target.password.value,
                role: e.target.role.value
            };
            const res = await fetch("/api/auth/register", {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify(data)
            });
            if(res.ok){
                alert("Registered successfully!");
                window.location.href = "login.html";
            } else alert("Registration failed!");
        });
    }

    // Post Internship Form
    const postForm = document.getElementById("postForm");
    if(postForm){
        postForm.addEventListener("submit", async e => {
            e.preventDefault();
            const data = {
                title: e.target.title.value,
                description: e.target.description.value,
                companyName: e.target.companyName.value
            };
            const res = await fetch("/api/internships", {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify(data)
            });
            if(res.ok){
                alert("Internship posted!");
                window.location.href = "company-dashboard.html";
            } else alert("Failed to post internship!");
        });
    }

    // Load Internships (Student Dashboard)
    const internshipList = document.getElementById("internshipList");
    if(internshipList){
        fetch("/api/auth/register")
            .then(res => res.json())
            .then(data => {
                internshipList.innerHTML = data.map(i => `
                    <div class="card">
                        <h3>${i.title}</h3>
                        <p>${i.description}</p>
                        <p>Company: ${i.companyName}</p>
                        <p>Trust Score: <b>${i.trustScore}</b></p>
                        <p>Status: <b>${i.status}</b></p>
                        ${i.trustScore < 50 ? '<span style="color:red">⚠ Possibly Fake</span>' : ''}
                    </div>
                `).join("");
            });
    }
});
