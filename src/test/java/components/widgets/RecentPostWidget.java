package components.widgets;

import framework.FE.elements.Container;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.util.Locale;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class RecentPostWidget {

    private Container recentPostWidgetContainer = new Container(By.xpath("//section[contains(@class, 'widget ocm-recent-posts')]"));
    private Label recentPostWidgetTitle = new Label(By.xpath("//div[@class='recent_post__widget-header']/p"));

    private Container recentPostsContainer = new Container(By.xpath("//ul[@class='ocm-recent-posts show-thumbnail']"));
    private Label recentPost = new Label(By.xpath("//ul[@class='ocm-recent-posts show-thumbnail']/li"));
    private int recentPostsAmount;
    private Image recentPostImage = new Image(By.xpath("//ul[@class='ocm-recent-posts show-thumbnail']//a//img"));
    private Label recentPostTitle = new Label(By.xpath("//ul[@class='ocm-recent-posts show-thumbnail']/li//a[contains(@class,'recent_entry_title')]"));
    private Label recentPostDate = new Label(By.xpath("//ul[@class='ocm-recent-posts show-thumbnail']/li//div[@class='recent_post__updated_date']"));


    public RecentPostWidget checkIfRecentPostWidgetDisplayed() {
        info("Check if recent post widget is displayed");
        getSoftAssert().assertTrue(recentPostWidgetContainer.isDisplayed(), "Recent post widget container isn't displayed");
        return this;
    }

    public RecentPostWidget checkRecentPostWidgetTitle() {
        info("Check if recent post title is displayed");
        getSoftAssert().assertTrue(recentPostWidgetTitle.isDisplayed(), "Recent post widget title isn't displayed");
        return this;
    }

    public RecentPostWidget checkRecentPostsContainer() {
        info("Check if recent posts container is displayed");
        getSoftAssert().assertTrue(recentPostsContainer.isDisplayed(), "Recent posts container isn't displayed");
        return this;
    }

    public RecentPostWidget checkIfRecentPostsAreDisplayed() {
        info("Verifying if recent posts are displayed");
        getSoftAssert().assertTrue(recentPost.areAllElementsDisplayed(), "Recent posts aren't displayed");
        return this;
    }

    private int getRecentPostsAmount() {
        info("Getting amount of recent posts");
        return recentPost.returnElementsList().size();
    }

    public RecentPostWidget checkRecentPostsElementsAreDisplayed(){
        info("Getting recent posts amount");
        recentPostsAmount = getRecentPostsAmount();
        info("Check if there is correct amount of recent posts images amount");
        getSoftAssert().assertTrue(recentPostImage.areAllElementsDisplayed(), "Not all of recent post images are displayed");
        info("Check if there is correct amount of recent posts titles amount");
        getSoftAssert().assertTrue(recentPostTitle.areAllElementsDisplayed(), "Not all of recent post titles are displayed");
        info("Check if there is correct amount of recent posts dates amount");
        getSoftAssert().assertTrue(recentPostDate.areAllElementsDisplayed(), "Not all of recent post dates are displayed");
        getSoftAssert().assertTrue(recentPostDate.areAllElementsDisplayed(), "Not all of recent post dates are displayed");
        return this;
    }

    public RecentPostWidget checkRecentPostsElementsAmount(){
        info("Getting recent posts amount");
        recentPostsAmount = getRecentPostsAmount();
        info("Check if there is correct amount of recent posts images amount");
        getSoftAssert().assertEquals(recentPostImage.returnElementsList().size(), recentPostsAmount, "There is wrong amount of recent posts images");
        info("Check if there is correct amount of recent posts titles amount");
        getSoftAssert().assertEquals(recentPostTitle.returnElementsList().size(), recentPostsAmount, "There is wrong amount of recent posts titles");
        info("Check if there is correct amount of recent posts dates amount");
        getSoftAssert().assertEquals(recentPostDate.returnElementsList().size(), recentPostsAmount, "There is wrong amount of recent posts updated dates");
        return this;
    }

    public RecentPostWidget checkRecentPostsLinksRedirection(){
        info("Check if recent post links redirect to correct page");
        for (Label title : recentPostTitle.returnElementsList()){
            String recentPostTitle = title.getText().toLowerCase(Locale.ROOT);
            info("Currently checking " + recentPostTitle.toUpperCase(Locale.ROOT));
            title.click();
            String pageTitle = new Label(By.xpath("//h1")).getText().toLowerCase(Locale.ROOT);
            getSoftAssert().assertEquals(recentPostTitle, pageTitle, "The post with title " + recentPostTitle + " redirects to incorrect page");
            getOrCreateBrowser().navigateBack();
        }
        return this;
    }
}
