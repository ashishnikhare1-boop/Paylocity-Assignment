package utils;

import com.microsoft.playwright.*;

public class TestContext {
    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> BROWSER_CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    private String currentFirstName;
    private String currentLastName;
    private int currentDependents;
    private boolean employeeSaveAttempted;

    public void startBrowser() {
        Playwright playwright = Playwright.create();
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(ConfigReader.getBoolean("headless"))
                .setSlowMo(Double.parseDouble(ConfigReader.get("slowmo")));

        Browser browser = switch (ConfigReader.get("browser").toLowerCase()) {
            case "firefox" -> playwright.firefox().launch(launchOptions);
            case "webkit" -> playwright.webkit().launch(launchOptions);
            default -> playwright.chromium().launch(launchOptions);
        };

        BrowserContext context = browser.newContext();
        Page page = context.newPage();

        PLAYWRIGHT.set(playwright);
        BROWSER.set(browser);
        BROWSER_CONTEXT.set(context);
        PAGE.set(page);
    }

    public void closeBrowser() {
        if (BROWSER_CONTEXT.get() != null) {
            BROWSER_CONTEXT.get().close();
            BROWSER_CONTEXT.remove();
        }
        if (BROWSER.get() != null) {
            BROWSER.get().close();
            BROWSER.remove();
        }
        if (PLAYWRIGHT.get() != null) {
            PLAYWRIGHT.get().close();
            PLAYWRIGHT.remove();
        }
        PAGE.remove();
    }

    public Page page() {
        return PAGE.get();
    }

    public String getCurrentFirstName() {
        return currentFirstName;
    }

    public void setCurrentFirstName(String currentFirstName) {
        this.currentFirstName = currentFirstName;
    }

    public String getCurrentLastName() {
        return currentLastName;
    }

    public void setCurrentLastName(String currentLastName) {
        this.currentLastName = currentLastName;
    }

    public int getCurrentDependents() {
        return currentDependents;
    }

    public void setCurrentDependents(int currentDependents) {
        this.currentDependents = currentDependents;
    }

    public boolean isEmployeeSaveAttempted() {
        return employeeSaveAttempted;
    }

    public void setEmployeeSaveAttempted(boolean employeeSaveAttempted) {
        this.employeeSaveAttempted = employeeSaveAttempted;
    }
}
