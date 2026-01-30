package framework;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.List;

import static framework.EnvAnalyzer.createEnvAnalyzer;
import static framework.EnvAnalyzer.killEnvAnalyzer;
import static framework.Logger.error;
import static framework.SoftAssertService.*;
import static framework.FE.browser.BrowserService.*;
import static framework.data_provider.SitesProvider.getUnavailableSites;

@Listeners(TestListener.class)
public class BaseTest {

    @BeforeMethod()
    protected void beforeMethodsFrontEndSide(Method method) {
        createEnvAnalyzer().initEnv(method);
        createSoftAssert();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        killBrowserIfNotNull();
        killSoftAssert();
        killEnvAnalyzer();
    }

    @AfterSuite
    protected void logUnavailableSites() {
        List<URL> unavailableSites = getUnavailableSites();
        if (!unavailableSites.isEmpty()) {
            String errorMessage = "Unavailable sites are: " + unavailableSites;
            error(errorMessage);

            // For Slack post via Jenkins
            try (FileWriter writer = new FileWriter("jenkins_env.properties")) {
                writer.write("UNAVAILABLE_SITES=" + errorMessage.replaceAll("[\\[\\]]", "") + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    protected void killSoftAssert() {
        if (getSoftAssert() != null) {
            SoftAssertService.killSoftAssert();
        }
    }
}