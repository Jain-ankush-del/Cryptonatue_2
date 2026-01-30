package pageobject.post_page;

import framework.FE.BasePage;
import framework.FE.elements.Container;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.net.URL;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;

public class PostPage extends BasePage {
    public PostPage(URL url, String title) {
        super(url, title);
    }

    private Container disclosureBtnContainer = new Container(By.xpath("//div[@class='btn_with_tooltip disclaimer']")); //hover
    private Label disclosureBtn = new Label(By.xpath("//div[@class='btn_with_tooltip__btn']")); //text
    private Label disclosureTip = new Label(By.xpath("//div[@class='btn_with_tooltip__tip']"));
    private Label diagramContainer = new Label(By.xpath("//img[contains(@alt, 'clubs with the highest')]"));

    public PostPage verifyNewsDiagram() {
        info("Verify news diagram");
        getSoftAssert().assertTrue(diagramContainer.isDisplayed());
        return this;
    }

    public PostPage checkDisclosureBtnContainer(){
        info("Checking whether disclosure container is displayed on the page");
        getSoftAssert().assertTrue(disclosureBtnContainer.isDisplayed(), "Disclosure container isn't displayed on the page");
        return this;
    }

    public PostPage checkDisclosureTextAndIcon(){
        info("Checking whether disclosure text is displayed");
        getSoftAssert().assertFalse(disclosureBtn.getText().isEmpty(), "Disclosure button text is empty");
        info("Checking whether disclosure icon is displayed");
        getSoftAssert().assertTrue(disclosureBtn.getCSSValue("background-image").contains("info.svg"),
                "Something wrong with disclosure icon");
        return this;
    }

    public PostPage checkDisclosureButtonToolTipDesktop(){
        info("Checking whether disclosure tooltip appears after hover");
        disclosureBtnContainer.moveToElement();
        getSoftAssert().assertTrue(disclosureTip.isDisplayed(), "Disclosure tooltip didn't appear after hover");
        info("Checking whether disclosure tooltip text isn't empty");
        getSoftAssert().assertFalse(disclosureBtnContainer.getText().isEmpty(), "Disclosure button tooltip is empty");
        return this;
    }

}
