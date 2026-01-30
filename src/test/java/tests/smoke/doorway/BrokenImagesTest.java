package tests.smoke.doorway;

import framework.BaseTest;
import framework.FE.BasePage;
import framework.annotations.Desktop;
import framework.data_provider.DoorWaySitesProvider;
import framework.utils.UrlHelper;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;

import java.util.List;

import static framework.SoftAssertService.getSoftAssert;

public class BrokenImagesTest extends BaseTest {

    @Override
    @AfterSuite
    protected void logUnavailableSites() {
    }

    @Desktop
    @Test(description = "[Door way] Looking for broken images",
            dataProviderClass = DoorWaySitesProvider.class, dataProvider = "provideDoorwayDomains")
    public void checkBrokenImagesOnDoorwaySites(String domain) {
        List<String> urls = UrlHelper.getAllPageUrlsFromSiteMap(domain, false);
        new BasePage().verifyImageLinks(urls);

        getSoftAssert().assertAll();
    }
}
