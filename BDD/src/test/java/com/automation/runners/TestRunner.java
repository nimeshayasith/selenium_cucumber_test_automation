package com.automation.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Test Runner Class
 * Configuration for executing Cucumber tests
 */
@RunWith(Cucumber.class)
@CucumberOptions(

        // Path to feature files
        features = "src/test/resources/features",

        // Path to step definitions package
        glue = {"com.automation.stepdefinitions", "com.automation.hooks"},

        // Generate multiple report formats
        plugin = {
                "pretty",                                    // Console output
                "html:target/cucumber-reports/report.html",  // HTML report
                "json:target/cucumber-reports/report.json",  // JSON report
                "junit:target/cucumber-reports/report.xml"   // XML report
        },

        // Run scenarios with specific tags
        // tags = "@smoke or @regression",

        // Stop execution on first failure
        // strict = true,

        // Don't print step definitions in console
        monochrome = true,

        // Check if all steps have step definitions
        dryRun = false,

        // Publish report to Cucumber server (optional)
        publish = false
)
public class TestRunner {
    // This class remains empty
    // Annotations do all the work
}


/**
 * EXPLANATION OF CUCUMBER OPTIONS:
 *
 * features: Location of your .feature files
 *
 * glue: Package containing step definitions and hooks
 *
 * plugin: Report generation formats
 *         - pretty: Readable console output
 *         - html: HTML report in target folder
 *         - json: JSON format for further processing
 *         - junit: XML format for CI/CD integration
 *
 * tags: Run specific scenarios
 *       - @smoke: Run only smoke tests
 *       - @regression: Run only regression tests
 *       - @smoke and @regression: Run tests with both tags
 *       - @smoke or @regression: Run tests with either tag
 *       - not @skip: Run all except skipped tests
 *
 * monochrome: Makes console output readable (removes special characters)
 *
 * dryRun: true = Just check if all steps have definitions (don't run)
 *         false = Actually execute the tests
 *
 * publish: Publish results to Cucumber Cloud
 */