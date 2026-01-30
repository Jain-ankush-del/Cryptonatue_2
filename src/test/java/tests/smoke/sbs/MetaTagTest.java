package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;
import pageobject.common.CommonThings;

import static framework.PropertyReader.getSBSDomainURL;
import static framework.SoftAssertService.getSoftAssert;

public class MetaTagTest extends BaseTest {

    @Desktop
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Check meta tag on the pages")
    public void checkMetaTag(String currentSite) {
        new CommonThings(getSBSDomainURL("home_page", currentSite))
                .verifyMetaRobots();
        getSoftAssert().assertAll();
    }
}
