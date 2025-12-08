@import gg.jte.Content

@param Content content
@param String title = "Webapp Sandbox"
@param String description = "A Spring Boot learning project"

<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <meta name="description" content="${description}" />
        <title>${title}</title>
        <link rel="stylesheet" href="styles.css" />
        <script src="main.js" defer></script>
        <script src="components/sandbox-banner.js" defer></script>
        <script src="components/sandbox-navbar.js" defer></script>
        <script src="components/sandbox-create-user-form.js" defer></script>
        <script src="components/sandbox-login-form.js" defer></script>
    </head>
    <body>
        <header>
            <sandbox-navbar></sandbox-navbar>
        </header>
        <main class="container">
            <sandbox-banner> </sandbox-banner>
            ${content}
        </main>
    </body>
</html>
