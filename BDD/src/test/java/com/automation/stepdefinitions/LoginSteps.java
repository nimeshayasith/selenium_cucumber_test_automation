package com.automation.stepdefinitions;

import com.automation.utilities.DriverManager;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Step Definitions for Login Feature - Using Real Demo Site
 * Demo Site: https://practicetestautomation.com/practice-test-login/
 * Valid credentials: username = student, password = Password123
 */
public class LoginSteps {

    WebDriver driver = DriverManager.getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @Given("User is on the login page")
    public void userIsOnTheLoginPage() {
        // Navigate to the demo login page
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();
        System.out.println("User navigated to login page");
    }

    @When("User enters username {string}")
    public void userEntersUsername(String username) {
        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("username"))
        );
        usernameField.clear();
        usernameField.sendKeys(username);
        System.out.println("Entered username: " + username);
    }

    @When("User enters password {string}")
    public void userEntersPassword(String password) {
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys(password);
        System.out.println("Entered password");
    }

    @When("User clicks on login button")
    public void userClicksOnLoginButton() {
        WebElement loginButton = driver.findElement(By.id("submit"));
        loginButton.click();
        System.out.println("Clicked on login button");
    }

    @Then("User should be redirected to dashboard")
    public void userShouldBeRedirectedToDashboard() {
        // Wait for URL to contain the success page
        wait.until(ExpectedConditions.urlContains("logged-in-successfully"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue("User is not on dashboard",
                currentUrl.contains("logged-in-successfully"));
        System.out.println("User successfully redirected to dashboard");
    }

    @Then("User should see welcome message")
    public void userShouldSeeWelcomeMessage() {
        WebElement welcomeMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h1[contains(@class,'post-title')]")
                )
        );
        String messageText = welcomeMessage.getText();
        Assert.assertTrue("Welcome message not found",
                messageText.contains("Logged In Successfully"));
        System.out.println("Welcome message displayed: " + messageText);
    }

    @Then("User should see error message {string}")
    public void userShouldSeeErrorMessage(String expectedError) {
        WebElement errorElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("error"))
        );
        String actualError = errorElement.getText();
        Assert.assertTrue("Error message does not contain expected text",
                actualError.contains("Your username is invalid") ||
                        actualError.contains("Your password is invalid"));
        System.out.println("Error message verified: " + actualError);
    }

    @Then("User should see {string}")
    public void userShouldSee(String result) {
        if (result.equals("Dashboard")) {
            userShouldBeRedirectedToDashboard();
        } else {
            userShouldSeeErrorMessage(result);
        }
    }
}