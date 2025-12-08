@import com.jasonsjones.webapp.views.Page
@param Page page

@template.layouts.main(
    title = page.title(),
    description = page.description(),
    content = @`
        <web-app></web-app>
        <div class="footer">
            <p>Ready to code. Happy Learning!</p>
        </div>
`)
