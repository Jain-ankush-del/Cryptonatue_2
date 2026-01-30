package framework.FE.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class Image extends BaseElement {

    public Image(By by) {
        super(by);
    }

    public Image(WebElement element) {
        super(element);
    }

    @Override
    public List<Image> returnElementsList() {
        ArrayList<Image> listOfImages = new ArrayList<>();
        List<WebElement> elements = customFindElements(by);
        for (WebElement elementFromList : elements) {
            listOfImages.add(
                    new Image(elementFromList));
        }
        return listOfImages;
    }
}
