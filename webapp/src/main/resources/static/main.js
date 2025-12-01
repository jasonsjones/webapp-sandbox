console.log("Main JS loaded");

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
