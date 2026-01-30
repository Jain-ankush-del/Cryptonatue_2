package framework.FE.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class Button extends BaseElement {

    public Button(By by) {
        super(by);
    }

    public Button(WebElement element) {
        super(element);
    }

    @Override
    public List<Button> returnElementsList() {
        ArrayList<Button> listOfButtons = new ArrayList<>();
        List<WebElement> elements = customFindElements(by);
        for (WebElement elementFromList : elements) {
            listOfButtons.add(
                    new Button(elementFromList));
        }
        return listOfButtons;
    }

}

