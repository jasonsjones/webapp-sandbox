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
    </head>
    <body>
        <header>
            <nav class="nav-bar">
                <div>
                    <a href="/" class="nav-bar-brand">WebApp</a>
                </div>
                <div class="nav-bar-content">
                    <ul class="nav-bar-links">
                        <li><a href="/">Home</a></li>
                        <li><a href="/about">About</a></li>
                    </ul>
                    <div class="nav-bar-right">
                        <a href="/" class="primary-button">Sign Up</a>
                        <a href="/" class="primary-button">Login</a>
                    </div>
                </div>
            </nav>
        </header>
        <div class="container">
            ${content}
        </div>
    </body>
</html>
