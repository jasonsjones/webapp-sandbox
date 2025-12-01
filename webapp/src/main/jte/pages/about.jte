@import com.jasonsjones.webapp.views.Page
@param Page page

@template.layouts.main(
    title = page.title(),
    description = page.description(),
    content = @`
    <div>
        <sandbox-banner>
            <p>This is slotted content from the about page.</p>
        </sandbox-banner>
        <h2>About</h2>
        <p>About page content goes here. This page provides information about the web application, its purpose, and the team behind it.</p>
    </div>
`)
