package framework;

import framework.annotations.Desktop;
import framework.annotations.Mobile;

import java.lang.reflect.Method;

import static constants.BrowserViews.DESKTOP_VIEW;
import static constants.BrowserViews.MOBILE_VIEW;
import static framework.FE.BasePage.isMobile;
import static framework.FE.browser.BrowserService.getOrCreateBrowser;
import static framework.Logger.info;

public class EnvAnalyzer {

    public static String browserView;

    private static final ThreadLocal<EnvAnalyzer> ENV_ANALYZER = new ThreadLocal<>();

    public void initEnv(Method method) {
        info("Starting initialize env");
        browserView = method.isAnnotationPresent(Mobile.class) ? MOBILE_VIEW : DESKTOP_VIEW;
        isMobile = method.isAnnotationPresent(Mobile.class);

        if (method.isAnnotationPresent(Desktop.class) || method.isAnnotationPresent(Mobile.class)) {
            getOrCreateBrowser().maximize();
        }
        info("Env init ended");
    }

    public static EnvAnalyzer createEnvAnalyzer() {
        EnvAnalyzer envAnalyzer = ENV_ANALYZER.get();
        if (envAnalyzer == null) {
            envAnalyzer = new EnvAnalyzer();
            ENV_ANALYZER.set(envAnalyzer);
        }
        return envAnalyzer;
    }

    public static void killEnvAnalyzer() {
        ENV_ANALYZER.remove();
    }
}
