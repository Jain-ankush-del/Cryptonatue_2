package framework.utils;

import framework.FE.BasePage;
import framework.FE.elements.Label;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;

import javax.net.ssl.HttpsURLConnection;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

import java.util.concurrent.*;
import java.util.stream.Collectors;

import static constants.RequestConstants.MOZILLA_HEADER;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;
import static framework.Logger.*;
import static framework.SoftAssertService.getSoftAssert;
import static org.apache.hc.core5.http.HttpHeaders.USER_AGENT;

public class LinkHelper {

    public void verifyBrokenLinks(String elementType, String xpathLocator, String attribute) {
        String currentPageUrl = getOrCreateBrowser().getCurrentUrl();
        Set<String> brokenLinks = new HashSet<>();
        int responseCode = -1;
        String urlString;
        URL url;
        HttpURLConnection huc;
        info("Page URL is: " + currentPageUrl);

        // Get list of elements by 'xpathLocator'
        List<Label> elements = new Label(By.xpath(xpathLocator)).returnElementsList();
        info(currentPageUrl + " includes " + elements.size() + " " + elementType);

        if (!elements.isEmpty()) {
            for (Label element : elements) {
                urlString = element.getAttribute(attribute);
                if (isInvalidUrl(urlString)) continue;

                try {
                    url = new URL(urlString);
                    if (url.getProtocol().equals("https")) {
                        huc = (HttpsURLConnection) url.openConnection();
                    } else {
                        huc = (HttpURLConnection) url.openConnection();
                    }

                    huc.setInstanceFollowRedirects(false);
                    huc.setRequestMethod("HEAD");
                    huc.setConnectTimeout(5000);
                    huc.setRequestProperty(USER_AGENT, MOZILLA_HEADER);
                    huc.connect();
                    responseCode = huc.getResponseCode();
                    info("Current url is: " + urlString + " received " + responseCode + " status code");

                } catch (IOException e) {
                    error(String.format("URL [%s] was not verified on page [%s]", urlString, currentPageUrl));
                }

                // Check the response code
                if (isBrokenResponse(responseCode)) {
                    brokenLinks.add(formatBrokenElementMessage(urlString, elementType, responseCode, currentPageUrl));
                }
            }
            // Assert broken elements
            getSoftAssert().assertTrue(brokenLinks.isEmpty(),
                    "Broken " + elementType.toUpperCase() + "s are: " + brokenLinks);
        }
    }

    public void verifyBrokenLinksParallel(Set<String> links) {
        String currentPageUrl = getOrCreateBrowser().getCurrentUrl();
        Set<String> brokenLinks = ConcurrentHashMap.newKeySet();
        int maxThreads = Math.max(1, Math.min(3, Runtime.getRuntime().availableProcessors() * 2));
        ExecutorService executor = Executors.newFixedThreadPool(maxThreads);

        List<Callable<Void>> tasks = links.stream()
                .filter(link -> !isInvalidUrl(link))
                .map(link -> (Callable<Void>) () -> {
                    try {
                        URL url = new URL(link);
                        HttpURLConnection huc = (HttpURLConnection) url.openConnection();
                        huc.setInstanceFollowRedirects(false);
                        huc.setRequestMethod("HEAD");
                        huc.setConnectTimeout(3000);
                        huc.setReadTimeout(3000);
                        huc.connect();
                        int responseCode = huc.getResponseCode();
                        info("Current url is: " + link + " received " + responseCode + " status code");

                        if (isBrokenResponse(responseCode)) {
                            brokenLinks.add(formatBrokenElementMessage(link, "link", responseCode, currentPageUrl));
                        }
                    } catch (IOException e) {
                        error(String.format("URL [%s] was not verified on page [%s]", link, currentPageUrl));
                    }
                    return null;
                })
                .collect(Collectors.toList());

        try {
            executor.invokeAll(tasks);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            error("Task execution interrupted");
        } finally {
            executor.shutdown();
        }

        // Assert broken elements
        getSoftAssert().assertTrue(brokenLinks.isEmpty(), "Broken link(s) are: " + brokenLinks);
    }

    public void verifyBrokenLinks(Set<String> links) {
        String currentPageUrl = getOrCreateBrowser().getCurrentUrl();
        Set<String> brokenLinks = new HashSet<>();
        int responseCode;
        URL url;
        HttpURLConnection huc;

        info("Page URL is: " + currentPageUrl);
        info(currentPageUrl + " includes " + links.size() + " links");

        for (String link : links) {
            if (isInvalidUrl(link)) continue;

            try {
                url = new URL(link);
                if (url.getProtocol().equals("https")) {
                    huc = (HttpsURLConnection) url.openConnection();
                } else {
                    huc = (HttpURLConnection) url.openConnection();
                }

                huc.setInstanceFollowRedirects(false);
                huc.setRequestMethod("HEAD");
                huc.connect();
                responseCode = huc.getResponseCode();
                info("Current url is: " + link + " received " + responseCode + " status code");

            } catch (IOException e) {
                error(String.format("URL [%s] was not verified on page [%s]", link, currentPageUrl));
                throw new RuntimeException(e);
            }

            // Check the response code
            if (isBrokenResponse(responseCode)) {
                brokenLinks.add(formatBrokenElementMessage(link, "link", responseCode, currentPageUrl));
            }
        }
        // Assert broken elements
        getSoftAssert().assertTrue(brokenLinks.isEmpty(),
                "Broken link(s) are: " + brokenLinks);
    }

    public static void verifyBrokenLinksLightParallel(Set<String> links, String pageUrl) {
        Set<String> brokenLinks = ConcurrentHashMap.newKeySet();
        ExecutorService executor = Executors.newFixedThreadPool(10);
        List<Future<?>> futures = new ArrayList<>();

        for (String link : links) {
            if (isInvalidUrl(link)) continue;

            futures.add(executor.submit(() -> {
                try {
                    URL url = new URL(link);
                    HttpURLConnection huc = (HttpURLConnection) url.openConnection();
                    if (url.getProtocol().equalsIgnoreCase("https")) {
                        huc = (HttpsURLConnection) url.openConnection();
                    }
                    huc.setInstanceFollowRedirects(false);
                    huc.setConnectTimeout(5000);
                    huc.setRequestProperty(USER_AGENT, MOZILLA_HEADER);
                    huc.setRequestMethod("HEAD");
                    huc.connect();

                    int responseCode = huc.getResponseCode();
                    if (isBrokenResponse(responseCode)) {

                        brokenLinks.add(formatBrokenElementMessage(link, "link", responseCode, pageUrl));

                    } else {
                        log("OK: " + link + " -> " + responseCode);
                    }

                } catch (IOException e) {
                    error(String.format("URL [%s] was not verified", link));
                    brokenLinks.add(formatBrokenElementMessage(link, "link", 0, pageUrl));
                }
            }));
        }

        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        executor.shutdown();

        // Assert broken elements
        getSoftAssert().assertTrue(brokenLinks.isEmpty(),
                "Broken link(s) are: " + brokenLinks);
    }

    private static String formatBrokenElementMessage(String url, String elementType, int responseCode, String pageUrl) {
        return url + " is a broken " + elementType + " - returned " + responseCode +
                " status code. Found at " + pageUrl + ";\n";
    }

    public static Set<String> getUniqueLinks(List<String> urls, String xpathLocator, String attribute) {
        Set<String> uniqueLinks = urls.parallelStream()
                .map(url -> {
                    new BasePage(url);
                    try {
                        return new Label(By.xpath(xpathLocator)).returnElementsList();
                    } catch (Exception e) {
                        error("Can't get elements from [" + url + "]: " + e.getMessage());
                        return Collections.<Label>emptyList();
                    }
                })
                .flatMap(List::stream)
                .map(element -> element.getAttribute(attribute))
                .filter(StringUtils::isNotEmpty)
                .collect(Collectors.toSet());

        info(String.format("Domain [%s]. Unique links count is: %d", urls.get(0), uniqueLinks.size()));

        return uniqueLinks;
    }

    public static Set<String> getUniqueLinksFromPage(String pageUrl, String xpathLocator, String attribute) {
        Set<String> uniqueLinks;

        try {
            new BasePage(pageUrl);
            List<Label> elements = new Label(By.xpath(xpathLocator)).returnElementsList();

            uniqueLinks = elements.stream()
                    .map(element -> element.getAttribute(attribute))
                    .filter(StringUtils::isNotEmpty)
                    .collect(Collectors.toSet());

            info(String.format("Domain [%s]. Unique links count is: %d", pageUrl, uniqueLinks.size()));
        } catch (Exception e) {
            error("Can't process page [" + pageUrl + "]: " + e.getMessage());
            return Collections.emptySet();
        }

        return uniqueLinks;
    }

    public static List<String> getMax10Links(List<String> links) {
        if (links == null || links.isEmpty()) {
            return Collections.emptyList();
        }

        List<String> linkList = new ArrayList<>(links);
        String homePage = linkList.get(0);

        List<String> remaining = new ArrayList<>(linkList);
        remaining.remove(homePage);
        Collections.shuffle(remaining);

        List<String> result = new ArrayList<>();
        result.add(homePage);
        result.addAll(remaining.stream()
                .limit(9)
                .collect(Collectors.toList()));

        info("Domain " + homePage);
        info(result.size() + " out of " + links.size() + " pages will be checked.");

        return result;
    }

    private static boolean isInvalidUrl(String url) {
        return url == null || !url.matches("(https?://)?([a-zA-Z0-9.-]+)\\.([a-zA-Z]{2,6})(/[^\\s]*)?");
    }

    private static boolean isBrokenResponse(int responseCode) {
        return responseCode >= 400 && responseCode != 403 && responseCode != 429
                && responseCode != 999 && responseCode != 405 && responseCode != 503;
    }
}
