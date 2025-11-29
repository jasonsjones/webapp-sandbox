@import com.jasonsjones.webapp.views.Page
@param Page page

@template.layouts.main(
    title = page.title(),
    description = page.description(),
    content = @`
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
`)
