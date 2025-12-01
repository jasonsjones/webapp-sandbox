console.log("Main JS loaded");
const form = document.getElementById("userForm");
if (form) {
    document.addEventListener("submit", function (event) {
        event.preventDefault();

        const successMessage = document.getElementById("successMessage");
        successMessage.style.display = "none";

        const formData = {
            firstName: document.getElementById("firstName").value,
            lastName: document.getElementById("lastName").value,
            email: document.getElementById("email").value,
        };

        fetch("/api/v1/users", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify(formData),
        })
            .then((response) => {
                if (response.status === 201) {
                    successMessage.style.display = "block";
                    document.getElementById("userForm").reset();
                } else {
                    // Handle other statuses/errors if needed
                    console.error("Error creating user:", response);
                }
            })
            .catch((error) => {
                console.error("Error:", error);
            });
    });
}

class WebApp extends HTMLElement {
    constructor() {
        super();
        this.attachShadow({ mode: "open" });
        this.shadowRoot.innerHTML = `
            <style>
                /* Styles for the web app */
                .container {
                    font-family: var(--font-family);
                    padding: 20px;
                    background-color: var(--container-color);
                }
                h1 {
                    color: var(--heading-color);
                }
            </style>
            <div class="container">
                <h1>Hello from a Web Component!</h1>
                <p>This is a simple web application component.</p>
            </div>
        `;
    }
}

customElements.define("web-app", WebApp);
