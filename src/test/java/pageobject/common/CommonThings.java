package pageobject.common;

import framework.BE.BERequestHelper;
import framework.FE.BasePage;
import framework.FE.elements.Label;
import framework.utils.DateHelper;
import models.Status2FA;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;

import java.net.URL;
import java.time.LocalDateTime;
import java.util.*;
import java.util.logging.Level;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static framework.BE.BERequestHelper.getAndReturnObject;
import static framework.BE.Mapper.getJsonAsObject;
import static framework.BE.Mapper.getValueByKey;
import static framework.Logger.crit;
import static framework.Logger.info;
import static framework.PropertyReader.*;
import static framework.SoftAssertService.getSoftAssert;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;
import static framework.utils.MD5Converter.transformToMD5;

public class CommonThings extends BasePage {

    public static final String HOME_PAGE_PROPERTY = "home_page";

    public CommonThings(URL url) {
        super(url);
    }

    public CommonThings() {
    }

    List<String> allowedRobotsMetaItems = Arrays.asList("index", "follow");
    List<String> disallowedRobotsMetaItems = Arrays.asList("noindex", "nofollow");

    List<String> pluginsToValidate = Arrays.asList("advanced-custom-fields-pro", "all-in-one-wp-security-and-firewall", "auto-image-attributes-from-filename-with-bulk-updater",
            "brand-management-plugin", "brand-management-extended", "classic-editor", "contact-form-7", "duplicate-page", "cl-404-page-settings",
            "cl-breadcrumbs", "cl-bulk-migrate-content", "cl-country-flags-dropdown", "cl-extended-schema",
            "cl-faq-content", "cl-mega-menu", "cl-multisite-features", "cl-shortcodes", "cl-widgets",
            "imagify", "one-user-avatar", "permalink-manager", "permalink-manager-pro", "redirection", "redis-cache", "shortcode-for-current-date",
            "shortcodes-ultimate-custom", "svg-support", "table-of-contents-plus", "user-role-editor", "wp-security-audit-log",
            "wp-mail-smtp", "wp-mail-smtp-pro", "wp-rocket", "insert-headers-and-footers", "wordpress-seo");

    public void verifyMetaRobots() {
        Label META_TAG = new Label(By.xpath("//meta[@name='robots']"));
        info("Verifying meta tag of " + getOrCreateBrowser().getCurrentUrl());
        List<String> robotsContent = Arrays.asList(META_TAG.getAttribute("content").split(",", -1));
        info("Check content of the robots contain: " + allowedRobotsMetaItems);
        getSoftAssert().assertTrue(robotsContent.stream().anyMatch(allowedRobotsMetaItems::contains), "Content of the robots meta file doesn't contain: " + allowedRobotsMetaItems);
        info("Check content of the robots doesn't contain: " + disallowedRobotsMetaItems);
        getSoftAssert().assertFalse(robotsContent.stream().anyMatch(disallowedRobotsMetaItems::contains), "Content of the robots meta file contain not allowed items: " + disallowedRobotsMetaItems);
    }

    public void areConsoleErrorsPresent(String url) {
        LogEntries logEntries = getOrCreateBrowser().getLogs(LogType.BROWSER);
        List<LogEntry> errorLogs = logEntries.getAll()
                .stream()
                .filter(logEntry -> logEntry.getLevel().equals(Level.SEVERE))
                .collect(Collectors.toList());
        if (!errorLogs.isEmpty()) {
            for (LogEntry logEntry : logEntries) {
                getSoftAssert().fail("Error is " + logEntry.getMessage() + " on " + url);
            }
        }
    }

    public void verifyRobotsTxtFile(String domainName) {
        Label robotsTxtFileContainer = new Label(By.xpath("//pre"));
        info("Verifying robot.txt file of " + getOrCreateBrowser().getCurrentUrl());
        String actualRobotsTxt = robotsTxtFileContainer.getText().replaceAll(" ","");
        String expectedRobotsTxt = getSBSDomainData("robots_txt", domainName).replaceAll(" ", "");
        getSoftAssert().assertEquals(actualRobotsTxt, expectedRobotsTxt,
                "Wrong robots txt file of " + getOrCreateBrowser().getCurrentUrl());
    }

    public void verifyPluginsCount(String domainName) {
        info("Checking amount of installed plugins on the website "
                + getSBSDomainData(HOME_PAGE_PROPERTY, domainName));
        String actualPluginsCount = BERequestHelper.getAsString(getSBSDomainURL(HOME_PAGE_PROPERTY, domainName) + "wp-json/cl-qa-api/v1/installed-plugins-count");
        getSoftAssert().assertEquals(actualPluginsCount, getSBSDomainData("plugins_count", domainName),
                "Wrong amount of installed plugins on " + getSBSDomainData(HOME_PAGE_PROPERTY, domainName));
        info("There are: " + actualPluginsCount + " plugins count");
    }

    public void verifyFrontEndLink(String domainName) {
        info("Going to check Home Page link - is it return !500 status code. Current url is: " +
                getSBSDomainData(HOME_PAGE_PROPERTY, domainName));
        getSoftAssert().assertNotEquals(BERequestHelper.getAndReturnResponseStatusCode(getSBSDomainData(HOME_PAGE_PROPERTY, domainName)), (Integer) 500,
                "GET " + getSBSDomainData(HOME_PAGE_PROPERTY, domainName) + " returned 500 status code");
        info("Status code is: " + BERequestHelper.getAndReturnResponseStatusCode(getSBSDomainData(HOME_PAGE_PROPERTY, domainName)));
    }

    public void verifyImagifyPluginSettings(String domainName) {
        String imagifySettingsURL = getSBSDomainData(HOME_PAGE_PROPERTY, domainName) + "wp-json/cl-qa-api/v1/imagify-settings/";
        info("Checking Imagify plugin settings. Current URL is: " + imagifySettingsURL);

        String currentImagifyPluginResponse = BERequestHelper.getAsString(imagifySettingsURL);

        Set<String> expectedResponses = IntStream.rangeClosed(1, 8)
                .mapToObj(i -> getTestDataForBackEnd("imagify_settings_response_" + i, "imagify_plugin_response"))
                .collect(Collectors.toSet());

        boolean isResponseValid = expectedResponses.contains(currentImagifyPluginResponse);

        getSoftAssert().assertTrue(isResponseValid,
                "Unexpected response from " + imagifySettingsURL +
                        "\nExpected one of:\n" + String.join("\n", expectedResponses) +
                        "\nActual:\n" + currentImagifyPluginResponse);

        info(BERequestHelper.getAsPrettyString(imagifySettingsURL));
    }

    public void verifyInstalledPluginsActivity(String domainName) {
        String domain = getSBSDomainData(HOME_PAGE_PROPERTY, domainName).replaceAll("https://", "")
                .replaceAll("www.", "").replaceAll("/", "");
        String currentDate = DateHelper.getDateTimeInSpecifiedFormat(LocalDateTime.now(), "YYYYMMdd");
        String url = getSBSDomainData(HOME_PAGE_PROPERTY, domainName)
                + "wp-json/cl-qa-api/v1/plugins-with-status?token=" + transformToMD5(domain + currentDate);
        info(url);
        info("Verifying plugins state on " + getSBSDomainData(HOME_PAGE_PROPERTY, domainName));
        for (String plugin : pluginsToValidate) {
            JSONObject object;
            try {
                object = getJsonAsObject(url, plugin);
            } catch (JSONException | NullPointerException exception) {
                crit(plugin + " not found on " + getSBSDomainData(HOME_PAGE_PROPERTY, domainName));
                continue;
            }
            String actualPluginStatus = object.get("status").toString();
            if (!actualPluginStatus.equals("Network Activated") && !plugin.endsWith("-pro") && pluginsToValidate.contains(plugin + "-pro")) {
                actualPluginStatus = getValueByKey(url, plugin + "-pro", "status");
            }
            String litePluginVersion = plugin.substring(0, plugin.length() - 4);
            if (!actualPluginStatus.equals("Network Activated") && plugin.endsWith("-pro") && pluginsToValidate.contains(litePluginVersion)) {
                actualPluginStatus = getValueByKey(url, litePluginVersion, "status");
            }
            boolean isActive = actualPluginStatus.equals("Network Activated") || actualPluginStatus.equals("Activated");

            getSoftAssert().assertTrue(isActive, "Plugin " + getValueByKey(url, plugin, "name") +
                    " isn't active on " + getSBSDomainData(HOME_PAGE_PROPERTY, domainName));
        }
    }

    //15.04.25 May be useful on a later stages
    public void verifyTFAPluginSettings(String url) {
        info("Getting actual 2FA settings");
        Status2FA status2FAActual = getAndReturnObject(url, Status2FA.class);

        info("Verifying 2FA options on " + url);
        info("2FA settings were last updated by user with id " + status2FAActual.getLastUpdatedBy());

        // checking common settings
        getSoftAssert().assertNotNull(status2FAActual, "Object is null in Status2FA");
        getSoftAssert().assertEquals(status2FAActual.getEnableTotp(), "enable_totp");
        getSoftAssert().assertEquals(status2FAActual.getEnableEmail(), "false");
        getSoftAssert().assertEquals(status2FAActual.getBackupCodesEnabled(), "yes");
        getSoftAssert().assertEquals(status2FAActual.getGracePolicy(), "no-grace-period");
        getSoftAssert().assertEquals(status2FAActual.getEnableDestroySession(), "false");
        getSoftAssert().assertFalse(status2FAActual.getLastUpdatedBy().isEmpty(), "'Last updated by' doesn't have id");
        getSoftAssert().assertEquals(status2FAActual.getLimitAccess(), "false");
        getSoftAssert().assertEquals(status2FAActual.getHideRemoveButton(), "false");
        getSoftAssert().assertEquals(status2FAActual.getRedirectUserCustomPage(), "false");
        getSoftAssert().assertEquals(status2FAActual.getRedirectUserCustomPageGlobal(), "false");
        getSoftAssert().assertEquals(status2FAActual.getRedirectUserCustomPageGlobal(), "false");
        getSoftAssert().assertEquals(status2FAActual.getSuperadminsRoleAdd(), "no");
        getSoftAssert().assertEquals(status2FAActual.getSuperadminsRoleExclude(), "false");
        getSoftAssert().assertEquals(status2FAActual.getSpecifyEmailHotp(), "false");
        getSoftAssert().assertEquals(status2FAActual.getGracePolicyAfterExpireAction(), "configure-right-away");
        int includedSites = status2FAActual.getIncludedSites().length;
        getSoftAssert().assertEquals(includedSites, 0, "Included sites amount is " + includedSites);
        int enforcedRoles = status2FAActual.getEnforcedRoles().length;
        getSoftAssert().assertEquals(enforcedRoles, 0, "Enforced roles amount is: " + enforcedRoles);
        getSoftAssert().assertEquals(status2FAActual.getEnforcedUsers().length, 0);
        int excludedUsers = status2FAActual.getExcludedUsers().length;
        getSoftAssert().assertEquals(excludedUsers, 0, "Excluded users amount is: " + excludedUsers);
        int excludedRoles = status2FAActual.getExcludedRoles().length;
        getSoftAssert().assertEquals(excludedRoles, 0, "Excluded roles amount is: " + excludedRoles);
        int excludedSites = status2FAActual.getExcludedSites().length;
        getSoftAssert().assertEquals(excludedSites, 0, "Excluded sites amount is: " + excludedSites);
        String gracePeriod = status2FAActual.getGracePeriod();
        getSoftAssert().assertEquals(gracePeriod, "3", "Grace period value is: " + gracePeriod);
        String gracePeriodDominator = status2FAActual.getGracePeriodDenominator();
        getSoftAssert().assertEquals(gracePeriodDominator, "days", "Grace period dominator is: " + gracePeriodDominator);
        getSoftAssert().assertFalse(status2FAActual.getGracePeriodExpiryTime().isEmpty(),
                "'Grace period expiry time' is empty");
        getSoftAssert().assertEquals(status2FAActual.getEnforcementPolicy(), "all-users");

        // checking specific settings
        if (status2FAActual.getCreateCustomUserPage() != null) {
            getSoftAssert().assertEquals(status2FAActual.getCreateCustomUserPage(), "no");
        }
        if (status2FAActual.getCustomUserPageUrl() != null) {
            getSoftAssert().assertEquals(status2FAActual.getCustomUserPageUrl(), "");
        }
        if (status2FAActual.getCustomUserPageId() != null) {
            getSoftAssert().assertEquals(status2FAActual.getCustomUserPageId(), "");
        }
        if (status2FAActual.getSeparateMultisitePageUrl() != null) {
            getSoftAssert().assertEquals(status2FAActual.getSeparateMultisitePageUrl(), "");
        }
        if (status2FAActual.getGracePolicyNotificationShow() != null) {
            getSoftAssert().assertEquals(status2FAActual.getGracePolicyNotificationShow(), "after-login-notification");
        }
        if (status2FAActual.getPasswordReset2faShow() != null) {
            getSoftAssert().assertEquals(status2FAActual.getPasswordReset2faShow(), "false");
        }
    }
}
