package pageobject.homepage;

import components.*;
import framework.FE.BasePage;

import java.net.URL;

public class HomePage extends BasePage {
    public HomePage(URL url, String title){
        super(url, title);
    }

    public LatestBettingNewsComponent getLatestBettingNewsComponent(){
        return new LatestBettingNewsComponent();
    }

    public WhyTrustComponent getWhyTrustComponent(){
        return new WhyTrustComponent();
    }

    public HeroBannerComponent getHeroBannerComponent(){
        return new HeroBannerComponent();
    }

    public ExploreSectionComponent getExploreSectionComponent(){
        return new ExploreSectionComponent();
    }

    public ShowMoreComponent getShowMoreComponent(){
        return new ShowMoreComponent();
    }
}
