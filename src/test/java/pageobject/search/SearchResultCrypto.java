package pageobject.search;

import framework.FE.BasePage;
import framework.FE.elements.Button;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import framework.FE.elements.TextBox;
import org.openqa.selenium.By;

import java.net.URL;
import java.util.Locale;

import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class SearchResultCrypto extends BasePage {

    public SearchResultCrypto(URL url){
        super(url);
    }


    //Cryptonaute Web Locator for search page
    private Label pageTitleLbl = new Label(By.xpath("//div[contains(@class,'page-header')]"));//Same title use for the SBS
    private Label blogList = new Label(By.xpath("//article"));//Same title use for the SBS
    private Label postTitle = new Label(By.xpath("//h3/a"));
    int postSize;  //Same title use for the SBS
    private Label authorName = new Label(By.xpath("//span[@class='m-author-info-name__link']"));
    private Label authorRole = new Label(By.xpath("//span[@class='m-author-info-name__pro-label']"));
    //private Image authorExpertImage = new Image(By.xpath("//span[@class='m-author-info-name__pro-label']/img"));
    private Label postDateAndTime = new Label(By.xpath("//div[@class='m-author-date__published-wrapper']"));

    private String postImagexpathCN = "//article/div[@class='search-result-left']//img";
    private Label postImagesCN = new Label(By.xpath(postImagexpathCN));
    private Label postDescriptionsCN = new Label(By.xpath("//div[@class='search-result-right']//p"));
    private Button socialSharingButton = new Button(By.xpath("//div[@class='social-sharing-button']"));
    private Button postPagination =  new Button(By.xpath("//a[@class='page-numbers']"));
    private Button searchIcon = new Button(By.xpath("//button[contains(@class,'header-search-button')]"));
    private TextBox searchFieldCN = new TextBox( By.xpath("//input[@id='keyword']"));
    private Button searchButton = new Button(By.xpath("//button[contains(normalize-space(), 'Search')]"));
    private Label wrongSearchTitle = new Label(By.xpath("//div[@class='alert alert-text-red-50 bg-red-400']"));



    public SearchResultCrypto doSearchCrypt(String searchcryptoString) {
        info("Do search: " + searchcryptoString);
        searchIcon.click();
        searchButton.click();
        searchFieldCN.waitUntilVisible();
        searchFieldCN.sendKeys(searchcryptoString);
        getSoftAssert().assertEquals(pageTitleLbl.getText().toLowerCase(Locale.ROOT), String.format(getTestData("positive_search_title"), searchcryptoString).toLowerCase(Locale.ROOT));
        info("Page title is: " + pageTitleLbl.getText());
        return this;
    }

    public SearchResultCrypto verifyNumberOfContainers() { //NO change this method asities use for sbs
        postSize = blogList.returnElementsList().size();
        getSoftAssert().assertTrue(postSize > 0);
        info("There are " + blogList.returnElementsList().size() + " containers");
        return this;
    }

    public SearchResultCrypto verifyPostsTitlesCrypt(){
        getSoftAssert().assertEquals(postTitle.returnElementsList().size(), postSize, "Wrong amount of post labels");
        info("There are " + postTitle.returnElementsList().size() + " posts");
        return this;
    }

    public SearchResultCrypto verifyMetaInfoCrypt(){
        info("Verify meta info");
        getSoftAssert().assertEquals(authorName.returnElementsList().size(), postSize, "Wrong amount of authors names");
        info("There are " + authorName.returnElementsList().size() + "author name");
        getSoftAssert().assertEquals(authorRole.returnElementsList().size(), postSize, "Wrong amount of author role");
        info("There are: " + authorRole.returnElementsList().size() + " author role");
        getSoftAssert().assertEquals(postDateAndTime.returnElementsList().size(), postSize, "Wrong amount of authors date and time");
        info("There are: " + postDateAndTime.returnElementsList().size() + " post date and time");
        return this;
    }

    public SearchResultCrypto verifyPostImagesCrypt(){
        getSoftAssert().assertEquals(postImagesCN.returnElementsList().size(), postSize, "Wrong amount of post images");
        info("There are: " + postImagesCN.returnElementsList().size() + " pictures");
        return this;
    }

    public SearchResultCrypto verifyPostDescriptionsCrypt(){
        getSoftAssert().assertEquals(postDescriptionsCN.returnElementsList().size(), postSize, "Wrong amount of post descriptions");
        info("There are: "  + postDescriptionsCN.returnElementsList().size() + " post descriptions");
        getSoftAssert().assertTrue(postDescriptionsCN.areAllElementsTextContains("…"), "Not all of descriptions contain …");
        info("All of descriptions contain symbol '…'");
        return this;
    }

    public SearchResultCrypto verifyWrongSearchResultsCrypt(){
        getSoftAssert().assertEquals(wrongSearchTitle.getText(), getTestData("negative_search_title"), "Wrong search title for negative search");
        info("Not found page text is: " + wrongSearchTitle.getText());
        return this;
    }


    public SearchResultCrypto verifyNumberOfContainersNegative(){ //Same as method used for ssb
        info("Checking are there any posts found by invalid search");
        int amountOfPostContainers = blogList.returnElementsList().size();
        getSoftAssert().assertTrue(amountOfPostContainers == 0, "There are " +
                amountOfPostContainers + " appeared after invalid search");
        return this;
    }

    public SearchResultCrypto verifySocialSharingButtonCrypt() {
        info("Verify social sharing button");
        getSoftAssert().assertTrue(socialSharingButton.isDisplayed(), "Social sharing button is not displayed");
        info("Clicking social sharing button");
        socialSharingButton.click();
        return this;
    }

    public SearchResultCrypto verifyPostPagination() {
        info("Verify post pagination");
        int pagesCount = postPagination.returnElementsList().size();

        getSoftAssert().assertTrue(pagesCount > 0, "Pagination is not displayed");
        info("Total pages found: " + pagesCount);
        postPagination.returnElementsList().get(1).click();
        return this;
    }


}
