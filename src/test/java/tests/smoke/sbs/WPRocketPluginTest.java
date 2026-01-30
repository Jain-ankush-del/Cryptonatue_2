package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;
import pageobject.PageSource;

import static framework.PropertyReader.getSBSDomainURL;
import static framework.SoftAssertService.getSoftAssert;

public class WPRocketPluginTest extends BaseTest {

    @Desktop
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Check if WP Rocket notice is present on the page")
    public void checkWPRocketPlugin(String currentSiteName) {
        new PageSource(getSBSDomainURL("home_page", currentSiteName))
                .checkWpRocketNoticeIsPresent();
        getSoftAssert().assertAll();
    }
}
