package tests.regression.wette.mobile;

import framework.BaseTest;
import framework.annotations.Mobile;
import org.testng.annotations.Test;
import pageobject.review_page.ReviewPage;

import static constants.PageTitles.REVIEW_TITLE_WETTE;
import static constants.PageUrls.REVIEW_PAGE_WETTE;
import static framework.SoftAssertService.getSoftAssert;

public class ReviewPageMobileTest extends BaseTest {

    @Mobile
    @Test(description = "Check header on a Review page")
    public void checkHeaderWetteMobile(){
        new ReviewPage(REVIEW_PAGE_WETTE, REVIEW_TITLE_WETTE)
                .getHeaderComponentMobile()
                .isLogoDisplayed()
                .verifyMegaMenu()
                .getCountryOptions();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Check footer on a Review page")
    public void checkFooterWetteMobile(){
        new ReviewPage(REVIEW_PAGE_WETTE, REVIEW_TITLE_WETTE)
                .getFooterComponent()
                .isFooterDisplayed()
                .checkLogoInFooter()
                .areFooterLogosDisplayed()
                .verifyCopyrightSign()
                .verifyDisclaimerNotes()
                .verifyFooterLinksIfProd()
                .verifyFooterMenuTitleLinks()
                .verifyFooterSubMenuTitleLinks()
                .verifyRecaptcha()
                .verifySocialMediaIcons()
                .verifySocialMediaLinks();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Check top navigation bar on a Review page")
    public void checkTopNavigationElementsWetteMobile(){
        new ReviewPage(REVIEW_PAGE_WETTE, REVIEW_TITLE_WETTE)
                .checkTopNavigationAnchors();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Check offer card on a Review page")
    public void checkOfferCardWetteMobile(){
        new ReviewPage(REVIEW_PAGE_WETTE, REVIEW_TITLE_WETTE)
                .checkOfferInBanner();
        getSoftAssert().assertAll();
    }
}
