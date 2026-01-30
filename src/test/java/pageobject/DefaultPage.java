package pageobject;

import framework.FE.BasePage;
import framework.FE.elements.Button;
import framework.FE.elements.Container;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class DefaultPage extends BasePage {

    String name;
    private Image authorPhoto = new Image(By.xpath("//a[@class='author_section__avatar']/img"));
    private Label authorName = new Label(By.xpath("//a[@class='author_section__name']"));
    private Container dateContainer = new Container(By.xpath("//div[@class='author_section__meta']//following-sibling::div"));
    private Label date = new Label(By.xpath("//div[@class='author_section__date']/span"));
    private Label authorExpertLabel = new Label(By.xpath("//div[@class='author_section__meta']//div[@class='author_section__label']"));
    private Image authorExpertIcon = new Image(By.xpath("//div[@class='author_section__meta']//div[@class='author_section__label_icon']"));


    public DefaultPage verifyAuthorsPhoto(){
        info("Verify author avatar");
        getSoftAssert().assertTrue(authorPhoto.isDisplayed(), "Author photo isn't displayed");
        getSoftAssert().assertEquals(authorPhoto.getCSSValue("width"), "48px", "Wrong author photo width");
        getSoftAssert().assertEquals(authorPhoto.getCSSValue("height"), "48px", "Wrong author photo height");
        return this;
    }

    public DefaultPage verifyAuthorsLink(){
        info("Verify author page link");
        getSoftAssert().assertEquals(authorName.getCSSValue("font-weight"), "700", "Wrong author name font-weight");
        getSoftAssert().assertEquals(authorName.getCSSValue("font-size"), "14px", "Wrong author name font-size");
        name = authorName.getText().toLowerCase(Locale.ROOT).replaceAll(" ", "");
        authorName.click();
        getSoftAssert().assertEquals(new Label(By.xpath("//h1/span")).getText().toLowerCase(Locale.ROOT).replaceAll(" ", "")
                , name, "Opened wrong page");
        getOrCreateBrowser().navigateBackWithClosingPopup();
        return this;
    }

    public DefaultPage verifyDate(){
        info("Verify date container");
        getSoftAssert().assertTrue(dateContainer.isDisplayed(), "DateHelper container isn't displayed");
        info("Verify dates");
        getSoftAssert().assertTrue(date.isDisplayed(), "DateHelper isn't displayed");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMMM yyyy");
        try {
            simpleDateFormat.parse(date.getText());
            info("Author section date: " + date.getText());
        } catch (ParseException e)
        {
            getSoftAssert().fail("Wrong Author section date format");
        }
        return this;
    }

    public DefaultPage verifyExpertItems(){
        info("Verify author section label");
        getSoftAssert().assertTrue(authorExpertLabel.isDisplayed(), "Author section label isn't displayed");
        info("Verify author section image");
        getSoftAssert().assertTrue(authorExpertIcon.isDisplayed(), "Author section image isn't displayed");
        return this;
    }

}
