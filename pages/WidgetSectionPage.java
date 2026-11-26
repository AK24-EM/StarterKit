package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for individual dashboard widget sections.
 *
 * XPath note: use normalize-space(.) — not normalize-space(text()) —
 * because OrangeHRM renders widget titles as mixed-content nodes where
 * text() only matches direct text children, while . matches all text.
 */
public class WidgetSectionPage {

    private final WebDriver     driver;
    private final WebDriverWait wait;

    // ── Known widget titles ───────────────────────────────────────────────────
    public static final String WIDGET_TIME_AT_WORK        = "Time at Work";
    public static final String WIDGET_MY_ACTIONS          = "My Actions";
    public static final String WIDGET_QUICK_LAUNCH        = "Quick Launch";
    public static final String WIDGET_BUZZ                = "Buzz Latest Posts";
    public static final String WIDGET_EMPLOYEE_SUB_UNIT   = "Employee Distribution by Sub Unit";
    public static final String WIDGET_EMPLOYEE_LOCATION   = "Employee Distribution by Location";

    private static final String[] ALL_WIDGETS = {
        WIDGET_TIME_AT_WORK,
        WIDGET_MY_ACTIONS,
        WIDGET_QUICK_LAUNCH,
        WIDGET_BUZZ,
        WIDGET_EMPLOYEE_SUB_UNIT,
        WIDGET_EMPLOYEE_LOCATION
    };

    public WidgetSectionPage(WebDriver driver) {
        this.driver = driver;
        // 45s — widgets load asynchronously via API after the dashboard header appears
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(45));
    }

    // ── Core XPath builder ─────────────────────────────────────────────────────

    /**
     * Builds a locator that matches ANY element whose full normalised text
     * equals the given widget title.  Using normalize-space(.) covers cases
     * where the title lives in a mixed-content node or has leading/trailing
     * whitespace injected by the Vue renderer.
     */
    private By widgetLocator(String title) {
        return By.xpath("//*[normalize-space(.)='" + title + "' and not(*)]");
    }

    // ── Generic helpers ────────────────────────────────────────────────────────

    public boolean isWidgetDisplayed(String widgetTitle) {
        try {
            WebElement el = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(widgetLocator(widgetTitle)));
            return el.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getWidgetTitleText(String widgetTitle) {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(widgetLocator(widgetTitle)));
        return el.getText().trim();
    }

    public List<String> getVisibleWidgetNames() {
        List<String> visible = new ArrayList<>();
        for (String widget : ALL_WIDGETS) {
            List<WebElement> els = driver.findElements(widgetLocator(widget));
            if (!els.isEmpty() && els.get(0).isDisplayed()) {
                visible.add(widget);
            }
        }
        return visible;
    }

    // ── Specific widget checks ────────────────────────────────────────────────

    public boolean isTimeAtWorkWidgetVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    widgetLocator(WIDGET_TIME_AT_WORK)));
            return true;
        } catch (Exception e) { return false; }
    }

    public boolean isMyActionsWidgetVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    widgetLocator(WIDGET_MY_ACTIONS)));
            return true;
        } catch (Exception e) { return false; }
    }

    public boolean isBuzzWidgetVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    widgetLocator(WIDGET_BUZZ)));
            return true;
        } catch (Exception e) { return false; }
    }

    public boolean isEmployeeSubUnitWidgetVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    widgetLocator(WIDGET_EMPLOYEE_SUB_UNIT)));
            return true;
        } catch (Exception e) { return false; }
    }

    public boolean isEmployeeLocationWidgetVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    widgetLocator(WIDGET_EMPLOYEE_LOCATION)));
            return true;
        } catch (Exception e) { return false; }
    }
}
