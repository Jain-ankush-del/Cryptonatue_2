package framework.FE.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class Container extends BaseElement {

    public Container(By by) {
        super(by);
    }

    public Container(WebElement element) {
        super(element);
    }

    @Override
    public List<Container> returnElementsList() {
        ArrayList<Container> listOfContainers = new ArrayList<>();
        List<WebElement> elements = customFindElements(by);
        for (WebElement elementFromList : elements) {
            listOfContainers.add(
                    new Container(elementFromList));
        }
        return listOfContainers;
    }
}
