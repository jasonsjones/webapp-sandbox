<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Webapp Sandbox (Dark Mode)</title>
        <link rel="stylesheet" href="styles.css" />
        <script src="main.js" defer></script>
    </head>
    <body>
        <div class="container">
            <h1>Hello from **webapp-sandbox**! 🌟</h1>
            <h2>A Spring Boot Learning Project</h2>

            <p>
                This simple index page confirms that your Spring Boot
                application is successfully serving **static content**. It's the
                first step in your journey of developing a robust web
                application.
            </p>

            <p>
                Use this space to start building your features, experiment with
                REST controllers, integrate databases, and practice your
                full-stack development skills.
            </p>

            <a href="#" class="cta-button">Explore Features (Coming Soon!)</a>
            <a href="/about" class="cta-button">Learn more</a>

            <div id="createUserForm" class="form-container">
                <h2>Register User</h2>
                <form id="userForm">
                    <div class="form-group">
                        <label for="firstName">First Name:</label>
                        <input
                            type="text"
                            id="firstName"
                            name="firstName"
                            required
                        />
                    </div>
                    <div class="form-group">
                        <label for="lastName">Last Name:</label>
                        <input
                            type="text"
                            id="lastName"
                            name="lastName"
                            required
                        />
                    </div>
                    <div class="form-group">
                        <label for="email">Email:</label>
                        <input type="email" id="email" name="email" required />
                    </div>
                    <button type="submit" class="submit-button">
                        Register
                    </button>
                </form>
                <div id="successMessage" class="success-message">
                    Register successful!
                </div>
            </div>

            <web-app></web-app>
            <div class="footer">
                <p>Ready to code. Happy Learning!</p>
            </div>
        </div>
        <script>
            document
                .getElementById("userForm")
                .addEventListener("submit", function (event) {
                    event.preventDefault();

                    const successMessage =
                        document.getElementById("successMessage");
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
        </script>
    </body>
</html>
