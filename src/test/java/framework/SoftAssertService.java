package framework;

import org.testng.asserts.SoftAssert;

public class SoftAssertService {

    private static final ThreadLocal<SoftAssert> SOFT_ASSERT_CONTAINER = new ThreadLocal<>();

    public static SoftAssert getSoftAssert() {
        return SOFT_ASSERT_CONTAINER.get();
    }



    public static SoftAssert createSoftAssert() {
        SoftAssert softAssert = SOFT_ASSERT_CONTAINER.get();
        if (softAssert == null) {
            softAssert = new SoftAssert();
            SOFT_ASSERT_CONTAINER.set(softAssert);
        }
        return softAssert;
    }

    public static void killSoftAssert() {
        SOFT_ASSERT_CONTAINER.remove();
    }
}
