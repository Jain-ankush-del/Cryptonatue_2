package tests.regression.wette;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.homepage.HomePage;

import static constants.PageTitles.BASE_TITLE_WETTE;
import static constants.PageUrls.BASE_PAGE_WETTE;
import static framework.SoftAssertService.getSoftAssert;

public class HomePageTest extends BaseTest {

    @Desktop
    @Test(description = "Verifying header elements desktop")
    public void checkHeaderElementsDesktopWette() {
        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
                .getHeaderComponentDesktop()
                .isLogoDisplayed()
                .verifyMegaMenu()
                .verifySubMenuItems()
                .getCountryOptions()
                .selectMultiSite();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying why trust section desktop")
    public void verifyWhyTrustSectionDesktopWette() {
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

    @Desktop
    @Test(description = "Verifying explore section desktop")
    public void verifyExploreSectionDesktopWette() {
        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
                .getExploreSectionComponent()
                .verifyExploreSectionTitle()
                .verifyExploreSectionItems()
                .verifyExploreSectionImages()
                .verifyExploreSectionInfoTitle()
                .verifyExploreSectionInfoText()
                .verifyExploreSectionWantLearnPlaceholder()
                .verifyExploreSectionDropdownContainer()
                .verifyExploreSectionDropdownItems();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Verifying footer elements desktop")
    public void checkFooterElementsWette() {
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

//    @Desktop
//    @Test(description = "Verifying latest betting news desktop")
//    public void verifyLatestBettingNewsDesktopWette() {
//        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
//                .getLatestBettingNewsComponent()
//                .verifyLatestBettingNewsContainer()
//                .verifyLatestBettingNewsTitles()
//                .verifyAllLatestBettingNewsAuthorNames()
//                .verifyLatestNewsSectionAuthorsAvatars()
//                .verifyLatestNewsTimeStamp()
//                .verifyLatestNewsTimeStampIcons()
//                .verifyLatestNewsArticleTitles()
//                .verifyBettingGuidesArticleTitles()
//                .verifyLatestNewsMoreBtn("Mehr Wettangebote");
//        getSoftAssert().assertAll();
//    }

    @Desktop
    @Test(description = "Verifying upper author section desktop")
    public void checkUpperAuthorSectionWette() {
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

    // -->
//    @Desktop
//    @Test(description = "Verifying hero banner desktop")
//    public void checkHeroBannerWette() {
//        new HomePage(BASE_PAGE_WETTE, BASE_TITLE_WETTE)
//                .getHeroBannerComponent()
//                .verifyHeroBannerImage()
//                .verifyHeroBannerTitle()
//                .verifyHeroBannerSubtitle()
//                .verifyHeroBannerButton();
//        getSoftAssert().assertAll();
//    }

//    @Desktop
//    @Test(description = "Verifying offer card with bonus code desktop")
//    public void verifyOfferCardWithBonusCodeHomePageWette() {
//        new HomePage(getPageUrl("base_wette_page"), BASE_TITLE_WETTE)
//                .getOfferWithBonusCode("22163", "45400")
//                .verifyOfferCardBonusCode("rgb(255, 230, 163)", "10px")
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
//                .verifyOfferCardScore("rgba(6, 6, 6, 1)", "22px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardReviewBtn("rgba(0, 0, 0, 1)", "12px")
//                .verifyOfferCardCTAButton("rgba(210, 15, 15, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying offer card without bonus code desktop")
//    public void verifyOfferCardWithoutBonusCodeHomePageWette() {
//        new HomePage(getPageUrl("base_wette_page"), BASE_TITLE_WETTE)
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
//                .verifyOfferCardScore("rgba(6, 6, 6, 1)", "22px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(210, 15, 15, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Verifying campaign desktop")
//    public void verifyOfferCardWithLikeHomePage() {
//        new HomePage(getPageUrl("base_wette_page"), BASE_TITLE_WETTE)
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
//                .verifyOfferCardScore("rgba(6, 6, 6, 1)", "22px")
//                .verifyOfferCardStarRating()
//                .verifyOfferCardCTAButton("rgba(210, 15, 15, 1)", "BONUS ERHALTEN",
//                        "rgba(255, 255, 255, 1)", "15px");
//        getSoftAssert().assertAll();
//    }

//    @Desktop
//    @Test(description = "Verifying campaign desktop")
//    public void verifyCampaignHomePageWette() {
//        new HomePage(getPageUrl("base_wette_page"), BASE_TITLE_WETTE)
//                .getCampaignComponent()
//                .verifyCampaignContainer("22163")
//                .checkShowMoreOffersButton("10")
//                .verifyTagToBrandRelationship();
//        getSoftAssert().assertAll();
//    }


}
