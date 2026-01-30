package components.header_component;

import framework.FE.elements.Button;
import framework.FE.elements.Label;
import framework.FE.elements.TextBox;
import org.openqa.selenium.By;

import java.util.List;

import static framework.Logger.info;
import static framework.PropertyReader.getTestData;
import static framework.SoftAssertService.getSoftAssert;

public abstract class BaseHeaderComponent {
    private final Label logoLnk = new Label(By.xpath("//div[@class='header__logo']//img"));
    private  final Label socialNetworkLnk = new Label(By.className("mvp-nav-soc-wrap"));
    private final Button countrySwitcherBtn = new Button(By.xpath("//div[@class='country_selector__selected_country']/img"));
    protected final Label pageLabel = new Label(By.xpath("//h1"));
    protected final Label megaMenuContainer = new Label(By.xpath("//div[@class='header__mega_menu']"));
    protected final Label megaMenuItems = new Label(By.xpath("//li[contains(@class,'mega_menu__item_link has_submenu')]/a"));
    private final Button searchBtn = new Button(By.xpath("//div[@class='site_search__btn']"));
    private final Label searchBar = new Label(By.xpath("//div[@class='site_search show']"));
    private final Label searchBarTitle = new Label(By.xpath("//div[@class='site_search__title']"));
    private final String searchBarFormXpath = "//form[@class='site_search__form']";
    private final Label searchIcon = new Label(By.xpath(searchBarFormXpath + "/input[contains(@class, 'submit')]"));
    private final TextBox searchInput = new TextBox(By.xpath(searchBarFormXpath + "/input[contains(@class, 'input')]"));
    private final Button closeSearchBarBtn = new Button(By.xpath("//div[@class='site_search__close']"));
    private final Button countryFlagBtn = new Button(By.xpath("//div[@class='country_selector__dropdown show']"));

    public BaseHeaderComponent isLogoDisplayed() {
        getSoftAssert().assertTrue(logoLnk.isDisplayed(), "logo isn't displayed");
        info("Logo is displayed");
        return this;
    }

    public BaseHeaderComponent isHeaderDisplayed(){
        info("Check if page header is displayed");
        getSoftAssert().assertTrue(pageLabel.isDisplayed(), "Page header isn't displayed");
        return this;
    }

    public BaseHeaderComponent isSocialNetworkLinksDisplayed() {
        getSoftAssert().assertTrue(socialNetworkLnk.isDisplayed(), "Social Network Links isn't displayed");
        info("Social Network Links is displayed");
        return this;
    }

    public BaseHeaderComponent openCountrySwitcher() {
        info("Trying to click country switcher");
//        countrySwitcherBtn.waitForIsElementPresent();
        countrySwitcherBtn.click();
        info("Country switcher was clicked");
        return this;
    }

    public abstract BaseHeaderComponent getCountryOptions();
    public abstract BaseHeaderComponent selectMultiSite();
    public abstract BaseHeaderComponent verifyMegaMenu();
    public abstract BaseHeaderComponent verifySubMenuItems();

    public BaseHeaderComponent verifySearchButton(String searchBarTitleExpected) {
        info("Verify search button");
        getSoftAssert().assertTrue(searchBtn.isDisplayed(), "Search button isn't displayed");
        info("Search button is displayed");
        searchBtn.click();
        info("Verify search bar");
        getSoftAssert().assertTrue(searchBar.isDisplayed(), "Search bar isn't displayed");
        info("Search bar is displayed");
        searchBarTitle.waitUntilVisible();
        getSoftAssert().assertTrue(searchBarTitle.isDisplayed(), "Search bar title is absent");
        info("Search bar title is displayed");
        getSoftAssert().assertTrue(searchBarTitle.getText().contains(searchBarTitleExpected),
                "Wrong search bar title, the title is: " + searchBarTitle.getText());
        getSoftAssert().assertTrue(new Label(By.xpath(searchBarFormXpath)).isDisplayed(), "Search form isn't displayed");
        info("Search form is displayed");
        getSoftAssert().assertTrue(searchIcon.isDisplayed(), "Search icon isn't displayed");
        info("Search icon is displayed");
        getSoftAssert().assertTrue(searchInput.isDisplayed(), "Search input field isn't displayed");
        info("Search input field is displayed");
        getSoftAssert().assertFalse(searchInput.getAttribute("placeholder").isEmpty(), "Search placeholder is empty");
        info("Input field placeholder is: " + searchInput.getAttribute("placeholder"));
        closeSearchBarBtn.clickViaJS();
        info("Try to close search bar");
        getSoftAssert().assertTrue(new Label(By.xpath("//div[@class='site_search hidden']")).isDisplayed(), "Search bar isn't closed");
        info("Search bar is closed successfully");
        return this;
    }

    public BaseHeaderComponent verifySearchButton(List<String> searchBarTitleExpected) {
        info("Verify search button");
        getSoftAssert().assertTrue(searchBtn.isDisplayed(), "Search button isn't displayed");
        info("Search button is displayed");
        searchBtn.click();
        info("Verify search bar");
        getSoftAssert().assertTrue(searchBar.isDisplayed(), "Search bar isn't displayed");
        info("Search bar is displayed");
        searchBarTitle.waitUntilVisible();
        getSoftAssert().assertTrue(searchBarTitle.isDisplayed(), "Search bar title is absent");
        info("Search bar title is displayed");
        getSoftAssert().assertTrue(searchBarTitleExpected.stream().anyMatch(x -> searchBarTitle.getText().contains(x)),
                "Wrong search bar title, the title is: " + searchBarTitle.getText());
//        getSoftAssert().assertTrue(searchBarTitle.getText().contains(searchBarTitleExpected),
//                "Wrong search bar title, the title is: " + searchBarTitle.getText());
        getSoftAssert().assertTrue(new Label(By.xpath(searchBarFormXpath)).isDisplayed(), "Search form isn't displayed");
        info("Search form is displayed");
        getSoftAssert().assertTrue(searchIcon.isDisplayed(), "Search icon isn't displayed");
        info("Search icon is displayed");
        getSoftAssert().assertTrue(searchInput.isDisplayed(), "Search input field isn't displayed");
        info("Search input field is displayed");
        getSoftAssert().assertFalse(searchInput.getAttribute("placeholder").isEmpty(), "Search placeholder is empty");
        info("Input field placeholder is: " + searchInput.getAttribute("placeholder"));
        closeSearchBarBtn.clickViaJS();
        info("Try to close search bar");
        getSoftAssert().assertTrue(new Label(By.xpath("//div[@class='site_search hidden']")).isDisplayed(), "Search bar isn't closed");
        info("Search bar is closed successfully");
        return this;
    }

    public BaseHeaderComponent closeCountrySwitcher () {
//        countryFlagBtn.waitForIsElementPresent();
        pageLabel.click();
        info("Country switcher was closed");
        return this;
    }

}
