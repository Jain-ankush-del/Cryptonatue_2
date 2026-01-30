package tests.regression.sbs;

import framework.BaseTest;

import java.util.Arrays;
import java.util.List;

public class MultisiteTest extends BaseTest {
    List<String> searchFieldTitle = Arrays.asList("サイト内を検索", "Search SafeBettingSites");
    List<String> youHaveAlreadyVotedText = Arrays.asList("You have already voted.", "すでに投票済みです", "คุณทำการโหวตแล้ว",
            "Bạn đã bình chọn", "Sie haben schon abgestimmt");

//    @DataProvider(parallel = true)
////    public Object[][] multisitesProvider() {
////        List<URL> countriesList = new HomePageDesktop(getPageUrl("base_page"))
////                .getMultisitesList();
////        List<Object[]> countriesListOfSingleArrays = countriesList.stream().map(url ->
////        {
////            Object[] singleCountryArray = new Object[1];
////            singleCountryArray[0] = url;
////            return singleCountryArray;
////        }).collect(Collectors.toList());
////        Object[][] deepCountryArray = new Object[countriesListOfSingleArrays.size()][];
////        for (int i = 0; i < countriesListOfSingleArrays.size(); i++) {
////            deepCountryArray[i] = countriesListOfSingleArrays.get(i);
////        }
////        getOrCreateBrowser().quit();
////        return deepCountryArray;
////    }

//    @Desktop
//    @Test(dataProvider = "multisitesProvider", description = "Multisites check")
//    public void checkMultiSitesSbs(URL url) {
//        MultisitePage multisitePage = new MultisitePage(url);
//        multisitePage
//                .getHeaderComponentDesktop()
//                .isHeaderDisplayed()
//                .isLogoDisplayed()
//                .openCountrySwitcher()
//                .getCountryOptions()
//                .closeCountrySwitcher()
//                .verifySearchButton(searchFieldTitle);
//        multisitePage
//                .getUpperAuthorSectionComponent()
//                .verifyAuthorsPhoto()
//                .verifyExpertItems();
//        if (!getBrowser().getCurrentUrl().contains("/kr/") && !getBrowser().getCurrentUrl().contains("/es/")){
//            multisitePage
//                    .getMultisitesOffer()
//                    .verifyOfferCardContainerMultisites()
//                    .verifyOfferCardLogo()
//                    .verifyOfferCardDate()
//                    .verifyOfferCardKeyFeatures()
//                    .verifyOfferCardScoreMultisites()
//                    .verifyOfferCardStarRating()
//                    .verifyOfferCardCTAButtonMultisites()
//                    .verifyLike()
//                    .verifyTooltip(youHaveAlreadyVotedText);
//        }
//        multisitePage
//                .getBottomAuthorSectionComponent()
//                .checkBottomAuthorContainer()
//                .verifyAuthorsPhoto()
//                .verifyAuthorsLink()
//                .verifyExpertItems();
//        multisitePage
//                .getFooterComponent()
//                .isFooterDisplayed()
//                .checkLogoInFooter()
//                .areFooterLogosDisplayed()
//                .verifyDisclaimerNotes()
//                .verifyFooterLinksIfProd()
//                .verifySocialMediaIcons()
//                .verifySocialMediaLinks();
//        getSoftAssert().assertAll();
//    }

}
