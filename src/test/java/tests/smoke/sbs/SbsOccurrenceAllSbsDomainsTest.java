package tests.smoke.sbs;

import framework.BaseTest;
import framework.annotations.Backend;
import framework.data_provider.SitesProvider;
import framework.utils.UrlHelper;
import org.testng.annotations.Test;

import java.util.List;

import static framework.SoftAssertService.getSoftAssert;
import static framework.utils.TestDataHelper.SBS_OCCURRENCE_STRINGS;

public class SbsOccurrenceAllSbsDomainsTest extends BaseTest {

    @Backend
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideSbsDomains", description = "ALL")
    public void checkSbsOccurrenceOnAllPagesOfSBS(String domain) {
        List<String> urls = UrlHelper.getAllPageUrlsFromSiteMap(domain, true);

        urls.forEach(url -> UrlHelper.verifyStringsOccurrenceCount(url, SBS_OCCURRENCE_STRINGS));
        getSoftAssert().assertAll();
    }
}
