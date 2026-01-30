package components.header_component;

import framework.FE.elements.Button;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class HeaderComponentDesktop extends BaseHeaderComponent {
    private final Button promocodesBtn = new Button(By.xpath("//div[@class='header__side']/a"));
    private List<String> countries = new ArrayList<>();
    private final Label countryNameLblDesktop = new Label(By.xpath("//a[@class='country_selector__dropdown_item ']//span"));
    private final String countryToChooseDesktop = "//a[@class='country_selector__dropdown_item ']//img[@alt='%s']";
    private final String subMenuXpath =
            "//li[contains(@class,'mega_menu__item')]/a[contains(text(), '%s')]/following-sibling::ul//li[contains(@class, 'mega_menu__submenu__item ')]/a";

    @Override
    public HeaderComponentDesktop getCountryOptions() {
        info("Get Country options.");
        openCountrySwitcher();
        countries = countryNameLblDesktop.getAllElementsText();
        info("Countries: " + countries);
        getSoftAssert().assertNotNull(countries);
        getSoftAssert().assertFalse(countries.isEmpty(), "There are no countries in multisites dropdown");
        return this;
    }

    @Override
    public HeaderComponentDesktop selectMultiSite() {
        if (!(getOrCreateBrowser().getCurrentUrl().contains("fogadas.com/"))) {
            openCountrySwitcher();
            String currentCountry = countries.get((int) (Math.random() * countries.size()));
            Label countryLink = new Label(By.xpath(String.format(countryToChooseDesktop, currentCountry)));
            countryLink.click();
            getSoftAssert().assertEquals(getOrCreateBrowser().getListOfTabs().size(), 1, "Multisite was opened in the new tab");
            info("Select MultiSite: " + currentCountry);
            getSoftAssert().assertTrue(pageLabel.isDisplayed(), "Multisite wasn't opened");
        }
        return this;
    }

    @Override
    public HeaderComponentDesktop verifyMegaMenu() {
        info("Check mega menu");
        getSoftAssert().assertTrue(megaMenuContainer.isDisplayed(), "Mega menu isn't displayed");
        getSoftAssert().assertTrue(megaMenuItems.areAllElementsDisplayed(), "Mega menu items aren't displayed");
        megaMenuItems.returnElementsList().forEach(megaMenuItem -> info("Mega menu text is: " + megaMenuItem.getText()));
        return this;
    }

    @Override
    public HeaderComponentDesktop verifySubMenuItems() {
        info("Check submenu items");
        for (Label megaMenuItem : megaMenuItems.returnElementsList()) {
            info("Mega menu item text: " + megaMenuItem.getText());
            megaMenuItem.moveToElement();
            Label subElements = new Label(By.xpath(String.format(subMenuXpath, megaMenuItem.getText())));
            if (subElements.returnElementsList().size() != 0) {
                getSoftAssert().assertTrue(subElements.areAllElementsDisplayed(), "Submenu items are not displayed on the page");
                subElements.returnElementsList().forEach(subElement -> info("Submenu items are: " + subElement.getText()));
                for (Label subElement : subElements.returnElementsList()) {
                    subElement.moveToElement();
                    getSoftAssert().assertEquals(subElement.getCSSValue("color"),
                            getTestData("on-hover_color"), "Wrong on-hover color in " + subElement.getText());
                }
            }
            else info(megaMenuItem.getText() + " doesn't contain submenu items");
        }
        return this;
    }

    public HeaderComponentDesktop verifyPromoCodesButton() {
        info("Verify promo codes button");
        getSoftAssert().assertTrue(promocodesBtn.isDisplayed(), "Promo codes button isn't displayed");
        info("Verify promo codes button link");
        getSoftAssert().assertTrue(promocodesBtn.getAttribute("href").contains
                (getTestData("promocodes_button_link")), "Promo codes link is incorrect");
        info("Verify promo codes font-size");
        getSoftAssert().assertEquals(promocodesBtn.getCSSValue("font-size"),
                getTestData("promocodes_button_font_size"), "Wrong font-size of the promo codes button");
        info("Verify promo codes page title");
        promocodesBtn.clickViaJS();
        getSoftAssert().assertTrue(new Label(By.xpath("//h1")).getText()
                .contains(getTestData("promocodes_redirect_page_title")), "Opened wrong page");
        info("Verify promo codes page was opened in the same tab");
        getSoftAssert().assertEquals(getOrCreateBrowser().getListOfTabs().size(), 1, "Promo codes page was opened in new tab");
        return new HeaderComponentDesktop();
    }

}
