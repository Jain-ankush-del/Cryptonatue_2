package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Backend;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;
import pageobject.common.CommonThings;

import static framework.SoftAssertService.getSoftAssert;

public class PluginsActivityTest extends BaseTest {

    @Backend
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Check plugins activity")
    public void checkPluginsActivity(String currentSite) {
        new CommonThings()
                .verifyInstalledPluginsActivity(currentSite);
        getSoftAssert().assertAll();
    }
}
