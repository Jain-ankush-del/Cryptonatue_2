package constants;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Objects;

public final class PageUrls {

    // Region SBS ------------------------------------------------------------------------------------------------------
    public static final URL SITEMAP_PAGE_SBS = resolveEnvForUri("safebettingsites.com/page-sitemap.xml");

    public static final URL BASE_PAGE_SBS = resolveEnvForUri("safebettingsites.com");

    public static final URL REVIEW_PAGE_SBS = resolveEnvForUri("safebettingsites.com/online-bookmakers/hollywoodbets-review/");

    public static final URL CONTACT_US_PAGE_SBS = resolveEnvForUri("safebettingsites.com/contact-us/");

    public static final URL POST_PAGE_SBS = resolveEnvForUri("safebettingsites.com/2022/05/25/manchester-citys-net-transfer-spending-since-2008-at-15b-more-than-doubles-that-of-chelsea/");

    public static final URL FULL_WIDTH_PAGE_SBS = resolveEnvForUri("safebettingsites.com/betting-offers/best-odds-guaranteed/");

    public static final URL DEFAULT_PAGE_SBS = resolveEnvForUri("safebettingsites.com/fast-withdrawals/");

    public static final URL SEARCH_RESULTS_PAGE_SBS = resolveEnvForUri("safebettingsites.com/?s=free");

    public static final URL COMPACT_CAMPAIGN_FILTER_PAGE_SBS = resolveEnvForUri("bitcoincasinos.com");

    public static final String STAGING_AUTH = "staging:staging@";


    // Region WETTE ----------------------------------------------------------------------------------------------------
    public static final URL BASE_PAGE_WETTE = resolveEnvForUri("wette.de");

    public static final URL REVIEW_PAGE_WETTE = resolveEnvForUri("wette.de/wettanbieter/powbet/bonus/");

    public static final URL DEFAULT_PAGE_WETTE = resolveEnvForUri("wette.de/sportwetten/dreiweg-wette/");

    //Region Cryptonaute
    public static final URL CONTACT_US_PAGE_CN = resolveEnvForUri("cryptonaute.fr/contactez-notre-equipe-commerciale/");

    public static final URL BASE_PAGE_CN = resolveEnvForUri("cryptonaute.fr");

    public static final URL BASE_AUTHOR_PAGE_CN = resolveEnvForUri("cryptonaute.fr/auteurs/emmanuel/");


    private static URL resolveEnvForUri(String uri) {
        final String ENV_PROPERTY = System.getProperty("env");
        final String PROTOCOL = "https://";
        final String ENVIRONMENT = Objects.equals(ENV_PROPERTY, "staging") ? STAGING_AUTH + "staging." : "www.";

        try {
            return new URL(PROTOCOL + ENVIRONMENT + uri);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    private PageUrls() {
    }
}
