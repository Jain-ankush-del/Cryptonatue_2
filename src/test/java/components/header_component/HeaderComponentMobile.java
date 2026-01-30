package components.header_component;

import framework.FE.elements.Button;
import framework.FE.elements.Label;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

import static framework.Logger.info;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;


public class HeaderComponentMobile extends BaseHeaderComponent {
    private final Button countrySwitcherBtnMobile = new Button(By.xpath("//button[@class='country_selector_mobile__selected_country']"));
    private List<String> countries = new ArrayList<>();
    private final Label countryNameLblMobile = new Label(By.xpath("//a[@class='country_selector_mobile__dropdown_item ']/span"));
    private final Label megaMenuItemsMobile = new Label(By.xpath("//ul/following-sibling::span[@class='submenu_dropdown']"));

    @Override
    public HeaderComponentMobile getCountryOptions() {
        info("Get Country options.");
        openCountrySwitcherMobile();
        countries = countryNameLblMobile.getAllElementsText();
        info("Countries: " + countries);
        getSoftAssert().assertNotNull(countries);
        return this;
    }

    @Override
    public HeaderComponentMobile selectMultiSite() {
        openCountrySwitcher();
        String currentCountry = countries.get((int) (Math.random() * countries.size()));
        Label countryLink = new Label(By.xpath("//a[@class='country_selector_mobile__dropdown_item ']/img[@alt='India']/parent::a//span"));
        countryLink.click();
        getSoftAssert().assertEquals(getOrCreateBrowser().getListOfTabs().size(), 1, "Multisite was opened in the new tab");
        info("Select MultiSite: " + currentCountry);
        getSoftAssert().assertTrue(pageLabel.getText().contains(currentCountry), "Opened wrong multisite");
        return this;
    }

    @Override
    public HeaderComponentMobile verifyMegaMenu() {
        info("Check mega menu");
        info("Calling to mobile method");
        getSoftAssert().assertTrue(megaMenuContainer.isDisplayed(), "Mega menu isn't displayed");
        megaMenuContainer.click();
        getSoftAssert().assertTrue(megaMenuItems.areAllElementsDisplayed(), "Mega menu items aren't displayed");
        megaMenuItems.returnElementsList().forEach(megaMenuItem -> info("Mega menu text is: " + megaMenuItem.getText()));
        return this;
    }

    @Override
    public HeaderComponentMobile verifySubMenuItems() {
        info("Check submenu items");
        for (Label megaMenuItem : megaMenuItemsMobile.returnElementsList()) {
            megaMenuItem.click();
            info(megaMenuItem.getText());
            new Button(By.xpath("//div[@class='site_search__btn']")).click();
            new Button(By.xpath("//div[@class='site_search__close']")).click();
            Label megaMenuSubItemsMobile = new Label(By.xpath("//ul[@class='mega_menu__item_submenu show']//li[@class='mega_menu__submenu_column']//span"));
            for (Label subElement : megaMenuSubItemsMobile.returnElementsList()) {
                getSoftAssert().assertTrue(subElement.isDisplayed(), "Not all of subelements is displayed");
            }
        }
        return this;
    }

    public HeaderComponentMobile openCountrySwitcherMobile() {
        countrySwitcherBtnMobile.click();
        info("Country switcher was clicked");
        return this;
    }
}
