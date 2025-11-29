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
            ${content}
        </div>
    </body>
</html>
