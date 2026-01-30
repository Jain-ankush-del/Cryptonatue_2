package tests.regression.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.post_page.PostPage;

import static constants.PageTitles.POST_TITLE;
import static constants.PageUrls.POST_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class PostPageTest extends BaseTest {

    @Desktop
    @Test(description = "Check header on a Post page")
    public void checkHeaderPostPageSbs() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .getHeaderComponentDesktop()
                .isHeaderDisplayed()
                .isLogoDisplayed()
//                .openCountrySwitcher()
//                .getCountryOptions()
//                .closeCountrySwitcher()
                .verifySearchButton("Search SafeBettingSites");
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying upper author section on a Post page")
    public void checkUpperAuthorSectionPostPageSbs() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .getUpperAuthorSectionComponent()
                .verifyAuthorsPhoto()
                .verifyExpertItems()
                .verifyDate();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying disclosure on a Post page")
    public void checkDisclosurePostPageSbs() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .checkDisclosureBtnContainer()
                .checkDisclosureTextAndIcon()
                .checkDisclosureButtonToolTipDesktop();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying bottom section on a Post page")
    public void checkBottomSectionSbs() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .getBottomAuthorSectionComponent()
                .checkBottomAuthorContainer()
                .verifyAuthorsPhoto()
                .verifyAuthorsLink()
                .verifyExpertItems();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying footer on a Post page")
    public void checkFooterSbs() {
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

    @Desktop
    @Test(description = "Verifying news chart on a Post page")
    public void checkTheDiagramSbs() {
        new PostPage(POST_PAGE_SBS, POST_TITLE)
                .verifyNewsDiagram();
        getSoftAssert().assertAll();
    }
}
