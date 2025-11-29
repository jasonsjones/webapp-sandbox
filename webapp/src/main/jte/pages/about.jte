@import com.jasonsjones.webapp.views.Page
@param Page page

@template.layouts.main(
    title = page.title(),
    description = page.description(),
    content = @`
    <div>
        <h2>About This Web Application</h2>
        <p>About page content goes here. This page provides information about the web application, its purpose, and the team behind it.</p>
    </div>
`)
