package framework;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.util.concurrent.TimeUnit;

import static framework.FE.browser.BrowserService.getBrowser;
import static framework.Logger.info;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;

public class TestListener implements ITestListener {

    public void onTestStart(ITestResult iTestResult) {
        info((String.format("============ STARTING TEST %s ============", iTestResult.getName())));
    }

    public void onTestSuccess(ITestResult iTestResult) {
        info(String.format("============ FINISHED TEST %s Duration: %ss ============", iTestResult.getName(),
                getExecutionTime(iTestResult)));
    }

    public void onTestFailure(ITestResult iTestResult) {
        info(String.format("============ FAILED TEST %s Duration: %ss ============", iTestResult.getName(),
                getExecutionTime(iTestResult)));
        if (getBrowser() != null) {
            byte[] screenshot = getBrowser().getScreenshot();

            // 4. Прикрепляем скриншот к отчету Allure
            // "Screenshot on Failure" - это название вложения в отчете
            Allure.addAttachment("Screenshot on Failure", new ByteArrayInputStream(screenshot));
//        takeScreenshot(iTestResult);
        }
    }

    public void onTestSkipped(ITestResult iTestResult) {
        info(String.format("============ SKIPPING TEST %s ============", iTestResult.getName()));
    }

//    @Attachment(value = "Screen", type = "image/png")
//    private static byte[] takeScreenshot(ITestResult iTestResult) {
//
//    }
//        else return null;
//    }

    private long getExecutionTime(ITestResult iTestResult) {
        return TimeUnit.MILLISECONDS.toSeconds(iTestResult.getEndMillis() - iTestResult.getStartMillis());
    }
}
