package com.automation.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.automation.utilities.DriverManager;

/**
 * Hooks class for setup and teardown operations
 * @Before runs before each scenario
 * @After runs after each scenario
 */
public class Hooks {

    WebDriver driver;

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("========================================");
        System.out.println("Starting Scenario: " + scenario.getName());
        System.out.println("========================================");

        // Initialize driver
        driver = DriverManager.getDriver();

        // Set implicit wait
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void tearDown(Scenario scenario) {
        // Take screenshot if scenario fails
        if (scenario.isFailed()) {
            System.out.println("Scenario FAILED: " + scenario.getName());

            // Capture screenshot
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed Screenshot");
            System.out.println("Screenshot captured for failed scenario");
        } else {
            System.out.println("Scenario PASSED: " + scenario.getName());
        }

        System.out.println("========================================");
        System.out.println("Ending Scenario: " + scenario.getName());
        System.out.println("========================================\n");

        // Quit driver
        DriverManager.quitDriver();
    }

    // You can create tagged hooks for specific scenarios
    @Before("@smoke")
    public void beforeSmokeTests() {
        System.out.println("Running SMOKE test");
    }

    @After("@regression")
    public void afterRegressionTests() {
        System.out.println("Completed REGRESSION test");
    }
}