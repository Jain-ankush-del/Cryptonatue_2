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

public class AuthorsPage extends BasePage {
    public AuthorsPage(URL url, String title) {
        super(url, title);
    }
    private Label authorName = new Label(By.xpath("//a[@class='author_section__name']"));
    private Label authorBreadCrumb = new Label(By.xpath("//span[@class='last-crumb']"));
    private Label authorHeader = new Label(By.xpath("//h1"));
    private Label articles = new Label(By.xpath("//article"));
    private String authorsName;

    //Cryptonaute Web Locator for author page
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


    public AuthorsPage reachAuthorPage() {
        authorsName = authorName.getText().trim();
        authorName.click();
        return this;
    }

    public AuthorsPage checkBreadCrumbs() {
        info("Checking author breadcrumbs on author page");
        getSoftAssert().assertTrue(authorBreadCrumb.isDisplayed(), "Author breadcrumbs are not displayed");
        String breadcrumbsText = authorBreadCrumb.getText().toLowerCase(Locale.ROOT);
        String authorName = authorsName.toLowerCase(Locale.ROOT);
        getSoftAssert().assertEquals(breadcrumbsText, authorName, "Wrong author in breadcrumbs");
        return this;
    }

    public AuthorsPage checkHeader() {
        info("Verifying author name on the page");
        String expectedAuthorName = authorHeader.getText().toLowerCase(Locale.ROOT);
        String actualAuthorName = authorsName.toLowerCase(Locale.ROOT);
        getSoftAssert().assertTrue(authorHeader.isDisplayed(), "Author header isn't displayed");
        getSoftAssert().assertEquals(expectedAuthorName, actualAuthorName,
                "Author name on the current page doesn't match name on the author page");
        return this;
    }

    public AuthorsPage verifyArticles() {
        info("Verifying amount of author articles");
        getSoftAssert().assertTrue(articles.returnElementsList().size() == 10, "Articles size is wrong");
        getSoftAssert().assertTrue(new Label(By.xpath("//article/div")).returnElementsList().size() == 20, "Wrong articles part amount");
        return this;
    }

    //Cryptonaute convenience methods (Author page)
    public AuthorsPage checkBreadCrumbsCrypt() {
        info("Checking author breadcrumbs on author page");
        getSoftAssert().assertTrue(authorBreadCrumbCN.isDisplayed(), "Author breadcrumbs are not displayed");
        String breadcrumbsText = authorBreadCrumbCN.getText().toLowerCase(Locale.ROOT);
        info("Breadcrumb text: " + breadcrumbsText);
        return this;
    }

    public AuthorsPage checkAuthorNameCrypt() {
        info("Checking author name on author page");
        getSoftAssert().assertTrue(authorNameCN.isDisplayed(),"Author name is not displayed");
        String authorText =  authorNameCN.getText().toLowerCase(Locale.ROOT);
        info("Author name text:" +authorText);
        return this;
    }
    public AuthorsPage checkAuthorRoleCrypt() {
        info("Checking author role on author page");
        getSoftAssert().assertTrue(authorRoleCN.isDisplayed(),"Author role is not displayed");
        String authorRoleText =  authorRoleCN.getText().toLowerCase(Locale.ROOT);
        info("Author name text:" +authorRoleText);
        return this;
    }
    public AuthorsPage checkAuthorImageCrypt() {
        info("Checking author image on author page");
        getSoftAssert().assertTrue(authorImageCN.isDisplayed(),"Author Image is not displayed");
        return this;
    }

    public AuthorsPage checkTwitterAndLinkedinCrypt() {
        info("Checking Linkedin and Twitter icon on author page");
        getSoftAssert().assertTrue(authorTwitterCN.isDisplayed(),"Twitter icon is not displayed");
        getSoftAssert().assertTrue(AuthorLinkedinCN.isDisplayed(),"Linkedin icon is not displayed");
        return this;
    }
    public AuthorsPage checkAuthorDescriptionCrypt() {
        info("Checking author description on author page");
        getSoftAssert().assertTrue(AuthorDescriptionCN.isDisplayed(),"Author description is not displayed");
        return this;
    }

    public AuthorsPage checkAuthorInfoCrypt() throws InterruptedException {
        info("Checking show more button on author page");
        //Thread.sleep(7000);
        showMoreAuthorInfoCN.waitUntilVisible();
        showMoreAuthorInfoCN.click();
        return this;
    }
    public AuthorsPage checkAuthorArticleCountCrypt() {
        info("Checking author article count on author page");
        getSoftAssert().assertTrue(authorArticleCountCN.isPresent(),"Author article count is not displayed");
        return this;
    }
    public AuthorsPage verifyPostsCrypto() {
        info("Verifying amount of author posts");
        getSoftAssert().assertTrue(posts.returnElementsList().size() == 12, "Articles size is wrong");
        return this;
    }


}
