package tests.regression.wette;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.search.SearchResultsPage;

import static constants.PageUrls.SEARCH_RESULTS_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class SearchResultPageTest extends BaseTest {

    @Desktop
    @Test(description = "Positive search result page test")
    public void checkPostsNavigationResultPageWette() {
        new SearchResultsPage(SEARCH_RESULTS_PAGE_SBS)
                .checkPostsNavigationTitle()
                .checkOlderPostLink()
                .checkNewerPostLinks();
        getSoftAssert().assertAll();
    }

//    @Desktop
//    @Test(description = "Positive search result page test")
//    public void positiveCheckSearchResultPageWette() {
//        new SearchResultsPage(getPageUrl("base_wette_page"))
//                .doSearch("bitcoin")
//                .verifyNumberOfContainers()
//                .verifyPostsTitles()
//                .verifyMetaInfo()
//                .verifyPostImages()
//                .verifyPostDescriptions()
//                .verifyReadMoreButtons();
//        getSoftAssert().assertAll();
//    }
//
//    @Desktop
//    @Test(description = "Negative search result page test")
//    public void negativeCheckSearchResultsPageWette() {
//        new SearchResultsPage(getPageUrl("base_wette_page"))
//                .doSearch("dgfbv")
//                .verifyWrongSearchResults()
//                .verifyNumberOfContainersNegative();
//        getSoftAssert().assertAll();
//    }
}
