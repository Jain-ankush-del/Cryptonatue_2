package components;

import framework.FE.elements.Container;
import framework.FE.elements.Image;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;

public class MultisitesBlockComponent {

    private Container msBlockShortcodeContainer = new Container(By.xpath("//div[@class = 'ms_block_type_1_shortcode']"));
    private Label msBlockShortcodeTitle = new Label(By.xpath("//h2[contains(@class, 'ms_block')]"));
    private Label msBlockFlag = new Label(By.xpath("//a[contains(@class,'ms_block_type')]"));
    private Image msBlockImage = new Image(By.xpath("//a[contains(@class,'ms_block_type')]//img"));
    private Label msBlockName = new Label(By.xpath("//a[contains(@class,'ms_block_type')]//span"));

    public MultisitesBlockComponent verifyMSBlockContainer(){
        info("Check if ms_block shortcode container id displayed");
        getSoftAssert().assertTrue(msBlockShortcodeContainer.isDisplayed(), "ms_block container isn't displayed on the page");
        return this;
    }

    public MultisitesBlockComponent verifyMsBlockTitle(){
        info("Check if ms_block title is displayed");
        getSoftAssert().assertTrue(msBlockShortcodeTitle.isDisplayed(), "ms_block title isn't displayed");
        return this;
    }

    public MultisitesBlockComponent verifyMsBlockFlagsLinks(){
        info("Check if ms_block flags are displayed");
        getSoftAssert().assertTrue(msBlockFlag.areAllElementsDisplayed(), "ms_block flags aren't displayed");
        for (int i = 0; i < msBlockFlag.returnElementsList().size(); i++){
            String msBlockText = msBlockName.returnElementsList().get(i).getText();
            msBlockFlag.returnElementsList().get(i).click();
            String h1Text = new Label(By.xpath("//h1")).getText();
            getSoftAssert().assertTrue(h1Text.contains(msBlockText), "H1 text doesn't contain ms_block name");
        }
        return this;
    }

    public MultisitesBlockComponent verifyElementsAmount(){
        info("Check if all ms_block elements are present");
        int msBlockFlagsAmount = msBlockFlag.returnElementsList().size();
        int msBlockImageAmount = msBlockImage.returnElementsList().size();
        getSoftAssert().assertEquals(msBlockFlagsAmount, msBlockImageAmount, "Wrong amount of ms_images");
        int msBlockNameAmount = msBlockName.returnElementsList().size();
        getSoftAssert().assertEquals(msBlockNameAmount, msBlockImageAmount, "Wrong amount of ms_images");
        return this;
    }
}
