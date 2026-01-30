package framework.utils;

import framework.BE.BERequestHelper;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static framework.Logger.info;
import static framework.PropertyReader.getDoorwayDomainURL;
import static framework.PropertyReader.getSBSDomainURL;
import static framework.SoftAssertService.getSoftAssert;
import static pageobject.common.CommonThings.HOME_PAGE_PROPERTY;

public class UrlHelper {

    private static final String PAGE_SITEMAP = "page-sitemap.xml";

    public static void verifyStringsOccurrenceCount(String url, List<String> stringsToSearch) {
        stringsToSearch.forEach(str -> {
            int count = getCountOfStringsOnWebsite(url, str);
            info(String.format("Checking occurrence of '%s' on the page %s", str, url));

            getSoftAssert().assertEquals(count, 0,
                    String.format("Page %s contains %d occurrence of '%s'", url, count, str));
        });
    }

    public String getRandomPageUrlFromSiteMap(String domainName, boolean isSbsSite) {
        // get random page except 1st (as 1st page is a home page)
        List<String> urls = getAllPageUrlsFromSiteMap(domainName, isSbsSite);
        int randomNumber = new Random().nextInt(urls.size() - 1) + 1;
        return urls.get(randomNumber);
    }

    public static List<String> getAllPageUrlsFromSiteMap(String domainName, boolean isSbsSite) {
        URL domainUrl;

        if (isSbsSite) {
            domainUrl = getSBSDomainURL(HOME_PAGE_PROPERTY, domainName);
        } else {
            domainUrl = getDoorwayDomainURL(HOME_PAGE_PROPERTY, domainName);
        }

        String siteMapUrl = domainUrl + PAGE_SITEMAP;
        String sitemapContent = BERequestHelper.getAsString(siteMapUrl);
        info("Getting page URLs from " + siteMapUrl);
        List<String> urlList = new ArrayList<>();

        String[] pageUrlNodes = sitemapContent.split("<loc>");
        for (int i = 1; i < pageUrlNodes.length; i++) {
            urlList.add(pageUrlNodes[i].split("</loc>")[0].trim());
        }
        return urlList;
    }

    private static int getCountOfStringsOnWebsite(String url, String stringToSearch) {
        String pageContent = BERequestHelper.getAsString(url);
        int count = 0;

        while (pageContent.contains(stringToSearch) /*&& !pageContent.contains("malaysia")*/) {
            count++;
            pageContent = pageContent
                    .substring(pageContent.indexOf(stringToSearch) + stringToSearch.length());
        }
        return count;
    }
}
