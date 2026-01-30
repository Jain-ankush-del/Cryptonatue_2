package tests.Cryptonaute;

import framework.BaseTest;
import framework.annotations.Desktop;
import org.testng.annotations.Test;
import pageobject.search.SearchResultsPage;

import static constants.PageUrls.BASE_PAGE_CN;
import static framework.SoftAssertService.getSoftAssert;

public class SearchResultPageTest extends BaseTest {
    @Desktop
    @Test(description = "Positive search result page test - Cryptonaute")
    public void positiveCheckSearchResultPageCrypto() {

        new SearchResultsPage(BASE_PAGE_CN)
                .doSearchCrypt("crypto")
                .verifyNumberOfContainers()
                .verifyPostsTitlesCrypt()
                .verifyMetaInfoCrypt()
                .verifyPostImagesCrypt()
                .verifyPostDescriptionsCrypt()
                .verifySocialSharingButtonCrypt()
                .verifyPostPagination();

        getSoftAssert().assertAll();
    }


    @Desktop
    @Test(description = "Negative search result page test - Cryptonaute")
    public void negativeCheckSearchResultsPageCrypto() throws InterruptedException {

        new SearchResultsPage(BASE_PAGE_CN)
                .doSearchCrypt("abcdxyz123")
                .verifyWrongSearchResultsCrypt()
                .verifyNumberOfContainersNegative();

        getSoftAssert().assertAll();
    }
}
