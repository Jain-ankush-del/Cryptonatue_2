package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Backend;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;
import pageobject.common.CommonThings;

import static framework.PropertyReader.getSBSDomainURL;
import static framework.SoftAssertService.getSoftAssert;

public class TFAStatusTest extends BaseTest {

    //15.04.25 May be useful on a later stages. Not in use at the moment
    @Backend
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Verifying 2FA settings")
    public void checkTFAStatus(String currentSite) {
        String requestUrl = getSBSDomainURL("home_page", currentSite) + "wp-json/cl-qa-api/v1/wp2fa-settings?json";
        new CommonThings()
                .verifyTFAPluginSettings(requestUrl);
        getSoftAssert().assertAll();
    }
}
