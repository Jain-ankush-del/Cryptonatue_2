package tests.smoke.stpl;

import framework.BaseTest;
import framework.annotations.Backend;
import framework.utils.UrlHelper;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static constants.PageUrls.STAGING_AUTH;
import static framework.SoftAssertService.getSoftAssert;
import static framework.utils.TestDataHelper.SBS_OCCURRENCE_STRINGS;

public class SbsOccurrenceOnSTPLTest extends BaseTest {

    @Override
    @AfterSuite
    protected void logUnavailableSites() {}

    @Backend
    @Test(description = "[STPL] Looking for 'SBS' occurrence in source code on all pages of STPL")
    public void checkSbsOccurrenceOnAllPagesOfSTPL() {
        List<String> initialUrls = UrlHelper.getAllPageUrlsFromSiteMap("stpl", true);
        List<String> urlsWithAuthorization = new ArrayList<>();

        initialUrls.forEach(url -> urlsWithAuthorization.add(
                url.replace("https://", "https://" + STAGING_AUTH)));

        urlsWithAuthorization.forEach(url -> UrlHelper.verifyStringsOccurrenceCount(url, SBS_OCCURRENCE_STRINGS));
        getSoftAssert().assertAll();
    }
}
