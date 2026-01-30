package tests.regression.wette;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.default_page.DefaultPage;

import static constants.PageTitles.DEFAULT_TITLE_WETTE;
import static constants.PageUrls.DEFAULT_PAGE_WETTE;
import static framework.SoftAssertService.getSoftAssert;

public class DefaultPageTest extends BaseTest {

    @Desktop
    @Test(description = "Check header on a Default page")
    public void checkHeaderDefaultPageWette() {
        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
                .getHeaderComponentDesktop()
                .isHeaderDisplayed()
                .isLogoDisplayed()
                .openCountrySwitcher()
                .getCountryOptions()
                .closeCountrySwitcher();
//                .verifySearchButton("Wette.De");
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying recent post widget on a Default page")
    public void checkRecentPostWidgetWette() {
        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
                .getRecentPostWidget()
                .checkIfRecentPostWidgetDisplayed()
                .checkRecentPostWidgetTitle()
                .checkRecentPostsContainer()
                .checkIfRecentPostsAreDisplayed()
                .checkRecentPostsElementsAreDisplayed()
                .checkRecentPostsElementsAmount();
        getSoftAssert().assertAll();
    }

    //  @Desktop
//  @Test(description = "Verifying offer card with bonus code desktop")
//    public void verifyOfferCardWithBonusCodeDefaultPageDesktopWette() {
//        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
//                .getOfferWithBonusCode("22163", "72862")
//                .verifyOfferCardBonusCodeText()
//                .verifyCopiedLabel("KOPIERT")
//                .verifyCopiedBonusCode()
//                .verifyOfferLearnMoreNewView("Weniger Info")
//                .verifyDetailsMetaDataNewView("rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferDepositMethodHeaderNewView()
//                .verifyOfferDepositMethodsNewView()
//                .verifyOfferGalleryHeader("rgba(0, 0, 0, 1)", "14px")
//                .verifyOfferGalleryImages()
//                .verifyOfferCardContainer()
//                .verifyOfferCardTitle("rgba(0, 0, 0, 1)", "18px")
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("data:image/svg+xml", "rgba(62, 62, 62, 1)", "14px")
//                .verifyOfferCardScore("rgba(6, 6, 6, 1)", "14px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(210, 15, 15, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying offer card without bonus code desktop")
//    public void verifyOfferCardWithoutBonusCodeDefaultPageDesktopWette() {
//        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
//                .getOfferWithoutBonusCode("22163", "45488")
//                .verifyEmptyCouponCodeLabel("rgba(0, 0, 0, 1)", "10px")
//                .verifyOfferLearnMoreNewView("Weniger Info")
//                .verifyDetailsMetaDataNewView("rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferDepositMethodHeaderNewView()
//                .verifyOfferDepositMethodsNewView()
//                .verifyOfferGalleryHeader("rgba(0, 0, 0, 1)", "14px")
//                .verifyOfferGalleryImages()
//                .verifyOfferCardContainer()
//                .verifyOfferCardTitle("rgba(0, 0, 0, 1)", "18px")
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("data:image/svg+xml", "rgba(62, 62, 62, 1)", "14px")
//                .verifyOfferCardScore("rgba(6, 6, 6, 1)", "14px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(210, 15, 15, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying campaign desktop")
//    public void verifyOfferCardWithLikeDefaultPage() {
//        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
//                .getOfferWithLikesAndClocks("22163", "73390")
//                .verifyOfferCardDate()
//                .verifyLike()
//                .verifyTooltip()
//                .verifyOfferLearnMoreOldView("Weniger Info")
//                .verifyDetailsHeaderOldView("rgba(0, 0, 0, 1)", "14px")
//                .verifyDetailsMetaDataOldView("rgba(46, 54, 78, 1)", "16px")
//                .verifyOfferCardContainer()
//                .verifyOfferCardTitle("rgba(0, 0, 0, 1)", "18px")
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("data:image/svg+xml", "rgba(62, 62, 62, 1)", "14px")
//                .verifyOfferCardScore("rgba(6, 6, 6, 1)", "14px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(210, 15, 15, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying campaign desktop")
//    public void verifyCampaignDefaultPageDesktopWette() {
//        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
//                .getCampaignComponent()
//                .verifyCampaignContainer("22163")
//                .checkShowMoreOffersButton("10")
//                .verifyTagToBrandRelationship();
//        getSoftAssert().assertAll();
//    }

    @Desktop
    @Test(description = "Verifying upper author section wette desktop on a Default page")
    public void checkUpperAuthorSectionWette() {
        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
                .getUpperAuthorSectionComponent()
                .verifyAuthorsPhoto()
                .verifyExpertItems()
                .verifyDate();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying bottom section wette desktop on a Default page")
    public void checkBottomSectionWette() {
        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
                .getBottomAuthorSectionComponent()
                .checkBottomAuthorContainer()
                .verifyAuthorsPhoto()
                .verifyAuthorsLink()
                .verifyExpertItems();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying footer on a Default page")
    public void checkFooterWette() {
        new DefaultPage(DEFAULT_PAGE_WETTE, DEFAULT_TITLE_WETTE)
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
}
