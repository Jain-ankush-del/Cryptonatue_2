package pageobject;

import framework.FE.BasePage;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.net.URL;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class PageSource extends BasePage {
    public PageSource(URL url) {
        super("view-source:", url);
    }
    Label wpRocketNotice = new Label(By.xpath("//span[@class='html-comment'][contains(text(),'Performance optimized by WP Rocket')]"));
    public PageSource checkWpRocketNoticeIsPresent(){
        info("Verifying whether WP Rocket notice is present on the page");
        getSoftAssert().assertTrue(wpRocketNotice.isPresent(),
                "WP Rocket message isn't displayed on " + getOrCreateBrowser().getCurrentUrl());
        return this;
    }
}
