package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;
import pageobject.common.CommonThings;

import java.util.Objects;

import static framework.PropertyReader.getSBSDomainURL;
import static framework.SoftAssertService.getSoftAssert;

public class ConsoleErrorsTest extends BaseTest {

    @Desktop
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Check console errors")
    public void checkConsoleErrors(String currentSite) {
        new CommonThings(getSBSDomainURL("home_page", currentSite))
                .areConsoleErrorsPresent(
                        Objects.requireNonNull(
                                getSBSDomainURL("home_page", currentSite),
                                String.format("Could not find home page for current site [%s]", currentSite)
                        ).toString()
                );
        getSoftAssert().assertAll();
    }
}
