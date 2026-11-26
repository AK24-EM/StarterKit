package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.DriverFactory;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    private static final String DASHBOARD_URL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";

    private static final By DASHBOARD_HEADER =
            By.xpath("//h6[normalize-space(.)='Dashboard']");

    // ── Open browser & login ONCE for the whole test class ────────────────────

    @BeforeClass(alwaysRun = true)
    public void setupBrowser() {
        driver = DriverFactory.getDriver();
        driver.get("https://opensource-demo.orangehrmlive.com");
        new LoginPage(driver).loginAsAdmin();   // login once
    }

    // ── Before each test: just navigate to dashboard (already logged in) ──────

    @BeforeMethod(alwaysRun = true)
    public void goToDashboard() {
        driver.get(DASHBOARD_URL);
        // Wait until the Dashboard header is visible before the test starts
        new WebDriverWait(driver, Duration.ofSeconds(45))
                .until(ExpectedConditions.visibilityOfElementLocated(DASHBOARD_HEADER));
    }

    // ── Close browser ONCE after all tests in the class finish ────────────────

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        DriverFactory.quitDriver();
    }
}
