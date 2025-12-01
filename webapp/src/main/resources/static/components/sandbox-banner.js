class SandboxBanner extends HTMLElement {
    constructor() {
        super();
        this.attachShadow({ mode: "open" }); // Create a shadow DOM
    }

    async connectedCallback() {
        console.log(
            "SandboxBanner component connected to the DOM; fetching the template..."
        );
        try {
            const response = await fetch("components/sandbox-banner.html"); // Fetch the HTML template
            const templateContent = await response.text();
            this.shadowRoot.innerHTML = templateContent; // Inject into shadow DOM
        } catch (error) {
            console.error("Error loading component template:", error);
            this.shadowRoot.innerHTML = "<p>Error loading component.</p>";
        }
    }
}

customElements.define("sandbox-banner", SandboxBanner);
