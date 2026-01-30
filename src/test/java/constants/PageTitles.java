package constants;

import java.time.LocalDate;

import static java.time.format.TextStyle.FULL;
import static java.util.Locale.ENGLISH;

public final class PageTitles {

    public static final String BASE_TITLE_SBS = String.format("Best New Betting Sites UK %d: Top Online Bookmakers",
            getCurrentYear());

    public static final String REVIEW_TITLE_SBS = String.format("Hollywoodbets UK Review %s %d – Up To £30 Back As Free Bets",
            getCurrentMonth(), getCurrentYear());

    public static final String DEFAULT_TITLE_WETTE = String.format("Beste Sportwetten Online %d: Auf Sport Online Wetten",
            getCurrentYear());

    public static final String BASE_TITLE_WETTE = String.format("Beste Internet Wetten %d: Anbieter Für Wetten Im Internet",
            getCurrentYear());

    public static final String FULL_WIDTH_TITLE_SBS = String.format("UK’S Top Best Odds Guaranteed Betting Sites %d",
            getCurrentYear());

    public static final String COMPACT_CAMPAIGN_FILTER_TITLE = String.format("Best Bitcoin Casino – Compare The Top 15+ Crypto Casinos In The World %d",
            getCurrentYear());

    public static final String REVIEW_TITLE_WETTE = String.format("Powbet Bonus Code & Neukundenbonus %d Powbet Promo Code",
            getCurrentYear());

    public static final String CONTACT_US_TITLE = "Contact Us";

    public static final String POST_TITLE = "Manchester City’S Net Transfer Spending Since 2008 At $1.5B More Than Doubles That Of Chelsea";

    public static final String DEFAULT_TITLE_SBS = "Fast Withdrawal Betting Sites In The UK";

    //Cryptonaute
    public static final String CONTACT_US_TITLE_CN = "Contactez notre équipe commerciale";
    public static final String AUTHOR_TITLE_CN = "Articles écrits par Emmanuel Mounier";


    private static int getCurrentYear() {
        return LocalDate.now().getYear();
    }

    private static String getCurrentMonth() {
        return LocalDate.now().getMonth().getDisplayName(FULL, ENGLISH);
    }

    private PageTitles() {
    }
}
