package framework.FE;

import framework.FE.elements.Label;
import components.BottomAuthorSectionComponent;
import components.MultisitesBlockComponent;
import components.UpperAuthorSectionComponent;
import components.footer_component.FooterComponent;
import components.header_component.HeaderComponentDesktop;
import components.header_component.HeaderComponentMobile;
import components.widgets.RecentPostWidget;
import framework.utils.LinkHelper;
import org.openqa.selenium.By;

import java.net.URL;
import java.util.List;
import java.util.Set;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class BasePage {

    private Label heading;

    protected String title;
    public static Boolean isMobile;

    public BasePage(URL url, String title) {
        this(url);
        verifyCorrectPageOpened(url, title);
    }

    public BasePage(URL url) {
        getOrCreateBrowser().to(url);
    }

    public BasePage(String url) {
        getOrCreateBrowser().to(url);
    }

    public BasePage(String urlPrefix, URL url) {
        getOrCreateBrowser().to(urlPrefix + url);
    }

    public BasePage() {
    }

    public HeaderComponentDesktop getHeaderComponentDesktop() {
        return new HeaderComponentDesktop();
    }

    public HeaderComponentMobile getHeaderComponentMobile() {
        return new HeaderComponentMobile();
    }

    public FooterComponent getFooterComponent() {
        return new FooterComponent();
    }

    public UpperAuthorSectionComponent getUpperAuthorSectionComponent() {
        return new UpperAuthorSectionComponent();
    }

    public BottomAuthorSectionComponent getBottomAuthorSectionComponent() {
        return new BottomAuthorSectionComponent();
    }

    public MultisitesBlockComponent getMultiSitesComponent() {
        return new MultisitesBlockComponent();
    }

    public RecentPostWidget getRecentPostWidget() {
        return new RecentPostWidget();
    }

    public void verifyPageLinks() {
        new LinkHelper().verifyBrokenLinks("Link", "//a", "href");
    }

    public void verifyMegaMenuLinks() {
        new LinkHelper().verifyBrokenLinks("Link", "//header//a[@href]", "href");
    }

    public void verifyFooterLinks() {
        new LinkHelper().verifyBrokenLinks("Link", "//footer//a[@href]", "href");
    }

    public void verifyCTALinks(List<String> urls) {
        List<String> limitedUrls = LinkHelper.getMax10Links(urls);

        limitedUrls.forEach(pageUrl -> {
            Set<String> uniqueLinks;

            uniqueLinks = LinkHelper.getUniqueLinksFromPage(pageUrl, "//a[contains(@href, '/visit/')]", "href");
            info("Number of unique CTA links: " + uniqueLinks.size() + " Page url: " + pageUrl);
            LinkHelper.verifyBrokenLinksLightParallel(uniqueLinks, pageUrl);
        });
    }

    public void verifyImageLinks() {
        new LinkHelper().verifyBrokenLinks("Image", "//img", "src");
    }

    public void verifyImageLinks(List<String> urls) {
        List<String> limitedUrls = LinkHelper.getMax10Links(urls);

        limitedUrls.forEach(pageUrl -> {
            Set<String> uniqueLinks;

            uniqueLinks = LinkHelper.getUniqueLinksFromPage(pageUrl, "//img", "src");
            info("Number of unique image links: " + uniqueLinks.size() + " Page url: " + pageUrl);
            LinkHelper.verifyBrokenLinksLightParallel(uniqueLinks, pageUrl);
        });
    }

    public void verifyCorrectPageOpened(URL url, String title) {
        initHeading();
        getSoftAssert().assertEquals(heading.getText(), title, "Wrong page was opened by url " + url);
    }

    public void verifyPageOpened(URL url) {
        initHeading();
        getSoftAssert().assertTrue(heading.isPresent(), "Page was not opened by URL " + url);
    }

    private void initHeading() {
        heading = new Label(By.xpath("//h1"));
        heading.waitUntilVisible();
    }
}
