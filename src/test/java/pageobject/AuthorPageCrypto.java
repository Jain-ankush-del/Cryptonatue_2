package pageobject;

import framework.FE.BasePage;
import framework.FE.elements.Button;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.net.URL;
import java.util.Locale;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;

public class AuthorPageCrypto extends BasePage {
    public AuthorPageCrypto(URL url, String title) {
        super(url, title);
    }

    //Cryptonaute Web Locator for search page
    private Label authorBreadCrumbCN = new Label(By.xpath("//span[@class='breadcrumb_last']"));
    private Label authorNameCN = new Label(By.cssSelector("h4.m-author-about__title.m-show--sm"));
    private Label authorRoleCN = new Label(By.cssSelector("p.m-author-expertise.m-show--sm"));
    private Image authorImageCN = new Image(By.xpath("//picture[@class='attachment-user_picture_large size-user_picture_large']"));
    private Button authorTwitterCN = new Button(By.xpath("//div[@class='m-author-socials'][1]/a[1]"));
    private Button AuthorLinkedinCN = new Button(By.xpath("//div[@class='m-author-socials'][1]/a[2]"));
    private Label AuthorDescriptionCN = new Label(By.cssSelector("div.m-author-about__description"));
    private Button showMoreAuthorInfoCN = new Button(By.cssSelector("button.show-more-author-button"));
    private Label authorArticleCountCN = new Label(By.cssSelector("span.m-author-count"));
    private Label posts = new Label(By.xpath("//div[contains(@class,'m-post-archive-preview')]"));

    //Cryptonaute convenience methods (Author page)
    public AuthorPageCrypto checkBreadCrumbsCrypt() {
        info("Checking author breadcrumbs on author page");
        getSoftAssert().assertTrue(authorBreadCrumbCN.isDisplayed(), "Author breadcrumbs are not displayed");
        String breadcrumbsText = authorBreadCrumbCN.getText().toLowerCase(Locale.ROOT);
        info("Breadcrumb text: " + breadcrumbsText);
        return this;
    }

  public AuthorPageCrypto checkAuthorNameCrypt() {
        info("Checking author name on author page");
        getSoftAssert().assertTrue(authorNameCN.isDisplayed(),"Author name is not displayed");
        String authorText =  authorNameCN.getText().toLowerCase(Locale.ROOT);
        info("Author name text:" +authorText);
        return this;
  }
    public AuthorPageCrypto checkAuthorRoleCrypt() {
        info("Checking author role on author page");
        getSoftAssert().assertTrue(authorRoleCN.isDisplayed(),"Author role is not displayed");
        String authorRoleText =  authorRoleCN.getText().toLowerCase(Locale.ROOT);
        info("Author name text:" +authorRoleText);
        return this;
    }
    public AuthorPageCrypto checkAuthorImageCrypt() {
        info("Checking author image on author page");
        getSoftAssert().assertTrue(authorImageCN.isDisplayed(),"Author Image is not displayed");
        return this;
    }

    public AuthorPageCrypto checkTwitterAndLinkedinCrypt() {
        info("Checking Linkedin and Twitter icon on author page");
        getSoftAssert().assertTrue(authorTwitterCN.isDisplayed(),"Twitter icon is not displayed");
        getSoftAssert().assertTrue(AuthorLinkedinCN.isDisplayed(),"Linkedin icon is not displayed");
        return this;
    }
    public AuthorPageCrypto checkAuthorDescriptionCrypt() {
        info("Checking author description on author page");
        getSoftAssert().assertTrue(AuthorDescriptionCN.isDisplayed(),"Author description is not displayed");
        return this;
    }

    public AuthorPageCrypto checkAuthorInfoCrypt() {
        info("Checking show more button on author page");
        showMoreAuthorInfoCN.click();
        return this;
    }
    public AuthorPageCrypto checkAuthorArticleCountCrypt() {
        info("Checking author article count on author page");
        getSoftAssert().assertTrue(authorArticleCountCN.isDisplayed(),"Author article count is not displayed");
        String authorArticleCountText =  authorArticleCountCN.getText().toLowerCase(Locale.ROOT);
        info("Author name text:" +authorArticleCountText);
        return this;
    }
    public AuthorPageCrypto verifyPostsCrypto() {
        info("Verifying amount of author posts");
        getSoftAssert().assertTrue(posts.returnElementsList().size() == 12, "Articles size is wrong");
        return this;
    }


}
