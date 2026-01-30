package tests.regression.sbs;

import framework.BaseTest;
import framework.annotations.Desktop;
import pageobject.search.SearchResultsPage;
import org.testng.annotations.Test;

import static constants.PageUrls.BASE_PAGE_SBS;
import static constants.PageUrls.SEARCH_RESULTS_PAGE_SBS;
import static framework.SoftAssertService.getSoftAssert;

public class SearchResultPageTest extends BaseTest {

    @Desktop
    @Test(description = "Positive search result page test")
    public void checkPostsNavigationResultPageSbs() {
        new SearchResultsPage(SEARCH_RESULTS_PAGE_SBS)
                .checkPostsNavigationTitle()
                .checkOlderPostLink()
                .checkNewerPostLinks();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Positive search result page test")
    public void positiveCheckSearchResultPageSbs() {
        new SearchResultsPage(BASE_PAGE_SBS)
                .doSearch("bitcoin")
                .verifyNumberOfContainers()
                .verifyPostsTitles()
                .verifyMetaInfo()
                .verifyPostImages()
                .verifyPostDescriptions()
                .verifyReadMoreButtons();
        getSoftAssert().assertAll();
    }

    @Desktop
    @Test(description = "Negative search result page test")
    public void negativeCheckSearchResultsPageSbs() {
        new SearchResultsPage(BASE_PAGE_SBS)
                .doSearch("dgfbv")
                .verifyWrongSearchResults()
                .verifyNumberOfContainersNegative();
        getSoftAssert().assertAll();
    }
}
