@import com.jasonsjones.webapp.views.Page
@param Page page

@template.layouts.main(
    title = page.title(),
    description = page.description(),
    content = @`
            <sandbox-banner>
                <p>This is slotted content from the index page.</p>
            </sandbox-banner>

            <sandbox-create-user-form></sandbox-create-user-form>
            <web-app></web-app>
            <div class="footer">
                <p>Ready to code. Happy Learning!</p>
            </div>
        </div>
`)
