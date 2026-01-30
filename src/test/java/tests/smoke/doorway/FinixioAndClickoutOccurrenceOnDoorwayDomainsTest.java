package tests.smoke.doorway;

import framework.BaseTest;
import framework.annotations.Backend;
import framework.data_provider.DoorWaySitesProvider;
import framework.utils.UrlHelper;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;

import java.util.List;

import static framework.SoftAssertService.getSoftAssert;
import static framework.utils.TestDataHelper.FINIXIO_CLICKOUT_OCCURRENCE_STRINGS;

public class FinixioAndClickoutOccurrenceOnDoorwayDomainsTest extends BaseTest {

    @Override
    @AfterSuite
    protected void logUnavailableSites() {}

    @Backend
    @Test(dataProviderClass = DoorWaySitesProvider.class, dataProvider = "provideDoorwayDomains")
    public void checkFinixioAndClickoutOccurrenceOnAllPages(String domain) {
        List<String> urls = UrlHelper.getAllPageUrlsFromSiteMap(domain, false);

        urls.forEach(url -> UrlHelper.verifyStringsOccurrenceCount(url, FINIXIO_CLICKOUT_OCCURRENCE_STRINGS));
        getSoftAssert().assertAll();
    }
}
