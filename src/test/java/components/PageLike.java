package components;

import framework.FE.elements.Button;
import framework.FE.elements.Container;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.util.stream.Collectors;

import static framework.FE.browser.BrowserService.getOrCreateBrowser;
import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public class PageLike {
    Label wasThisArticleHelpful = new Label(By.xpath("//div[@class='article_voting__question']"));
    Button articleLikeButton = new Button(By.xpath("//div[contains(@class, 'article_voting__likes')]"));
    Label articleLikeVotingCount = new Label(By.xpath("//div[contains(@class, 'article_voting__likes')]//div[contains(@class, 'article_voting__count')]"));
    Label articleLikeButtonFingerParts = new Label(By.xpath("//div[contains(@class, 'article_voting__likes article_voting__action active')]/*/*"));
    Button articleDislikeButton = new Button(By.xpath("//div[contains(@class, 'article_voting__dislikes')]"));
    Label articleDislikeVotingCount = new Label(By.xpath("//div[contains(@class, 'article_voting__dislikes')]//div[contains(@class, 'article_voting__count')]"));
    Label articleDislikeButtonFingerParts = new Label(By.xpath("//div[contains(@class, 'article_voting__dislikes article_voting__action active')]/*/*"));
    Label ajaxNotif = new Label(By.xpath("//div[contains(@class, 'article_voting__ajax_notify')]"));

    public PageLike checkWasThisArticleHelpful(){
        info("Check is WAS THIS ARTICLE HELPFUL label displayed");
        getSoftAssert().assertTrue(wasThisArticleHelpful.isDisplayed(), "Was this article helpful isn't displayed");
        info("Check isn't WAS THIS ARTICLE HELPFUL text blank");
        getSoftAssert().assertFalse(wasThisArticleHelpful.getText().isBlank(), "Was this article text is blank");
        return this;
    }

    private PageLike checkArticleLikeDislikeSection(Button likeDislikeButton, Label articleLikeDislikeFingerParts,
                                                    Label likeDislikeCount, String likeDislike){
        getOrCreateBrowser().clearCookie("already_voted_posts");
        likeDislike = likeDislike.toUpperCase();
        info("Check is article " + likeDislike + " button displayed");
        getSoftAssert().assertTrue(likeDislikeButton.isDisplayed(), "Article like button isn't displayed");
        info("Check is article " + likeDislike + " count is displayed");
        getSoftAssert().assertFalse(likeDislikeCount.getText().isBlank(), "Article like voting count text is blank");
        info("Getting current amount of " + likeDislike);
        int articleLikesCountBeforeClicking = Integer.parseInt(likeDislikeCount.getText());
        info("Amount of " + likeDislike + " before clicking is: " + articleLikesCountBeforeClicking);
        info("Clicking " + likeDislike);
        likeDislikeButton.click();
        int articleLikesCountAfterClicking = Integer.parseInt(likeDislikeCount.getText());
        info("Checking whether like finger colors have been changed after click");
//        getSoftAssert().assertTrue(articleLikeDislikeFingerParts.getAllCssValuesInWebElement("fill")
//                .stream().allMatch(css -> css.equals(getTestData("finger_filling_color"))), "Wrong color of finger part," +
//                " current values are: " + articleLikeDislikeFingerParts.getAllCssValuesInWebElement("fill"));
        info("Check whether amount of " + likeDislike + " have been changed, amount of " + likeDislike + " after clicking is: " + articleLikesCountAfterClicking);
        getSoftAssert().assertTrue(articleLikesCountAfterClicking > articleLikesCountBeforeClicking,
                "Article like amount wasn't changed after clicking the button");
        info("Clicking " + likeDislike + " one more time to check ajax notif");
        likeDislikeButton.click();
        getSoftAssert().assertTrue(ajaxNotif.isDisplayed(), "Ajax notification hasn't appeared after clicking " + likeDislike);
        getSoftAssert().assertFalse(ajaxNotif.getText().isBlank(), "Ajax notification text is blank");
        return this;
    }

    public PageLike checkArticleLikeSection(){
        checkArticleLikeDislikeSection(articleLikeButton, articleLikeButtonFingerParts,
                articleLikeVotingCount, "like");
        return this;
    }

    public PageLike checkArticleDislikeSection(){
        checkArticleLikeDislikeSection(articleDislikeButton, articleDislikeButtonFingerParts,
                articleDislikeVotingCount, "dislike");
        return this;
    }

}
