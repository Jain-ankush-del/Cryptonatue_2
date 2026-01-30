package framework.FE.browser;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static constants.BrowserViews.DESKTOP_VIEW;
import static constants.BrowserViews.MOBILE_VIEW;
import static framework.EnvAnalyzer.browserView;
import static framework.Logger.info;

public class BrowserFactory {

    public Browser createBrowser() {
        WebDriver driver = getDriver();
        Browser browser = new Browser(driver);
        info("Browser is ready");
        return browser;
    }

    protected WebDriver getDriver() {
        WebDriver driver;
        Map<String, Object> mobileEmulation = new HashMap<>();
        ChromeOptions options = new ChromeOptions();
        switch (browserView) {
            case DESKTOP_VIEW: {
                WebDriverManager.chromedriver().setup();
                options.addArguments(
                        //"--headless",
                        "--disable-gpu", "--window-size=1920,1200",
                        "--ignore-certificate-errors", "--disable-extensions", "--no-sandbox", "--disable-dev-shm-usage");
                options.setExperimentalOption(
                        "excludeSwitches", Collections.singletonList("enable-automation"));
                driver = new ChromeDriver(options);
                info("Chrome (desktop) has been started");
                break;
            }
            case MOBILE_VIEW: {
                mobileEmulation.put("deviceName", "iPhone 12 Pro");
                options.setExperimentalOption("mobileEmulation", mobileEmulation);
                options.addArguments("force-device-scale-factor=0.75");
                options.addArguments("high-dpi-support=0.75");
                options.addArguments("--headless");
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(options);
                info("iOS emulator has been started");
                break;
            }
            case "android": {
                mobileEmulation.put("deviceName", "Samsung Galaxy S20 Ultra");
                options.setExperimentalOption("mobileEmulation", mobileEmulation);
                options.addArguments("force-device-scale-factor=0.75");
                options.addArguments("high-dpi-support=0.75");
                options.addArguments("--headless");
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(options);
                info("Android emulator has been started");
                break;
            }
            default:
                throw new IllegalArgumentException(String.format("Browser view [%s] is not supported.", browserView));
        }
        return driver;
    }
}
