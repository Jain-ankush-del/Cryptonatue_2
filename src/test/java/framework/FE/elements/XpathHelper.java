package framework.FE.elements;

import static constants.BrowserViews.MOBILE_VIEW;
import static framework.EnvAnalyzer.browserView;

public class XpathHelper {
    public static String modifyXpathIfMobile(String locator, String locatorPartToAdd){
        return browserView.equals(MOBILE_VIEW) ? String.format(locator, locatorPartToAdd) : String.format(locator, "");
    }

    public static String chooseLocatorDependsOnENV(String mobileLocator, String desktopLocator){
        return browserView.equals(MOBILE_VIEW) ? mobileLocator : desktopLocator;
    }
}
