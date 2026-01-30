package framework;

import io.qameta.allure.Step;
import org.testng.Reporter;

import java.time.LocalDateTime;
import java.util.List;

import static framework.FE.browser.BrowserService.BROWSER_CONTAINER;
import static framework.SoftAssertService.getSoftAssert;
import static framework.utils.DateHelper.getDateTimeInSpecifiedFormat;
import static framework.utils.DateHelper.getDateTimeInSpecifiedFormat;

public class Logger extends org.testng.Reporter {

    private static final String FORMAT = "HH:mm:ss.SSS";

    @Step("{0}")
    public static void info(List<String> message) {
        String time = getDateTimeInSpecifiedFormat(LocalDateTime.now(), FORMAT);
        Reporter.log(time + " LOG - " + Thread.currentThread().getName() + " " + message, true);
    }

    @Step("{0}")
    public static void info(String message) {
        String time = getDateTimeInSpecifiedFormat(LocalDateTime.now(), FORMAT);
        Reporter.log(time + " LOG - " + Thread.currentThread().getName() + " " + message, true);
    }

    @Step("MINOR ERROR : {0}")
    public static void error(String message) {
        String time = getDateTimeInSpecifiedFormat(LocalDateTime.now(), FORMAT);
        Reporter.log(time + " ERROR - " + Thread.currentThread().getName() + " " + message, true);
    }

    @Step("CRITICAL ERROR : {0}")
    public static void crit(String message) {
        String time = getDateTimeInSpecifiedFormat(LocalDateTime.now(), FORMAT);
        Reporter.log(time + " CRITICAL ERROR - " + Thread.currentThread().getName() + " " + message, true);
        getSoftAssert().fail(message);
    }

}
