package org.example.stepDefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Hooks — Cucumber lifecycle hooks for browser setup and teardown.
 *
 * @Before  : Initializes the WebDriver (Chrome), maximizes the window,
 *            sets implicit wait, navigates to the Saucedemo base URL,
 *            and logs environment info to the Allure report.
 * @After   : Captures a screenshot if the scenario FAILED (attached to Allure),
 *            then quits the WebDriver instance to ensure a clean state.
 *
 * No Thread.sleep() is used — all synchronization relies on explicit waits
 * in the Page Object classes and Step Definitions.
 */
public class Hooks {

    // ------------------------------------------------------------------
    // Static WebDriver instance — shared across all Page Objects and Step Definitions
    // ------------------------------------------------------------------
    private static WebDriver driver;

    /**
     * Returns the shared WebDriver instance.
     * Used by Page Object classes and Step Definitions to access the browser.
     *
     * @return the current WebDriver instance
     */
    public static WebDriver getDriver() {
        return driver;
    }

    /**
     * Setup hook — runs before every scenario.
     * Initializes Chrome WebDriver, maximizes the window,
     * sets implicit wait timeout, and navigates to the Saucedemo login page.
     * Also logs environment information to the Allure report.
     */
    @Before(order = 1)
    public static void openBrowser() {
        // Configure Chrome options — use incognito to eliminate password popups
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");

        // Disable the "Chrome is being controlled by automated software" banner
        options.setExperimentalOption("excludeSwitches", java.util.List.of("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);

        // Initialize the ChromeDriver
        driver = new ChromeDriver(options);

        // Set implicit wait as a fallback (10 seconds)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Navigate to the Saucedemo login page
        driver.get("https://www.saucedemo.com/");

        // Log environment information to the Allure report
        Allure.parameter("Browser", "Chrome");
        Allure.parameter("Target URL", "https://www.saucedemo.com/");
        Allure.parameter("OS", System.getProperty("os.name"));
        Allure.parameter("Java Version", System.getProperty("java.version"));
    }

    /**
     * Teardown hook — runs after every scenario.
     * If the scenario FAILED, captures a full-page screenshot and attaches it
     * to the Allure report using the @Attachment annotation.
     * Then quits the WebDriver instance and releases all associated resources.
     *
     * @param scenario the Cucumber scenario object (provides status and name)
     */
    @After(order = 1)
    public static void closeBrowser(Scenario scenario) {
        // Capture screenshot on failure and attach to Allure report
        if (scenario.isFailed()) {
            String scenarioName = scenario.getName();
            saveScreenshot(scenarioName);
        }

        // Quit the driver to release resources
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Captures a full-page screenshot from the current WebDriver session
     * and attaches it to the Allure report as a PNG image.
     * The {0} placeholder in the value attribute is replaced with the scenario name.
     *
     * @param scenarioName the name of the scenario (used as the attachment title)
     * @return the screenshot as a byte array (attached to Allure automatically)
     */
    @Attachment(value = "Failure Screenshot — {0}", type = "image/png")
    public static byte[] saveScreenshot(String scenarioName) {
        try {
            TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
            return screenshotDriver.getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            // Return empty byte array if screenshot capture fails (e.g., driver already quit)
            return new byte[0];
        }
    }
}
