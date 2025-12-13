class SandboxLoginForm extends HTMLElement {
    constructor() {
        super();
        this.attachShadow({ mode: "open" });
    }

    async connectedCallback() {
        const response = await fetch("/components/sandbox-login-form.html");
        const html = await response.text();
        const template = new DOMParser()
            .parseFromString(html, "text/html")
            .querySelector("template#sandbox-login-form");
        this.shadowRoot.appendChild(template.content.cloneNode(true));

        this.shadowRoot
            .querySelector("form")
            .addEventListener("submit", this.handleSubmit.bind(this));
    }

    async handleSubmit(event) {
        event.preventDefault();
        const form = this.shadowRoot.querySelector("form");
        const email = form.email.value;
        const password = form.password.value;
        const successMessage = this.shadowRoot.getElementById("successMessage");
        successMessage.style.display = "none";

        try {
            const response = await fetch("/api/v1/auth/login", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify({ email, password }),
            });

            if (response.ok) {
                successMessage.style.display = "block";
                this.form.reset();
                setTimeout(() => {
                    window.location.href = "/";
                }, 2000);
            } else {
                // Handle login failure
                console.error("Login failed");
            }
        } catch (error) {
            console.error("Error during login:", error);
        }
    }

    get form() {
        return this.shadowRoot.getElementById("loginForm");
    }
}

customElements.define("sandbox-login-form", SandboxLoginForm);
