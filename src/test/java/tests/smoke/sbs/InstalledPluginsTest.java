package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Backend;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;
import pageobject.common.CommonThings;

import static framework.SoftAssertService.getSoftAssert;

public class InstalledPluginsTest extends BaseTest {

    @Backend
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Check amount of installed plugins")
    public void checkInstalledPluginsCount(String currentSiteName) {
        new CommonThings()
                .verifyPluginsCount(currentSiteName);
        getSoftAssert().assertAll();
    }
}
