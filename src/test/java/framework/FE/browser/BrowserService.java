package framework.FE.browser;

import org.openqa.selenium.remote.RemoteWebDriver;

import static framework.Logger.info;

public class BrowserService {

    public static final ThreadLocal<Browser> BROWSER_CONTAINER = new ThreadLocal<>();
    private static final BrowserFactory BROWSER_FACTORY = new BrowserFactory();

    public static BrowserFactory getBrowserFactory() {
        return BROWSER_FACTORY;
    }

    public static Browser getOrCreateBrowser() {
        Browser browser = BROWSER_CONTAINER.get();
        if (browser == null || ((RemoteWebDriver) browser.getDriver()).getSessionId() == null) {
            browser = getBrowserFactory().createBrowser();
            BROWSER_CONTAINER.set(browser);
        }
        return browser;
    }

    public static Browser getBrowser() {
        return BROWSER_CONTAINER.get();
    }

    public static void killBrowserIfNotNull() {
        Browser browser = getBrowser();
        if (browser != null) {
            try {
                browser.quit();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                info("KILLING DRIVER : " + browser);
                BROWSER_CONTAINER.remove();
                info("driver killed");
            }
        }
    }
}

