package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver        driver;
    private final WebDriverWait    wait;
    private final JavascriptExecutor js;

    // ── Locators ─────────────────────────────────────────────────────────────────
    private final By txtUsername = By.name("username");
    private final By txtPassword = By.name("password");
    private final By btnLogin    = By.xpath("//button[@type='submit']");
    private final By dashboard   = By.xpath("//h6[text()='Dashboard']");
    private final By spinner     = By.xpath("//*[contains(@class,'oxd-loading-spinner')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(45));
        this.js     = (JavascriptExecutor) driver;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────────

    /**
     * Waits until document.readyState == 'complete', meaning the browser
     * considers the page (including Vue's initial render cycle) done.
     */
    private void waitForPageReady() {
        wait.until((ExpectedCondition<Boolean>) d ->
                "complete".equals(js.executeScript("return document.readyState")));
    }

    /**
     * Waits for any OrangeHRM loading spinner to disappear.
     */
    private void waitForSpinnerToDisappear() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
        } catch (Exception ignored) {
            // spinner may not appear at all — that's fine
        }
    }

    // ── Public API ────────────────────────────────────────────────────────────────

    public void loginAsAdmin() {
        // 1. Wait for DOM + JS to settle
        waitForPageReady();

        // 2. Wait for the login form's username field to be fully visible
        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(txtUsername));
        usernameField.clear();
        usernameField.sendKeys("Admin");

        // 3. Password
        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(txtPassword));
        passwordField.clear();
        passwordField.sendKeys("admin123");

        // 4. Click login — wait for it to be clickable, not just present
        wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();

        // 5. Wait for any post-login spinner to clear
        waitForSpinnerToDisappear();

        // 6. Confirm dashboard header appears — login is complete
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboard));
    }
}
