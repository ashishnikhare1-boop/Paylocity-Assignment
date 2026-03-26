package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import utils.ConfigReader;

public class LoginPage {
    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(ConfigReader.get("base.url"));
    }

    public void login() {
        page.locator("#Username").fill(ConfigReader.get("username"));
        page.locator("#Password").fill(ConfigReader.get("password"));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Log In")).click();
    }
}
