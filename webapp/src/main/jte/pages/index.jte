@import com.jasonsjones.webapp.views.Page
@param Page page

@template.layouts.main(
    title = page.title(),
    description = page.description(),
    content = @`
            <sandbox-banner>
                <p>This is slotted content from the index page.</p>
            </sandbox-banner>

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
`)
