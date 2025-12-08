class SandboxCreateUserForm extends HTMLElement {
    constructor() {
        super();
        this.attachShadow({ mode: "open" }); // Create a shadow DOM
    }

    async connectedCallback() {
        console.log(
            "SandboxCreateUserForm component connected to the DOM; fetching the template..."
        );
        try {
            const response = await fetch(
                "components/sandbox-create-user-form.html"
            ); // Fetch the HTML template
            const templateContent = await response.text();
            this.shadowRoot.innerHTML = templateContent; // Inject into shadow DOM

            // Set up event listeners after template is loaded
            this.setupEventListeners();
        } catch (error) {
            console.error("Error loading component template:", error);
            this.shadowRoot.innerHTML = "<p>Error loading component.</p>";
        }
    }

    setupEventListeners() {
        if (this.form) {
            this.form.addEventListener("submit", (event) =>
                this.handleSubmit(event)
            );
        }
    }

    handleSubmit(event) {
        event.preventDefault();

        const successMessage = this.shadowRoot.getElementById("successMessage");
        successMessage.style.display = "none";

        const formData = {
            firstName: this.shadowRoot.getElementById("firstName").value,
            lastName: this.shadowRoot.getElementById("lastName").value,
            email: this.shadowRoot.getElementById("email").value,
            password: this.shadowRoot.getElementById("password").value,
        };

        fetch("/api/v1/users/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify(formData),
        })
            .then((response) => {
                if (response.status === 201) {
                    successMessage.style.display = "block";
                    this.form.reset();
                } else {
                    // Handle other statuses/errors if needed
                    console.error("Error creating user:", response);
                }
            })
            .catch((error) => {
                console.error("Error:", error);
            });
    }

    get form() {
        return this.shadowRoot.getElementById("userForm");
    }
}

customElements.define("sandbox-create-user-form", SandboxCreateUserForm);
