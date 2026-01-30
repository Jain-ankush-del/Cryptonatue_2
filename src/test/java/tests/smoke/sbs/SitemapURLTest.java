package tests.smoke.sbs;

import framework.BaseTest;
import framework.FE.BasePage;
import framework.annotations.Desktop;
import framework.data_provider.SitesProvider;
import org.testng.annotations.Test;

import java.net.URL;

import static framework.PropertyReader.getSBSDomainURL;
import static framework.SoftAssertService.getSoftAssert;
import static pageobject.common.CommonThings.HOME_PAGE_PROPERTY;

public class SitemapURLTest extends BaseTest {

    @Desktop
    @Test(dataProviderClass = SitesProvider.class, dataProvider = "provideAvailableDomains",
            description = "Check Sitemap Url availability")
    public void checkSitemapUrl(String currentSiteName) {
        URL sitemapUrl = getSBSDomainURL(HOME_PAGE_PROPERTY, currentSiteName, "sitemap_index.xml");
        BasePage sitemapPage = new BasePage(sitemapUrl);
        sitemapPage.verifyPageOpened(sitemapUrl);
        getSoftAssert().assertAll();
    }
}
