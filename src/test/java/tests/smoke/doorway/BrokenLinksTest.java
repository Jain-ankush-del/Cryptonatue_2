package tests.smoke.doorway;

import framework.BaseTest;
import framework.FE.BasePage;
import framework.annotations.Desktop;
import framework.data_provider.DoorWaySitesProvider;
import framework.utils.UrlHelper;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;

import java.util.List;

import static framework.PropertyReader.getDoorwayDomainURL;
import static framework.SoftAssertService.getSoftAssert;
import static pageobject.common.CommonThings.HOME_PAGE_PROPERTY;

public class BrokenLinksTest extends BaseTest {

    @Override
    @AfterSuite
    protected void logUnavailableSites() {
    }

    @Desktop
    @Test(description = "[Door way] Looking for broken links in Mega menu and Footer",
            dataProviderClass = DoorWaySitesProvider.class, dataProvider = "provideDoorwayDomains")
    public void checkBrokenLinksInMegaMenuAndFooter(String domain) {
        BasePage homePage = new BasePage(getDoorwayDomainURL(HOME_PAGE_PROPERTY, domain));
        homePage.verifyMegaMenuLinks();
        homePage.verifyFooterLinks();

        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "[Door way] Looking for broken links on CTA buttons",
            dataProviderClass = DoorWaySitesProvider.class, dataProvider = "provideDoorwayDomains")
    public void checkBrokenCTALinks(String domain) {
        List<String> urls = UrlHelper.getAllPageUrlsFromSiteMap(domain, false);
        new BasePage().verifyCTALinks(urls);

        getSoftAssert().assertAll();
    }
}
