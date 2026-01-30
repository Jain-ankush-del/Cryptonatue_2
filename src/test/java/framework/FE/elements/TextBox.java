package framework.FE.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;


public class TextBox extends BaseElement {

    public TextBox(By by) {
        super(by);
    }

    public TextBox(WebElement element) {
        super(element);
    }

    @Override
    protected List<TextBox> returnElementsList() {
        ArrayList<TextBox> listOfTextBoxes = new ArrayList<>();
        List<WebElement> elements = customFindElements(by);
        for (WebElement elementFromList : elements) {
            listOfTextBoxes.add(
                    new TextBox(
                           elementFromList));
        }
        return listOfTextBoxes;
    }
}
