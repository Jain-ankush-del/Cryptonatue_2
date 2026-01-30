package components;

import framework.FE.elements.Button;
import framework.FE.elements.Container;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

import static framework.Logger.*;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class UpperAuthorSectionComponent {

    String name;
    private Image authorPhoto = new Image(By.xpath("//a[@class='author_section__avatar']//img"));
    private Label authorName = new Label(By.xpath("//a[@class='author_section__name']"));
    private Container dateContainer = new Container(By.xpath("//div[@class='author_section__name_and_label']/following-sibling::div | //div[@class='author_section__date']/span"));
    private Label date = new Label(By.xpath("//div[@class='author_section__date']/span"));
    private Container disclaimerContainer = new Container(By.xpath("//div[@class='btn_with_tooltip disclaimer']"));
    private Button disclaimerBtn = new Button(By.xpath("//div[@class='btn_with_tooltip__btn']"));
    private Label disclaimerTooltip = new Label(By.xpath("//div[@class='btn_with_tooltip__tip']"));
    private Label authorExpertLabel = new Label(By.xpath("//div[@class='author_section__meta']//div[@class='author_section__label']"));
    private Image authorExpertIcon = new Image(By.xpath("//div[@class='author_section__meta']//div[@class='author_section__label_icon']"));
    private Label authorPageLink = new Label(By.xpath("//a[@class='author_section__avatar']"));
    
    public UpperAuthorSectionComponent verifyAuthorsPhoto() {
        info("Verify author avatar");
        getSoftAssert().assertTrue(authorPhoto.isDisplayed(), "Author photo isn't displayed");
        getSoftAssert().assertEquals(authorPhoto.getCSSValue("width"), getTestData("author_photo_width"), "Wrong author photo width");
        getSoftAssert().assertEquals(authorPhoto.getCSSValue("height"), getTestData("author_photo_height"), "Wrong author photo height");
        return this;
    }

    public UpperAuthorSectionComponent verifyAuthorsLink() {
        info("Verify author page link");
        getSoftAssert().assertEquals(authorName.getCSSValue("font-weight"), "700", "Wrong author name font-weight");
        getSoftAssert().assertEquals(authorName.getCSSValue("font-size"), getTestData("author_name_font-size"), "Wrong author name font-size");
        name = authorName.getText().toLowerCase(Locale.ROOT).replaceAll(" ", "");
        authorName.click();
        getSoftAssert().assertEquals(new Label(By.xpath("//h1")).getText().toLowerCase(Locale.ROOT).replaceAll(" ", "")
                , name, "Opened wrong page");
        getOrCreateBrowser().navigateBackMobile();
        return this;
    }

    //TODO Update date format from D/M/Y to M/D/Y
    public UpperAuthorSectionComponent verifyDate() {
        info("Verify date container");
        getSoftAssert().assertTrue(dateContainer.isDisplayed(), "Date container isn't displayed");
        info("Verify dates");
        getSoftAssert().assertTrue(date.isDisplayed(), "Date isn't displayed");
        SimpleDateFormat simpleDateFormat;
        if (getOrCreateBrowser().getCurrentUrl().contains("wette")) simpleDateFormat = new SimpleDateFormat("dd MMMM yyyy", Locale.GERMANY);
        else simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        try {
            simpleDateFormat.parse(date.getText());
            info("Author section date: " + date.getText());
        } catch (ParseException e) {
            crit("Wrong Author section date format, date is: " + date.getText());
        }
        return this;
    }

    public UpperAuthorSectionComponent verifyDisclaimer() {
        info("Verify disclaimer tooltip");
        getSoftAssert().assertTrue(disclaimerContainer.isDisplayed(), "Disclaimer button isn't displayed");
        return this;
    }

    public UpperAuthorSectionComponent verifyDisclaimerButton() {
        info("Verify disclaimer info icon");
        getSoftAssert().assertTrue(disclaimerBtn.getCSSValue("background-image").contains("info.svg"));
        info("Verify disclaimer button");
        disclaimerBtn.click();
        getSoftAssert().assertTrue(disclaimerTooltip.isDisplayed(), "Disclaimer tooltip isn't displayed");
        new Label(By.xpath("//h1")).click();
        return this;
    }

    public UpperAuthorSectionComponent verifyExpertItems() {
        info("Verify author section label");
        getSoftAssert().assertTrue(authorExpertLabel.isDisplayed(), "Author section label isn't displayed");
        info("Verify author section image");
        getSoftAssert().assertTrue(authorExpertIcon.isDisplayed(), "Author section image isn't displayed");
        return this;
    }

    public UpperAuthorSectionComponent verifyClickThePhoto() {
        info("Verifying author photo click");
        authorPageLink.clickViaJS();
        getSoftAssert().assertEquals(new Label(By.xpath("//h1")).getText().toLowerCase(Locale.ROOT).replaceAll(" ", "")
                , name, "Opened wrong page");
        getSoftAssert().assertEquals(getOrCreateBrowser().getListOfTabs().size(), 1, "Author page was opened in a new tab");
        return this;

    }

}
