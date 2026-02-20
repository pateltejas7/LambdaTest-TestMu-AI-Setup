package utils;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

public class DriverFactory {

    public static WebDriver driver;

    public static void initDriver() {

        try {
            DesiredCapabilities caps = new DesiredCapabilities();

            // Browser Capabilities
            caps.setCapability("browserName", "Chrome");
            caps.setCapability("browserVersion", "latest");

            // OS Capabilities
            caps.setCapability("platformName", "Windows 11");



            // LambdaTest specific options
            Map<String, Object> ltOptions = new HashMap<>();
            ltOptions.put("username", "pateltejas799");
            ltOptions.put("accessKey", "ATuZDZfwrAqfQT73s9wvlRXlcJ2QSZ80lm089jk4pZKdrM2SaN");
            ltOptions.put("build", "Test Demo Onshore");
            ltOptions.put("name", "Login Test");
            ltOptions.put("video", true);
            ltOptions.put("console", true);
            ltOptions.put("network", true);
            ltOptions.put("performance", true);
            ltOptions.put("testMu", true);
            ltOptions.put("autoHeal", true);

            caps.setCapability("LT:Options", ltOptions);
            driver = new RemoteWebDriver(
                    new URL("https://@hub.lambdatest.com/wd/hub"),
                    caps);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
