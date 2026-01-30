package components;

import framework.FE.elements.*;
import org.openqa.selenium.By;

import static framework.FE.browser.BrowserService.getOrCreateBrowser;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class LatestBettingNewsComponent {
    private Container latestBettingNewsContainer = new Container(By.xpath("//div[@class='news_guides_section']"));
    private Label latestBettingNewsContainerTitles = new Label(By.xpath("//div[@class='news_guides_section__header']"));
    private Label allLatestBettingNewsArticlesAuthorName = new Label(By.xpath("//div[@class='news_guides_section__news_card__author_name']"));
    private Label latestBettingNewsArticleTitleAuthorName = new Label(By.xpath("//div[@class='news_guides_section__news_cards']/a[not(contains(@data-bg, 'https'))]//div[contains(@class, 'author_name')]"));
    private Label latestBettingNewsSubArticlesTitlesAuthorsName = new Label(By.xpath("//div[@class='news_guides_section__news_cards']/a[contains(@data-bg, 'https')]//div[contains(@class, 'author_name')]"));
    private Image latestBettingNewsAuthorAvatar = new Image(By.xpath("//div[@class='news_guides_section__news_card__author_avatar']//img"));
    private Label latestBettingNewsArticleTimeStamp = new Label(By.xpath("//div[@class='news_guides_section__news_cards']/a[not(contains(@data-bg, 'https'))]//div[@class='news_guides_section__news_card__date']/span"));
    private Label latestBettingNewsSubArticlesTimeStamp = new Label(By.xpath("//div[@class='news_guides_section__news_cards']/a[contains(@data-bg, 'https')]//div[@class='news_guides_section__news_card__date']/span"));
    private Image latestBettingNewsArticlesTimeIcon = new Image(By.xpath("//div[@class='news_guides_section__news_card__date']/span/preceding-sibling::*"));
    protected Label latestBettingNewsArticleTitle = new Label(By.xpath("//div[@class='news_guides_section__news_cards']/a[not(contains(@data-bg, 'https'))]//div[@class='news_guides_section__news_card__title']"));
    protected Label latestBettingNewsSubArticlesTitle = new Label(By.xpath("//div[@class='news_guides_section__news_cards']/a[contains(@data-bg, 'https')]//div[@class='news_guides_section__news_card__title']"));
    protected Label latestBettingNewsAllArticles = new Label(By.xpath("//div[@class='news_guides_section__news_card__title']"));
    protected Label bettingGuidesArticlesTitles = new Label(By.xpath("//div[@class='news_guides_section__guides_card__author']/preceding-sibling::div"));

    public LatestBettingNewsComponent verifyLatestBettingNewsTitles() {
        info("Verifying latest betting news & betting guides title");
        getSoftAssert().assertTrue(latestBettingNewsContainerTitles.areAllElementsDisplayed(),
                "Latest betting news or betting guides title isn't displayed");
        getSoftAssert().assertTrue(latestBettingNewsContainerTitles.areAllElementsCSSValueEqualsTo("font-size", getTestData("container_title_font-size")), "Wrong font size of betting news titles");
        getSoftAssert().assertTrue(latestBettingNewsContainerTitles.areAllElementsCSSValueEqualsTo("color", getTestData("betting_news_headers_color")), "Wrong font color of betting news titles, expected " +
                getTestData("betting_news_headers_color") + ", but found - " + latestBettingNewsContainerTitles.getAllCssValues("color"));
        return this;
    }

    public LatestBettingNewsComponent verifyAllLatestBettingNewsAuthorNames() {
        info("Verifying latest betting news & guides author names");
        getSoftAssert().assertEquals(allLatestBettingNewsArticlesAuthorName.returnElementsList().size(), 7, "Wrong amount of author names");
        getSoftAssert().assertTrue(allLatestBettingNewsArticlesAuthorName.areAllElementsDisplayed(), "Not all of authors are displayed");
        getSoftAssert().assertTrue(allLatestBettingNewsArticlesAuthorName.areAllElementsCSSValueEqualsTo("font-size", "12px"), "Author names text aren't equals 12px");
        getSoftAssert().assertEquals(latestBettingNewsArticleTitleAuthorName.getCSSValue("color"), getTestData("first_of_news_color"), "Wrong color of the first of latest betting news");
        getSoftAssert().assertTrue(latestBettingNewsSubArticlesTitlesAuthorsName.areAllElementsCSSValueEqualsTo("color", getTestData("sub_articles_titles_authors_name")), "Wrong color of the sub articles titles, expected - "
                + getTestData("sub_articles_titles_authors_name") + " but found - " + latestBettingNewsSubArticlesTitlesAuthorsName.getAllCssValues("color"));
        return this;
    }

    public LatestBettingNewsComponent verifyLatestNewsSectionAuthorsAvatars() {
        info("Verifying author avatars");
        getSoftAssert().assertEquals(latestBettingNewsAuthorAvatar.returnElementsList().size(), 7, "Author avatars amount is wrong");
        getSoftAssert().assertTrue(latestBettingNewsAuthorAvatar.areAllElementsDisplayed(), "Not all of latest betting news articles authors avatars are displayed");
        return this;
    }

    public LatestBettingNewsComponent verifyLatestNewsTimeStamp() {
        info("Verifying articles timestamps");
        info("Verifying first article timestamp");
        getSoftAssert().assertTrue(latestBettingNewsArticleTimeStamp.isDisplayed(), "Latest betting news first article timestamp isn't displayed");
        getSoftAssert().assertEquals(latestBettingNewsArticleTimeStamp.getCSSValue("font-size"), getTestData("articles_time_stamp_font_size"),
                "Wrong font-size of the latest news first article timestamp");
        getSoftAssert().assertEquals(latestBettingNewsArticleTimeStamp.getCSSValue("color"), getTestData("first_article_timestamp_color"),
                "Wrong latest betting news first article timestamp color");
        info("Verifying others latest news articles timestamp");
        getSoftAssert().assertTrue(latestBettingNewsSubArticlesTimeStamp.areAllElementsCSSValueEqualsTo("font-size", getTestData("articles_time_stamp_font_size")),
                "Wrong font-size of latest news other articles timestamps");
        getSoftAssert().assertTrue(latestBettingNewsSubArticlesTimeStamp.areAllElementsCSSValueEqualsTo("color", getTestData("other_articles_time_stamp_color")),
                "Wrong color of latest news other articles timestamps, expected value - " + getTestData("other_articles_time_stamp_color") +
                        ", but found " + latestBettingNewsSubArticlesTimeStamp.getAllCssValues("color"));
        return this;
    }

    public LatestBettingNewsComponent verifyLatestNewsTimeStampIcons() {
        info("Verifying timestamp clock icons");
        getSoftAssert().assertEquals(latestBettingNewsArticlesTimeIcon.returnElementsList().size(), 3, "Wrong amount of time stamp clock icons");
        return this;
    }

    public LatestBettingNewsComponent verifyLatestBettingNewsContainer() {
        info("Verifying latest betting news container is displayed");
        getSoftAssert().assertTrue(latestBettingNewsContainer.isDisplayed(), "Latest betting news container isn't displayed");
        return this;
    }

    public LatestBettingNewsComponent verifyLatestNewsArticleTitles() {
        info("Verifying latest news article titles");
        info("Verifying latest news article first title");
        getSoftAssert().assertTrue(latestBettingNewsArticleTitle.isDisplayed(), "First article title isn't displayed");
        getSoftAssert().assertEquals(latestBettingNewsArticleTitle.getCSSValue("font-size"), "22px", "Wrong latest news first article title font-size");
        getSoftAssert().assertEquals(latestBettingNewsArticleTitle.getCSSValue("color"), getTestData("usual_state_color"), "Wrong latest news first article title color");
        info("Verifying latest news article other titles");
        getSoftAssert().assertTrue(latestBettingNewsSubArticlesTitle.areAllElementsDisplayed(), "Article titles aren't displayed");
        getSoftAssert().assertTrue(latestBettingNewsSubArticlesTitle.areAllElementsCSSValueEqualsTo("font-size", getTestData("other_titles_font_size")), "Wrong latest news other titles font-size");
        getSoftAssert().assertTrue(latestBettingNewsSubArticlesTitle.areAllElementsCSSValueEqualsTo("color", getTestData("other_titles_color")), "Wrong latest news other titles color, expected - " + getTestData("other_titles_color") +
                ", but found - " + latestBettingNewsSubArticlesTitle.getAllCssValues("color"));
        info("Verifying click on all of latest betting news article");
        return this;
    }

    public LatestBettingNewsComponent verifyBettingGuidesArticleTitles() {
        info("Verifying betting guides articles");
        getSoftAssert().assertTrue(bettingGuidesArticlesTitles.areAllElementsDisplayed(), "Not all of betting guides titles are displayed");
        getSoftAssert().assertTrue(bettingGuidesArticlesTitles.areAllElementsCSSValueEqualsTo("color", getTestData("betting_guides_articles_color")), "Wrong betting guides articles color, expected - " +
                getTestData("betting_guides_articles_color") + ", but found - " + bettingGuidesArticlesTitles.getAllCssValues("color"));
        getSoftAssert().assertTrue(bettingGuidesArticlesTitles.areAllElementsCSSValueEqualsTo("font-size", "18px"), "Wrong betting guides articles font-size");
        return this;
    }

    public LatestBettingNewsComponent verifyLatestNewsMoreBtn(String moreNewsButtonAriaLabel) {
        new Label(By.xpath("//h1")).waitUntilVisible();
        Button moreNewsButton = new Button(By.xpath(String.format("//a[@class='news_guides_section__more_btn'][@aria-label='%s']/span", moreNewsButtonAriaLabel)));
        info("Verifying latest news more news button");
        getSoftAssert().assertTrue(moreNewsButton.isDisplayed(), "Latest news more button isn't displayed");
        getSoftAssert().assertEquals(moreNewsButton.getCSSValue("color"), getTestData("more_news_button_color"), "Wrong more news button color");
        getSoftAssert().assertEquals(moreNewsButton.getCSSValue("font-size"), getTestData("more_news_button_font_size"), "Wrong more news button font-size");
        return this;
    }
}
