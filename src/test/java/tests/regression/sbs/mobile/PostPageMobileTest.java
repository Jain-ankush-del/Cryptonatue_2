package tests.regression.sbs.mobile;

import framework.BaseTest;
import framework.annotations.Mobile;
import org.testng.annotations.Test;
import pageobject.post_page.PostPage;

import static constants.PageTitles.POST_TITLE;
import static constants.PageUrls.POST_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class PostPageMobileTest extends BaseTest {

    @Mobile
    @Test(description = "Check header on a Post page")
    public void checkHeaderPostPageSbsMobile() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .getHeaderComponentMobile()
                .isLogoDisplayed()
                .verifySearchButton("Search SafeBettingSites")
                .verifyMegaMenu()
                .getCountryOptions();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying upper author section on a Post page")
    public void checkUpperAuthorSectionPostPageSbsMobile() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .getUpperAuthorSectionComponent()
                .verifyAuthorsPhoto()
                .verifyExpertItems()
                .verifyDate();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying disclosure on a Post page")
    public void checkDisclosurePostPageSbsMobile() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .checkDisclosureBtnContainer()
                .checkDisclosureTextAndIcon();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying bottom section on a Post page")
    public void checkBottomSectionSbsMobile() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .getBottomAuthorSectionComponent()
                .checkBottomAuthorContainer()
                .verifyAuthorsPhoto()
                .verifyAuthorsLink()
                .verifyExpertItems();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying footer on a Post page")
    public void checkFooterSbsMobile() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .getFooterComponent()
                .isFooterDisplayed()
                .checkLogoInFooter()
                .areFooterLogosDisplayed()
                .verifyCopyrightSign()
                .verifyDisclaimerNotes()
                .verifyFooterMenuTitleLinks()
                .verifyFooterSubMenuTitleLinks()
                .verifyRecaptcha()
                .verifySocialMediaIcons()
                .verifySocialMediaLinks();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying news diagram on a Post page")
    public void checkTheDiagramSbsMobile() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .verifyNewsDiagram();
        getSoftAssert().assertAll();
    }
}
