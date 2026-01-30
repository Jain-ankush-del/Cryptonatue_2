package pageobject.search;

import framework.FE.BasePage;
import framework.FE.elements.Button;
import framework.FE.elements.Label;
import framework.FE.elements.TextBox;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.net.URL;
import java.util.Locale;

import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;


public class SearchResultsPage extends BasePage {

    public SearchResultsPage(URL url){
        super(url);
    }
    private Label pageTitleLbl = new Label(By.xpath("//div[contains(@class,'page-header')]"));
    private Label blogList = new Label(By.xpath("//article"));
    private Label postLabels = new Label(By.xpath("//h2/a"));

    int postSize;
    private Label metaInfo = new Label(By.xpath("//p[@class='post-meta']"));

    private String editIconXpath = "//span[contains(@class, 'post-info-author')]/img[contains(@class, 'post-info-icon')]";
    private Label editIcon = new Label(By.xpath(editIconXpath));
    private Label authorsName = new Label(By.xpath(editIconXpath + "/following-sibling::span"));

    private String dateImgXpath = "//span[contains(@class, 'post-info-date')]/img";
    private Label dateIcon = new Label(By.xpath(dateImgXpath));
    private Label date = new Label(By.xpath(dateImgXpath + "/following-sibling::time"));

    private String commentsImgXpath = "//span[contains(@class, 'post-info-comments')]/img";
    private Label commentsImg = new Label(By.xpath(commentsImgXpath));
    private Label commentsAmount = new Label(By.xpath(commentsImgXpath + "/following-sibling::a"));

    private String postImageXpath = "//article/div[@class='row']//img";
    private Label postImage = new Label(By.xpath(postImageXpath));
    private Label postDescription = new Label(By.xpath("//div[@class='entry-summary']"));

    private Button postReadMoreBtn = new Button(By.xpath("//a[@class='read-more-button']"));

    private Label wrongSearchLabel = new Label(By.xpath("//div[@class='alert alert-warning']"));

    private Button searchInputBtn = new Button(By.xpath("//div[@class='site_search__btn']"));
    private TextBox searchField = new TextBox(By.xpath("//input[contains(@placeholder, '300+')]"));
    private Label postNavigationLabel = new Label(By.xpath("//h2[contains(@class, 'screen-reader-text')]"));
    private Label olderPostsLink = new Label(By.xpath("//div[@class='nav-previous']/a"));
    private Label newerPostsLink = new Label(By.xpath("//div[@class='nav-next']/a"));


    //Cryptonaute Web Locator for search page
    private Label postTitle = new Label(By.xpath("//h3/a"));
    private Label authorName = new Label(By.xpath("//span[@class='m-author-info-name__link']"));
    private Label authorRole = new Label(By.xpath("//span[@class='m-author-info-name__pro-label']"));
    private Label postDateAndTime = new Label(By.xpath("//div[@class='m-author-date__published-wrapper']"));

    private String postImagexpathCN = "//article/div[@class='search-result-left']//img";
    private Label postImagesCN = new Label(By.xpath(postImagexpathCN));
    private Label postDescriptionsCN = new Label(By.xpath("//div[@class='search-result-right']/p"));
    private Button socialSharingButton = new Button(By.xpath("//div[@class='social-sharing-button']"));
    private Button postPagination =  new Button(By.xpath("//a[@class='page-numbers']"));
    private Button searchIcon = new Button(By.xpath("//button[contains(@class,'header-search-button')]"));
    private TextBox searchFieldCN = new TextBox( By.xpath("//input[@id='keyword']"));
    private Button searchButton = new Button(By.xpath("//button[contains(normalize-space(), 'Search')]"));
    private Label wrongSearchTitle = new Label(By.xpath("//div[@class='alert alert-text-red-50 bg-red-400']"));

    public SearchResultsPage checkPostsNavigationTitle(){
        info("Check if posts navigation title is displayed");
        getSoftAssert().assertTrue(postNavigationLabel.isDisplayed(), "Posts navigation label isn't displayed");
        info("Check post navigation title text");
        getSoftAssert().assertEquals(postNavigationLabel.getText(), getTestData("post_navigation_title_text"), "Wrong Post navigation title text");
        info("Check posts navigation title pseudo element color");
        String actualTitlePseudoElementColor = postNavigationLabel.getPseudoElementCssValue("::after", "background");
        getSoftAssert().assertTrue(actualTitlePseudoElementColor.contains(getTestData("post_nav_title_pseudo_element_color")),
                "Wrong post navigation title pseudoElement color, expected" + getTestData("post_nav_title_pseudo_element_color") +
                "but found - " + actualTitlePseudoElementColor);
        return this;
    }

    public SearchResultsPage checkOlderPostLink(){
        info("Check if older post link is displayed");
        getSoftAssert().assertTrue(olderPostsLink.isDisplayed(), "Older posts link isn't displayed");
        info("Check older posts link color");
        getSoftAssert().assertEquals(olderPostsLink.getCSSValue("color"), getTestData("older_posts_link_color"),
                "Wrong older posts link color, expected " + getTestData("older_posts_link_color")
                        + ", but found - " + olderPostsLink.getCSSValue("color"));
        info("Clicking 'Older posts' button");
        olderPostsLink.click();
        getSoftAssert().assertTrue(olderPostsLink.isDisplayed(), "Older posts button isn't displayed after clicking on it");
        getSoftAssert().assertTrue(newerPostsLink.isDisplayed(), "Newer posts button isn't displayed after clicking on it");
        return this;
    }

    public SearchResultsPage checkNewerPostLinks(){
        info("Clicking 'Newer posts' button");
        newerPostsLink.click();
        getSoftAssert().assertTrue(olderPostsLink.isDisplayed(), "Older posts button isn't displayed after clicking on it");
        return this;
    }

    public SearchResultsPage doSearch(String searchString) {
        info("Do search: " + searchString);
        searchInputBtn.click();
        searchField.waitUntilVisible();
        searchField.sendKeys(searchString);
        getSoftAssert().assertEquals(pageTitleLbl.getText().toLowerCase(Locale.ROOT), String.format(getTestData("positive_search_title"), searchString).toLowerCase(Locale.ROOT));
        info("Page title is: " + pageTitleLbl.getText());
        return this;
    }

    public SearchResultsPage verifyNumberOfContainers() {
        postSize = blogList.returnElementsList().size();
        getSoftAssert().assertTrue(postSize > 0);
        info("There are " + blogList.returnElementsList().size() + " containers");
        return this;
    }

    public SearchResultsPage verifyPostsTitles(){
        getSoftAssert().assertEquals(postLabels.returnElementsList().size(), postSize, "Wrong amount of post labels");
        info("There are " + postLabels.returnElementsList().size() + " posts");
        return this;
    }

    public SearchResultsPage verifyMetaInfo(){
        info("Verify meta info");
        getSoftAssert().assertEquals(metaInfo.returnElementsList().size(), postSize, "Wrong amount meta info blocks");
        info("There are " + metaInfo.returnElementsList().size() + " meta blocks");
        getSoftAssert().assertEquals(editIcon.returnElementsList().size(), postSize, "Wrong amount of edit icons");
        info("There are: " + editIcon.returnElementsList().size() + " edit icons");
        getSoftAssert().assertEquals(authorsName.returnElementsList().size(), postSize, "Wrong amount of authors names");
        info("There are: " + authorsName.returnElementsList().size() + " authors names");
        getSoftAssert().assertEquals(dateIcon.returnElementsList().size(), postSize, "Wrong amount of date icons");
        info("There are: " + dateIcon.returnElementsList().size() + " date icons");
        getSoftAssert().assertEquals(date.returnElementsList().size(), postSize, "Wrong amount of dates");
        info("There are: " + date.returnElementsList().size() + " dates");
        getSoftAssert().assertEquals(commentsAmount.returnElementsList().size(), commentsImg.returnElementsList().size(), "Comments size is different from comments images size");
        info("There are: " + commentsAmount.returnElementsList().size() + " comments");
        return this;
    }

    public SearchResultsPage verifyPostImages(){
        getSoftAssert().assertEquals(postImage.returnElementsList().size(), postSize, "Wrong amount of post images");
        info("There are: " + postImage.returnElementsList().size() + " pictures");
        return this;
    }

    public SearchResultsPage verifyPostDescriptions(){
        getSoftAssert().assertEquals(postDescription.returnElementsList().size(), postSize, "Wrong amount of post descriptions");
        info("There are: "  + postDescription.returnElementsList().size() + " post descriptions");
        getSoftAssert().assertTrue(postDescription.areAllElementsTextContains("…"), "Not all of descriptions contain …");
        info("All of descriptions contain symbol '…'");
        return this;
    }

    public SearchResultsPage verifyReadMoreButtons(){
        info("Verify read more buttons");
        int readMoreSize = postReadMoreBtn.returnElementsList().size();
        getSoftAssert().assertEquals(readMoreSize, postSize, "Wrong amount of read more buttons");
        info("There are "  + readMoreSize + " read more buttons");
        return this;
    }

    public SearchResultsPage verifyWrongSearchResults(){
        getSoftAssert().assertEquals(wrongSearchLabel.getText(), getTestData("negative_search_title"), "Wrong search title for negative search");
        info("Not found page text is: " + wrongSearchLabel.getText());
        return this;
    }

    public SearchResultsPage verifyNumberOfContainersNegative(){
        info("Checking are there any posts found by invalid search");
        int amountOfPostContainers = blogList.returnElementsList().size();
        getSoftAssert().assertTrue(amountOfPostContainers == 0, "There are " +
                amountOfPostContainers + " appeared after invalid search");
        return this;
    }

    //Cryptonaute convenience methods (Search page)
    public SearchResultsPage doSearchCrypt(String searchcryptoString) {
        info("Do search: " + searchcryptoString);
        searchIcon.click();
        searchFieldCN.waitUntilVisible();
        searchFieldCN.sendKeys(searchcryptoString);
        searchButton.click();
        getSoftAssert().assertEquals(pageTitleLbl.getText().toLowerCase(Locale.ROOT), String.format(getTestData("positive_search_title_CN"), searchcryptoString).toLowerCase(Locale.ROOT));
        info("Page title is: " + pageTitleLbl.getText());
        return this;
    }

    public SearchResultsPage verifyPostsTitlesCrypt(){
        getSoftAssert().assertEquals(postTitle.returnElementsList().size(), postSize, "Wrong amount of post labels");
        info("There are " + postTitle.returnElementsList().size() + " posts");
        return this;
    }

    public SearchResultsPage verifyMetaInfoCrypt(){
        info("Verify meta info");

        /*getSoftAssert().assertEquals(authorName.returnElementsList().size(), postSize, "Wrong amount of authors names");
        info("There are " + authorName.returnElementsList().size() + "author name");
        getSoftAssert().assertEquals(authorRole.returnElementsList().size(), postSize, "Wrong amount of author role");
        info("There are: " + authorRole.returnElementsList().size() + " author role");*/
        Assert.assertTrue(authorName.isPresent());
        Assert.assertTrue(authorRole.isPresent());
        getSoftAssert().assertEquals(postDateAndTime.returnElementsList().size(), postSize, "Wrong amount of authors date and time");
        info("There are: " + postDateAndTime.returnElementsList().size() + " post date and time");
        return this;
    }
    public SearchResultsPage verifyPostImagesCrypt(){
        getSoftAssert().assertEquals(postImagesCN.returnElementsList().size(), postSize, "Wrong amount of post images");
        info("There are: " + postImagesCN.returnElementsList().size() + " pictures");
        return this;
    }
    public SearchResultsPage verifyPostDescriptionsCrypt(){
        getSoftAssert().assertEquals(postDescriptionsCN.returnElementsList().size(), postSize, "Wrong amount of post descriptions");
        info("There are: "  + postDescriptionsCN.returnElementsList().size() + " post descriptions");
        getSoftAssert().assertTrue(postDescriptionsCN.areAllElementsTextContains("…"), "Not all of descriptions contain …");
        info("All of descriptions contain symbol '…'");
        return this;
    }

    public SearchResultsPage verifyWrongSearchResultsCrypt() throws InterruptedException {
        getSoftAssert().assertEquals(wrongSearchTitle.getText(), getTestData("negative_search_title_CN"), "Wrong search title for negative search");
        info("Not found page text is: " + wrongSearchTitle.getText());
        Thread.sleep(3000);
        return this;
    }

    public SearchResultsPage verifySocialSharingButtonCrypt() {
        info("Verify social sharing button");
        getSoftAssert().assertTrue(socialSharingButton.isDisplayed(), "Social sharing button is not displayed");
        info("Clicking social sharing button");
        socialSharingButton.click();
        return this;
    }

    public SearchResultsPage verifyPostPagination() {
        info("Verify post pagination");
        int pagesCount = postPagination.returnElementsList().size();

        getSoftAssert().assertTrue(pagesCount > 0, "Pagination is not displayed");
        info("Total pages found: " + pagesCount);
        postPagination.returnElementsList().get(0).click();
        return this;
    }
}
