import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.qameta.allure.Step;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.URL;
import java.time.Duration;

public class Setup {

    public static AndroidDriver driver;

    public static final String PACKAGE_ID = "com.google.android.calculator";

    @BeforeClass
    @Step("Setup Appium Driver")
    public void setup() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setPlatformName("Android");
        options.setPlatformVersion("16"); // ⚠️ change if needed

        options.setAppPackage(PACKAGE_ID);
        options.setAppActivity("com.android.calculator2.Calculator");

        options.setApp("/Users/anujsingh/IdeaProjects/Mobile-Calculator-Automation/calculator.apk");

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4725"),
                options
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}