package framework.FE.browser;

import framework.FE.elements.Container;
import framework.PropertyReader;
import framework.FE.elements.Button;
import org.openqa.selenium.*;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import static framework.Logger.info;
import static framework.PropertyReader.getConfigData;

public class Browser {
    private WebDriver webDriver;
    private String timeouts;
    private static Long browserExplicitWait;

    public Browser(WebDriver webDriver) {
        this.timeouts = PropertyReader.getConfigData("page_load_timeout");
        this.webDriver = webDriver;
        browserExplicitWait = Long.parseLong(getConfigData("explicit_wait"));
        setPageLoadTimeout(timeouts);
    }

    public void clearCookie(String cookieName){
        info("Clearing the cookie named " + cookieName);
        webDriver.manage().deleteCookieNamed(cookieName);
    }

    public WebDriver getDriver(){
        return webDriver;
    }

    public void quit() {
        info("Trying to close the browser");
        if (webDriver != null) {
            webDriver.close();
            webDriver.quit();
        }
    }

    public void maximize() {
       info("Browser window maximized");
        webDriver.manage().window().maximize();
    }

    public void scrollToFooter() {
        info("Scrolling to footer");
//        pageLoadingTrigger();
        new WebDriverWait(webDriver, browserExplicitWait)
                .pollingEvery(Duration.ofMillis(1000))
                .withTimeout(Duration.ofSeconds(browserExplicitWait))
                .until(driver -> {
                    ((JavascriptExecutor) webDriver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
                    double clientHeight = Math.floor(Double.parseDouble(((JavascriptExecutor) webDriver)
                            .executeScript("return document.documentElement.clientHeight").toString()));
                    double offsetY = Math.floor(Double.parseDouble(((JavascriptExecutor) webDriver)
                            .executeScript("return window.pageYOffset").toString()));
                    double scrollHeight = Math.floor(Double.parseDouble((((JavascriptExecutor) webDriver)
                            .executeScript("return document.body.scrollHeight").toString())));
                    return clientHeight + offsetY >= scrollHeight - 10 || clientHeight + offsetY <= scrollHeight + 10
                            && new Container(By.xpath("//footer")).isInViewPort();
                });
    }

    public void scrollToTop() {
        new WebDriverWait(webDriver, browserExplicitWait)
                .pollingEvery(Duration.ofSeconds(1))
                .withTimeout(Duration.ofSeconds(browserExplicitWait))
                .until(driver -> {
                    ((JavascriptExecutor) webDriver).executeScript("window.scrollTo(0, -document.body.scrollHeight);");
                    long offsetY = Math.round(Double.parseDouble(((JavascriptExecutor) webDriver)
                            .executeScript("return window.pageYOffset").toString()));
                    return offsetY == 0;
                });
    }

    public void switchToFirstTab() {
        webDriver.switchTo().window(getListOfTabs().get(0));
        waitForPageToLoad();
    }

    public void switchToNewTab(int tabIndex) {
        webDriver.switchTo().window(getListOfTabs().get(tabIndex));
        waitForPageToLoad();
    }

    public void switchToNewTab(){
        ((JavascriptExecutor) webDriver).executeScript("window.open();");
        ArrayList<String> tabs = new ArrayList<>(webDriver.getWindowHandles());
        webDriver.switchTo().window(tabs.get(tabs.size() - 1));
    }

    public String getCurrentUrl() {
        String value = webDriver.getCurrentUrl();
        return value;
    }

    public ArrayList<String> getListOfTabs() {
        ArrayList<String> tabsList = new ArrayList<>(webDriver.getWindowHandles());
        return tabsList;
    }

    public byte[] getScreenshot() {
        return ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.BYTES);
    }

    public void navigateBackWithClosingPopup() {
        navigateBack();
        info("Close popup if it shows up");
        Button closePopup = new Button(By.xpath("//button[@class='close_popup_round']"));
//        if (closePopup.isDisplayedWithoutTimeout()) closePopup.click();
    }

    public void navigateBack() {
        info("Browser goes back");
        webDriver.navigate().back();
            new Button(By.xpath("//div[@class='site_search__btn']")).click();
            new Button(By.xpath("//div[@class='site_search__close']")).click();
            scrollToFooter();
            scrollToTop();
    }

    public void navigateBackMobile() {
        info("Browser goes back");
        webDriver.navigate().back();
    }

    public void forward() {
       info("Browser goes forward");
        webDriver.navigate().forward();
    }

    public void waitForPageToLoad() {
        new WebDriverWait(webDriver, Long.parseLong(getConfigData("page_load_timeout")))
                .until(ExpectedConditions.jsReturnsValue("return document.readyState" + " == " + "\"complete\""));
    }

    public void to(String url) {
        info("Browser goes to: " + url);
        webDriver.navigate().to(url);
    }

    public void to(URL url) {
       info("Browser goes to: " + url);
        webDriver.navigate().to(url);
    }

    public void refresh() {
        info("Refreshing the page");
        webDriver.navigate().refresh();
    }

    public void setPageLoadTimeout(String timeout) {
        info("Page load timeout: " + timeout);
        webDriver.manage().timeouts().pageLoadTimeout(Long.parseLong(timeout), TimeUnit.SECONDS);
    }

    public LogEntries getLogs(final String logKind) {
        return webDriver.manage().logs().get(LogType.BROWSER);
    }

    public void scroll(String pixels) {
        ((JavascriptExecutor)webDriver).executeScript(String.format("scrollBy(0, %s, {behavior:'smooth'})", pixels));
    }
}
