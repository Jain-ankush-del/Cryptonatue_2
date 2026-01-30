package framework.FE.elements;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class Dropdown extends BaseElement {

    public Dropdown(By by) {
        super(by);
    }

    public Dropdown(WebElement element) {
        super(element);
    }
    public void selectByIndex(int index) {
        initElementIfNull();
        new WebDriverWait(driver, explicitWaitTimeOut)
                .until(x -> {
                        Select select = new Select(element);
                        highlightElement(driver, "green");
                        select.selectByIndex(index);
                        return true;
        });
    }

    @Override
    public List<Dropdown> returnElementsList() {
        ArrayList<Dropdown> listOfContainers = new ArrayList<>();
        List<WebElement> elements = customFindElements(by);
        for (WebElement elementFromList : elements) {
            listOfContainers.add(
                    new Dropdown(elementFromList));
        }
        return listOfContainers;
    }

}
