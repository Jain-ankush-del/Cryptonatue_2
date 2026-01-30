package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;
import pageobject.common.CommonThings;

import static framework.PropertyReader.getSBSDomainURL;
import static framework.SoftAssertService.getSoftAssert;

public class RobotTxtTest extends BaseTest {

    @Desktop
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Check Robot txt file")
    public void checkRobotsTxtFile(String currentSiteName) {
        new CommonThings(getSBSDomainURL("robots_txt_page", currentSiteName))
                .verifyRobotsTxtFile(currentSiteName);
        getSoftAssert().assertAll();
    }
}
