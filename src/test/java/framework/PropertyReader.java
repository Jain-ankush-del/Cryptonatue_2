package framework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Objects;
import java.util.Properties;

import static com.google.common.io.Resources.getResource;
import static constants.BrowserViews.DESKTOP_VIEW;
import static constants.BrowserViews.MOBILE_VIEW;
import static framework.EnvAnalyzer.browserView;
import static framework.Logger.crit;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class PropertyReader {

    public static final String ENV = System.getProperty("env");
    public static String TEST_DATA_PROPERTY_PATH;
    private static final String SBS_DESKTOP_DATA = "test_data/desktop_data/sbs_desktop_test_data.properties";
    private static final String WETTE_DESKTOP_DATA = "test_data/desktop_data/wette_desktop_test_data.properties";
    private static final String SBS_MOBILE_DATA = "test_data/mobile_data/sbs_mobile_test_data.properties";
    private static final String WETTE_MOBILE_DATA = "test_data/mobile_data/wette_mobile_test_data.properties";
    private static final String CONFIG_PATH = "configs/config.properties";
    private static final String SBS_DOMAIN_DATA_PATH = "sbs_domain_sites_resources/%s.properties";
    private static final String DOORWAY_DOMAIN_DATA_PATH = "doorway_domain_sites_resources/%s.properties";
    private static final String CRYPTO_DESKTOP_DATA = "test_data/desktop_data/CN_desktop_test_data.properties";


    public static String getResourcePath(String resourceName) {
        try {
            return getResource(resourceName).getPath();
        } catch (NullPointerException nullPointerException) {
            crit("Trying to get " + resourceName + " threw NullPointerException, check the path");
            return null;
        }
    }

    private static String getResourcePathDependsOnSite(String resourceName, String website) {
        try {
            return getResource(Objects.requireNonNull(String.format(resourceName, website))).getPath();
        } catch (NullPointerException nullPointerException) {
            crit("Trying to get " + resourceName + "for " + website + " threw NullPointerException, check the path and the site (it's in @Dataprovider)");
            return null;
        }
    }

    private static String getData(String propertyName, String propertyFile) {
        FileInputStream inputStream = null;
        try {
            inputStream = new FileInputStream(propertyFile);
        } catch (FileNotFoundException e) {
            crit(TEST_DATA_PROPERTY_PATH + " wasn't found throwing FileNotFoundException");
        } catch (NullPointerException nullPointerException) {
            crit(TEST_DATA_PROPERTY_PATH + " wasn't found throwing NullPointerException");
        }
        Properties property = new Properties();
        try {
            property.load(inputStream);
        } catch (NullPointerException nullPointerException) {
            crit("Property wasn't loaded because property.load throws NullPointerException, inputStream is: " + inputStream);
        } catch (IOException e) {
            crit(inputStream + " isn't valid to load the property");
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    crit(inputStream + " isn't valid to close the property");
                }
            }
        }
        try {
            return property.getProperty(propertyName);
        } catch (NullPointerException nullPointerException) {
            crit(propertyName + " is a resource name, which wasn't found in " + setTestDataPropertyFile());
            return null;
        }
    }

    public static URL getSBSDomainURL(String propertyName, String website) {
        try {
            return new URL(Objects.requireNonNull(
                    getData(propertyName, getResourcePathDependsOnSite(SBS_DOMAIN_DATA_PATH, website)),
                    String.format("Domain data could not be found for site [%s]", website)));
        } catch (MalformedURLException e) {
            crit("Can't get domain url, probably one of arguments are set wrong");
            return null;
        }
    }

    public static URL getSBSDomainURL(String propertyName, String website, String path) {
        try {
            return new URL(Objects.requireNonNull(
                    getData(propertyName, getResourcePathDependsOnSite(SBS_DOMAIN_DATA_PATH, website)),
                    String.format("Domain data could not be found for site [%s]", website + path))
                    + path);
        } catch (MalformedURLException e) {
            crit("Can't get domain url, probably one of arguments are set wrong");
            return null;
        }
    }

    public static URL getDoorwayDomainURL(String propertyName, String website) {
        try {
            return new URL(Objects.requireNonNull(
                    getData(propertyName, getResourcePathDependsOnSite(DOORWAY_DOMAIN_DATA_PATH, website)),
                    String.format("Domain data could not be found for site [%s]", website)));
        } catch (MalformedURLException e) {
            crit("Can't get domain url, probably one of arguments are set wrong");
            return null;
        }
    }

    public static String getSBSDomainData(String propertyName, String website) {
        return getData(propertyName, getResourcePathDependsOnSite(SBS_DOMAIN_DATA_PATH, website));
    }

    private static String setTestDataPropertyFile() {
        switch (browserView) {
            case DESKTOP_VIEW: {
                if (getOrCreateBrowser().getCurrentUrl().contains("safebettingsites"))
                    TEST_DATA_PROPERTY_PATH = getResourcePath(SBS_DESKTOP_DATA);
                else if (getOrCreateBrowser().getCurrentUrl().contains("cryptonaute"))
                TEST_DATA_PROPERTY_PATH = getResourcePath(CRYPTO_DESKTOP_DATA);
                else TEST_DATA_PROPERTY_PATH = getResourcePath(WETTE_DESKTOP_DATA);
                break;
            }
            case MOBILE_VIEW: {
                if (getOrCreateBrowser().getCurrentUrl().contains("safebettingsites"))
                    TEST_DATA_PROPERTY_PATH = getResourcePath(SBS_MOBILE_DATA);
                else TEST_DATA_PROPERTY_PATH = getResourcePath(WETTE_MOBILE_DATA);
                break;
            }
            default:
                throw new IllegalArgumentException(String.format("OS_NAME [%s] is not supported.", browserView));
        }
        return TEST_DATA_PROPERTY_PATH;
    }

    public static String getTestData(String testDataName) {
        return getData(testDataName, setTestDataPropertyFile());
    }

    public static String getTestDataForBackEnd(String testDataName, String fileName) {
        return getData(testDataName, getResourcePath("test_data/backend_data/" + fileName + ".properties"));
    }

    public static String getConfigData(String configName) {
        return getData(configName, getResourcePath(CONFIG_PATH));
    }
}
