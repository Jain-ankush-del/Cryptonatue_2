package framework.FE.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

import static framework.Logger.info;


public class Label extends BaseElement {

    public Label(By by) {
        super(by);
    }

    public Label(WebElement element) {
        super(element);
    }

    @Override
    public List<Label> returnElementsList() {
        ArrayList<Label> listOfLabels = new ArrayList<>();
        List<WebElement> elements = customFindElements(by);
        for (WebElement elementFromList : elements) {
            listOfLabels.add(
                    new Label(elementFromList));
        }
        return listOfLabels;
    }
}
