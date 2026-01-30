package tests.regression.wette;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.review_page.ReviewPage;

import static constants.PageTitles.REVIEW_TITLE_WETTE;
import static constants.PageUrls.REVIEW_PAGE_WETTE;
import static framework.SoftAssertService.getSoftAssert;

public class ReviewPageTest extends BaseTest {

//    @Desktop
//    @Test(description = "Check header on a Review page wette")
//    public void checkHeaderReviewPageWette(){
//        new ReviewPage(REVIEW_PAGE_WETTE, REVIEW_PAGE_TITLE_WETTE)
//                .getHeaderComponentDesktop()
//                .isHeaderDisplayed()
//                .isLogoDisplayed()
//                .openCountrySwitcher()
//                .getCountryOptions()
//                .closeCountrySwitcher()
//                .verifySearchButton("Wette.De");
//        getSoftAssert().assertAll();
//    }

//    @Desktop
//    @Test(description = "Check footer on a Review page wette")
//    public void checkFooterReviewPageWette(){
//        new ReviewPage(REVIEW_PAGE_WETTE, REVIEW_PAGE_TITLE_WETTE)
//                .getFooterComponent()
//                .isFooterDisplayed()
//                .checkLogoInFooter()
//                .areFooterLogosDisplayed()
//                .verifyCopyrightSign()
//                .verifyDisclaimerNotes()
//                .verifyFooterLinksIfProd()
//                .verifyFooterMenuTitleLinks()
//                .verifyFooterSubMenuTitleLinks()
//                .verifyRecaptcha()
//                .verifySocialMediaIcons()
//                .verifySocialMediaLinks();
//        getSoftAssert().assertAll();
//    }

    @Desktop
    @Test(description = "Check top navigation bar on a Review page")
    public void checkTopNavigationElementsReviewPageWette(){
        new ReviewPage(REVIEW_PAGE_WETTE, REVIEW_TITLE_WETTE)
                .checkTopNavigationAnchors();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Check offer card on a Review page")
    public void checkOfferCardReviewPageWette(){
        new ReviewPage(REVIEW_PAGE_WETTE, REVIEW_TITLE_WETTE)
                .checkOfferInBanner();
        getSoftAssert().assertAll();
    }
}
