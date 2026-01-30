package pageobject.default_page;

import components.campaign_component.RightSidebar;
import components.offer.old_offer_view.OfferWithLikesAndClocks;
import framework.FE.BasePage;

import java.net.URL;

public class DefaultPage extends BasePage {
    public DefaultPage(URL url, String title) {
        super(url, title);
    }

    public RightSidebar getRightSideBar(){
        return new RightSidebar();
    }
}
