package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for the OrangeHRM Dashboard main page.
 */
public class DashboardPage {

    private final WebDriver        driver;
    private final WebDriverWait    wait;

    // Dashboard header — present immediately after login
    private final By dashboardHeader = By.xpath("//h6[normalize-space(.)='Dashboard']");
    // Spinner that may appear while widgets load
    private final By spinner         = By.xpath("//*[contains(@class,'oxd-loading-spinner')]");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(45));
    }

    public boolean isDashboardLoaded() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
            wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getDashboardTitle() {
        WebElement header = wait.until(
                ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
        return header.getText().trim();
    }

    /** Checks whether a named widget is present anywhere on the page. */
    public boolean isWidgetPresent(String widgetName) {
        By loc = By.xpath("//*[normalize-space(.)='" + widgetName + "' and not(*)]");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public int getTotalWidgetHeaderCount() {
        try {
            return driver.findElements(
                    By.xpath("//p[contains(@class,'oxd-text')]")).size();
        } catch (Exception e) {
            return 0;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
