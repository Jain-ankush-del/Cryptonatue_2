package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Backend;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;
import pageobject.common.CommonThings;

import static framework.SoftAssertService.getSoftAssert;

public class ImagifyPluginSettingsTest extends BaseTest {

    @Backend
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Check Imagify plugin settings")
    public void checkImagifyPluginSettings(String currentSiteName) {
        new CommonThings()
                .verifyImagifyPluginSettings(currentSiteName);
        getSoftAssert().assertAll();
    }
}
