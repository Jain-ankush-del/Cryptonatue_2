package framework.FE.elements;

import framework.FE.JavaScript;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.MoveTargetOutOfBoundsException;
import org.openqa.selenium.support.ui.*;

import java.util.List;
import java.util.stream.Collectors;

import static framework.FE.browser.BrowserService.getBrowser;
import static framework.Logger.*;
import static framework.PropertyReader.getConfigData;

public abstract class BaseElement {
    protected WebElement element;
    protected List<WebElement> elements;
    protected By by;
    protected String name;
    protected WebDriver driver;
    protected final Long explicitWaitTimeOut = Long.parseLong(getConfigData("explicit_wait"));

    public BaseElement(By by) {
        driver = getBrowser().getDriver();
        this.by = by;
    }

    public BaseElement(WebElement element) {
        driver = getBrowser().getDriver();
        this.element = element;
    }


    public String getPseudoElementCssValue(String pseudoElementName, String cssName) {
        initElementIfNull();
        return ((JavascriptExecutor) driver)
                .executeScript("return window.getComputedStyle(arguments[0],'" + pseudoElementName + "')" +
                        ".getPropertyValue('" + cssName + "')", element).toString();
    }

    public Boolean areElementsContainEmptyText() {
        return returnElementsList().stream().map(BaseElement::getText)
                .collect(Collectors.toList()).stream().allMatch(String::isEmpty);
    }

    public List<String> getAllElementsText() {
        return returnElementsList().stream().map(BaseElement::getText).collect(Collectors.toList());
    }

    public Boolean areAllElementsTextContains(List<String> textToCompare) {
        return returnElementsList().stream().map(BaseElement::getText).allMatch(textToCompare::contains);
    }

    public Boolean areAllElementsTextContains(String textToCompare) {
        return returnElementsList().stream().map(BaseElement::getText).collect(Collectors.toList())
                .stream().allMatch(text -> text.contains(textToCompare));
    }

    public List<String> getAllAttributes(String attribute) {
        return returnElementsList().stream().map(element -> element.getAttribute(attribute)).collect(Collectors.toList());
    }

    public Boolean areAllElementsAttributesContains(String attribute, List<String> expectedAttribute) {
        return expectedAttribute.containsAll(returnElementsList().stream().map(element -> element.getAttribute(attribute)).collect(Collectors.toList()));
    }

    public Boolean areAllElementsAttributesContains(String attribute, String expectedAttribute) {
        return returnElementsList().stream().map(element -> element.getAttribute(attribute)).collect(Collectors.toList())
                .stream().allMatch(attr -> attr.contains(expectedAttribute));
    }

    public Boolean areAllElementsAttributesEqualsTo(String attribute, String expectedAttribute) {
        return returnElementsList().stream().map(element -> element.getAttribute(attribute)).collect(Collectors.toList())
                .stream().allMatch(attr -> attr.equals(expectedAttribute));
    }

    public List<String> getAllCssValues(String cssValue) {
        return returnElementsList().stream().map(element -> element.getCSSValue(cssValue)).collect(Collectors.toList());
    }

    public Boolean areAllElementsCSSValueEqualsTo(String cssValue, String expectedValue) {
        return returnElementsList().stream().map(element -> element.getCSSValue(cssValue)).collect(Collectors.toList())
                .stream().allMatch(css -> css.equals(expectedValue));
    }

    public Boolean areAllElementsCSSValueContains(String cssValue, String expectedValue) {
        return returnElementsList().stream().map(element -> element.getCSSValue(cssValue)).collect(Collectors.toList())
                .stream().allMatch(css -> css.contains(expectedValue));
    }

    public Boolean areAllElementsDisplayed() {
        return returnElementsList().stream().allMatch(BaseElement::isDisplayed);
    }

    public void scrollIntoView() {
        initElementIfNull();
        new WebDriverWait(driver, explicitWaitTimeOut)
                .until(x -> {
                    ((JavascriptExecutor) driver)
                            .executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", element);
                    return isInViewPort();
                });
    }

    public void waitUntilVisible() {
        initElementIfNull();
        new WebDriverWait(driver, explicitWaitTimeOut)
                .until(ExpectedConditions.visibilityOf(customFindElement(by)));
    }

    public void waitUntilInViewport() {
        initElementIfNull();
        new WebDriverWait(driver, explicitWaitTimeOut)
                .until(Boolean -> isInViewPort());
    }

    protected abstract List<? extends BaseElement> returnElementsList();

    public Boolean isInViewPort() {
        initElementIfNull();
        return (Boolean)
                ((JavascriptExecutor) driver).executeScript(JavaScript.IS_ELEMENT_IN_VIEWPORT.getScript(), element);
    }

    public WebElement customFindElement(By by) {
        try {
            new WebDriverWait(driver, explicitWaitTimeOut)
                    .ignoring(StaleElementReferenceException.class)
                    .until(x -> {
                                if (element == null) element = driver.findElement(by);
                                return element != null;
                            }
                    );
            return element;
        } catch (Exception e) {
//            crit(by + " wasn't found after " + explicitWaitTimeOut + " seconds because of " + e.getClass());
            throw new NoSuchElementException(by + " wasn't found after " + explicitWaitTimeOut + " seconds");
        }
    }

    public List<WebElement> customFindElements(By by) {
        new WebDriverWait(driver, explicitWaitTimeOut)
                .until(x -> {
                            elements = driver.findElements(by);
                            return elements != null;
                        }
                );
        return elements;
    }

    public void sendKeys(String sendKeys) {
        initElementIfNull();
        new WebDriverWait(driver, explicitWaitTimeOut)
                .ignoring(ElementNotInteractableException.class)
                .until(x -> {
                    if (isDisplayed()) {
                        element.sendKeys(sendKeys);
                        return true;
                    }
                    return false;
                });
    }

    public boolean isDisplayed() {
        initElementIfNull();
        scrollIntoView();
        new WebDriverWait(driver, explicitWaitTimeOut)
                .until(ExpectedConditions.visibilityOf(element));
        highlightElement(driver, "pink");
        return element.isDisplayed();
    }

    public void click() {
        initElementIfNull();
        new WebDriverWait(driver, explicitWaitTimeOut)
                .ignoring(ElementClickInterceptedException.class)
                .ignoring(ElementNotInteractableException.class)
                .until(x -> {
                    if (isDisplayed()) {
                        highlightElement(driver, "yellow");
                        element.click();
                        return true;
                    }
                    return false;
                });
    }

    public void clickViaJS() {
        initElementIfNull();
        new WebDriverWait(driver, explicitWaitTimeOut)
                .ignoring(ElementClickInterceptedException.class)
                .ignoring(ElementNotInteractableException.class)
                .until(x -> {
                    if (isDisplayed()) {
                        scrollIntoView();
                        highlightElement(driver, "blue");
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                        return true;
                    }
                    return false;
                });
    }

    public String getText() {
        initElementIfNull();
        return element.getText();
    }

    public void moveToElement() {
        initElementIfNull();
        highlightElement(driver, "red");
        new WebDriverWait(driver, explicitWaitTimeOut)
                .ignoring(MoveTargetOutOfBoundsException.class)
                .until(x -> {
                    if (isDisplayed()) {
                        scrollIntoView();
                        new Actions(driver).moveToElement(element).build().perform();
                        return true;
                    }
                    return false;
                });
    }

    public String getAttribute(String attribute) {
        initElementIfNull();
        int attempts = 2;
        while (attempts > 0) {
            try {
                String attributeValue = element.getAttribute(attribute);
                if (attributeValue != null && !attributeValue.isEmpty()) {
                    return attributeValue;
                }
                error("CSS value " + attribute + " of element " + by + " is null or empty");
                return null;
            } catch (StaleElementReferenceException e) {
                attempts--;
                error("StaleElementReferenceException, attempts left: " + attempts);
                initElementIfNull();
            }
        }
        error("Can't get attribute " + attribute + " after several attempts");
        return null;
    }

    public String getCSSValue(String value) {
        initElementIfNull();
        String cssValue = element.getCssValue(value);
        if (cssValue != null && !cssValue.isEmpty()) {
            return cssValue;
        }
        error("CSS value" + value + " of element " + by + " is null or empty");
        return null;
    }

    protected void highlightElement(WebDriver driver, String borderStyle) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.border='" + borderStyle + "'", element);
    }

    protected void initElementIfNull(){
        if (element == null) element = customFindElement(by);
    }

    public boolean isPresent() {
        try {
            new WebDriverWait(driver, explicitWaitTimeOut)
                    .until(ExpectedConditions.presenceOfElementLocated(by));
        } catch (TimeoutException e) {
            return false;
        }
        return true;
    }
}
