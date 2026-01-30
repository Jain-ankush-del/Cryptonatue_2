package tests.regression.wette.mobile;

import framework.BaseTest;
import framework.annotations.Mobile;
import org.testng.annotations.Test;
import pageobject.homepage.HomePage;

import static constants.PageTitles.BASE_TITLE_WETTE;
import static constants.PageUrls.BASE_PAGE_WETTE;
import static framework.SoftAssertService.getSoftAssert;

public class HomePageMobileTest extends BaseTest {

    @Mobile
    @Test(description = "Verifying header elements desktop")
    public void checkHeaderElementsWetteMobile() {
        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
                .getHeaderComponentMobile()
                .isLogoDisplayed()
                .verifyMegaMenu()
                .getCountryOptions();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying why trust section desktop")
    public void verifyWhyTrustSectionWetteMobile() {
        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
                .getWhyTrustComponent()
                .verifyWhyTrustTextAndLogo()
                .verifyWhyTrustLink()
                .verifyGuideItems()
                .verifyAdditionalAuthorImages()
                .verifyAdditionalLogos()
                .verifyMottoText()
                .verifyAboutButtonClick();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying explore section desktop")
    public void verifyExploreSectionWetteMobile() {
        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
                .getExploreSectionComponent()
                .verifyExploreSectionTitle()
                .verifyExploreSectionItems()
                .verifyExploreSectionImages()
                .verifyExploreSectionInfoTitle()
                .verifyExploreSectionInfoText()
                .verifyExploreSectionWantLearnPlaceholder()
                .verifyExploreSectionDropdownContainer() ;
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying footer elements desktop")
    public void checkFooterElementsWetteMobile() {
        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
                .getFooterComponent()
                .isFooterDisplayed()
                .checkLogoInFooter()
                .verifySocialMediaIcons()
                .verifySocialMediaLinks()
                .verifyFooterMenuTitleLinks()
                .verifyFooterSubMenuTitleLinks()
                .verifyCopyrightSign()
                .verifyDisclaimerNotes()
                .verifyRecaptcha()
                .areFooterLogosDisplayed()
                .verifyFooterLinksIfProd();
        getSoftAssert().assertAll();
    }

    @Mobile
    @Test(description = "Verifying upper author section mobile")
    public void checkUpperAuthorSectionWetteMobile() {
        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
                .getUpperAuthorSectionComponent()
                .verifyAuthorsPhoto()
                .verifyDate()
                .verifyAuthorsLink()
                .verifyExpertItems()
                .verifyDisclaimer()
                .verifyDisclaimerButton()
                .verifyClickThePhoto();
        getSoftAssert().assertAll();
    }

//    @Mobile
//    @Test(description = "Verifying hero banner desktop")
//    public void checkHeroBannerWetteMobile() {
//        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
//                .getHeroBannerComponent()
//                .verifyHeroBannerTitle()
//                .verifyHeroBannerSubtitle()
//                .verifyHeroBannerImage()
//                .verifyHeroBannerButton();
//        getSoftAssert().assertAll();
//    }

//   @Mobile
//   @Test(description = "Verifying offer card with bonus code desktop")
//    public void verifyOfferCardWithBonusCodeHomePageDesktopWette() {
//        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
//                .getOfferWithBonusCode("22163", "45400")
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
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("data:image/svg+xml", "rgba(62, 62, 62, 1)", "14px")
//                .verifyOfferCardScore("rgba(28, 38, 66, 1)", "16px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardReviewBtn("rgba(0, 0, 0, 1)", "12px")
//                .verifyOfferCardCTAButton("rgba(240, 46, 45, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }

//    @Mobile
//    @Test(description = "Verifying offer card without bonus code desktop")
//    public void verifyOfferCardWithoutBonusCodeHomePageWette() {
//        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
//                .getOfferWithoutBonusCode("22163", "45488")
//                .verifyEmptyCouponCodeLabel("rgba(0, 0, 0, 1)", "10px")
//                .verifyOfferLearnMoreNewView("Weniger Info")
//                .verifyDetailsMetaDataNewView("rgba(64, 64, 64, 1)", "14px")
//                .verifyOfferDepositMethodHeaderNewView()
//                .verifyOfferDepositMethodsNewView()
//                .verifyOfferGalleryHeader("rgba(0, 0, 0, 1)", "14px")
//                .verifyOfferGalleryImages()
//                .verifyOfferCardContainer()
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("data:image/svg+xml", "rgba(62, 62, 62, 1)", "14px")
//                .verifyOfferCardScore("rgba(28, 38, 66, 1)", "16px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(240, 46, 45, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }
//
//    @Mobile
//    @Test(description = "Verifying campaign desktop")
//    public void verifyOfferCardWithLikeHomePage() {
//        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
//                .getOfferWithLikesAndClocks("22163", "73390")
//                .verifyOfferCardDate()
//                .verifyLike()
//                .verifyTooltip()
//                .verifyOfferLearnMoreOldView("Weniger Info")
//                .verifyDetailsHeaderOldView("rgba(0, 0, 0, 1)", "14px")
//                .verifyDetailsMetaDataOldView("rgba(46, 54, 78, 1)", "16px")
//                .verifyOfferCardContainer()
//                .verifyOfferCardLogo()
//                .verifyOfferCardKeyFeatures("data:image/svg+xml", "rgba(62, 62, 62, 1)", "14px")
//                .verifyOfferCardScore("rgba(28, 38, 66, 1)", "16px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(240, 46, 45, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }

//    @Mobile
//    @Test(description = "Verifying campaign desktop")
//    public void verifyCampaignHomePageDesktopWette() {
//        new HomePageDesktop(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
//                .getCampaignComponent()
//                .verifyCampaignContainer("22163")
//                .checkShowMoreOffersButton("5")
//                .verifyTagToBrandRelationship();
//        getSoftAssert().assertAll();
//    }
//

}
