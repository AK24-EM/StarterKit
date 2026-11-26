package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.QuickLaunchPage;
import pages.WidgetSectionPage;
import utils.ExtentReportListener;

import java.util.List;

/**
 * Dashboard Widget Validation Tests.
 *
 * Report lifecycle is handled entirely by {@link ExtentReportListener}:
 *   - onTestStart  → creates the ExtentTest node
 *   - onTestSuccess/Failure/Skipped → logs final status
 *   - onFinish     → flushes the HTML report
 *
 * Inside each @Test method, call ExtentReportListener.getTest().log(...)
 * to add intermediate INFO steps to the current node.
 */
@Listeners(ExtentReportListener.class)
public class DashboardValidationTest extends BaseTest {

    // ── DataProviders ─────────────────────────────────────────────────────────

    @DataProvider(name = "widgetNames")
    public Object[][] widgetNamesProvider() {
        return new Object[][] {
            { WidgetSectionPage.WIDGET_TIME_AT_WORK      },
            { WidgetSectionPage.WIDGET_MY_ACTIONS        },
            { WidgetSectionPage.WIDGET_QUICK_LAUNCH      },
            { WidgetSectionPage.WIDGET_BUZZ              },
            { WidgetSectionPage.WIDGET_EMPLOYEE_SUB_UNIT },
            { WidgetSectionPage.WIDGET_EMPLOYEE_LOCATION }
        };
    }

    @DataProvider(name = "quickLaunchItems")
    public Object[][] quickLaunchItemsProvider() {
        return new Object[][] {
            { "Apply Leave"  },
            { "My Leave"     },
            { "Timesheets"   },
            { "My Timesheet" },
            { "Directory"    }
        };
    }

    // ── Helper shortcut ───────────────────────────────────────────────────────

    private void log(Status status, String message) {
        ExtentReportListener.getTest().log(status, message);
    }

    // ── Test Methods ──────────────────────────────────────────────────────────

    /**
     * TC-01  Verify Dashboard page loads successfully after login.
     */
    @Test(priority = 1,
          description = "Verify Dashboard page loads and title reads 'Dashboard'")
    public void testDashboardLoadsSuccessfully() {
        DashboardPage dashboardPage = new DashboardPage(driver);

        log(Status.INFO, "Checking if Dashboard header is visible …");
        boolean loaded = dashboardPage.isDashboardLoaded();
        log(Status.INFO, "Dashboard loaded: " + loaded);
        Assert.assertTrue(loaded, "Dashboard should be loaded after login");

        String title = dashboardPage.getDashboardTitle();
        log(Status.INFO, "Dashboard title: '" + title + "'");
        Assert.assertEquals(title, "Dashboard", "Dashboard header must read 'Dashboard'");
    }

    /**
     * TC-02  Verify URL contains 'dashboard' after login.
     */
    @Test(priority = 2,
          description = "Verify the URL contains 'dashboard' after login")
    public void testDashboardUrl() {
        DashboardPage dashboardPage = new DashboardPage(driver);
        String url = dashboardPage.getCurrentUrl();
        log(Status.INFO, "Current URL: " + url);
        Assert.assertTrue(url.contains("dashboard"),
                "URL should contain 'dashboard', but was: " + url);
    }

    /**
     * TC-03  DataProvider: each widget is visible on the Dashboard.
     */
    @Test(priority = 3,
          dataProvider = "widgetNames",
          description  = "Verify each dashboard widget is visible")
    public void testWidgetVisibility(String widgetName) {
        WidgetSectionPage widgetPage = new WidgetSectionPage(driver);
        log(Status.INFO, "Checking visibility of widget: '" + widgetName + "'");

        boolean visible = widgetPage.isWidgetDisplayed(widgetName);
        log(Status.INFO, "Visible → " + visible);
        Assert.assertTrue(visible,
                "Widget '" + widgetName + "' should be visible on the dashboard");
    }

    /**
     * TC-04  DataProvider: each widget title text matches exactly.
     */
    @Test(priority = 4,
          dataProvider = "widgetNames",
          description  = "Verify each widget title text is an exact match")
    public void testWidgetTitleText(String widgetName) {
        WidgetSectionPage widgetPage = new WidgetSectionPage(driver);
        log(Status.INFO, "Fetching title text for widget: '" + widgetName + "'");

        String actual = widgetPage.getWidgetTitleText(widgetName);
        log(Status.INFO, "Actual text: '" + actual + "'");
        Assert.assertEquals(actual, widgetName,
                "Widget title text should exactly match the expected value");
    }

    /**
     * TC-05  Quick Launch section is visible with the correct heading.
     */
    @Test(priority = 5,
          description = "Verify Quick Launch section is visible with the correct heading")
    public void testQuickLaunchSectionVisible() {
        QuickLaunchPage quickLaunchPage = new QuickLaunchPage(driver);

        log(Status.INFO, "Checking Quick Launch section visibility …");
        boolean visible = quickLaunchPage.isQuickLaunchSectionVisible();
        Assert.assertTrue(visible, "Quick Launch section should be visible");

        String title = quickLaunchPage.getQuickLaunchSectionTitle();
        log(Status.INFO, "Section title: '" + title + "'");
        Assert.assertEquals(title, "Quick Launch",
                "Quick Launch heading should read 'Quick Launch'");
    }

    /**
     * TC-06  At least one Quick Launch button is present.
     */
    @Test(priority = 6,
          description = "Verify at least one Quick Launch button is present")
    public void testQuickLaunchButtonsPresent() {
        QuickLaunchPage quickLaunchPage = new QuickLaunchPage(driver);
        int count = quickLaunchPage.getQuickLaunchButtonCount();
        log(Status.INFO, "Quick Launch button count: " + count);
        Assert.assertTrue(count > 0,
                "Quick Launch panel should have at least 1 button, found: " + count);
    }

    /**
     * TC-07  Quick Launch button labels are readable (not empty).
     */
    @Test(priority = 7,
          description = "Verify Quick Launch button labels can be read")
    public void testQuickLaunchItemLabelsNotEmpty() {
        QuickLaunchPage quickLaunchPage = new QuickLaunchPage(driver);
        List<String> items = quickLaunchPage.getQuickLaunchItemNames();
        log(Status.INFO, "Quick Launch items found: " + items);
        Assert.assertFalse(items.isEmpty(),
                "Quick Launch panel should have at least one labelled shortcut");
    }

    /**
     * TC-08  DataProvider: specific Quick Launch items are visible.
     *        Disabled by default — enable once confirmed items for your env.
     */
    @Test(priority = 8,
          dataProvider = "quickLaunchItems",
          description  = "Verify individual Quick Launch shortcut items are visible",
          enabled      = false)
    public void testQuickLaunchItemVisibility(String itemName) {
        QuickLaunchPage quickLaunchPage = new QuickLaunchPage(driver);
        log(Status.INFO, "Checking Quick Launch item: '" + itemName + "'");
        boolean visible = quickLaunchPage.isQuickLaunchItemVisible(itemName);
        log(Status.INFO, "'" + itemName + "' visible → " + visible);
        Assert.assertTrue(visible,
                "Quick Launch item '" + itemName + "' should be visible");
    }

    /**
     * TC-09  At least 4 of the 6 known widgets are simultaneously visible.
     */
    @Test(priority = 9,
          description = "Verify at least 4 dashboard widgets are visible simultaneously")
    public void testMinimumWidgetCount() {
        WidgetSectionPage widgetPage = new WidgetSectionPage(driver);
        List<String> visibleWidgets = widgetPage.getVisibleWidgetNames();
        log(Status.INFO, "Visible widgets (" + visibleWidgets.size() + "): " + visibleWidgets);
        Assert.assertTrue(visibleWidgets.size() >= 4,
                "Dashboard should display at least 4 widgets, found: " + visibleWidgets.size());
    }

    /**
     * TC-10  Smoke: 4 core widgets are individually confirmed visible.
     */
    @Test(priority = 10,
          description = "Smoke – verify Time at Work, My Actions, Buzz, Employee Distribution visible")
    public void testCoreWidgetsVisible() {
        WidgetSectionPage widgetPage = new WidgetSectionPage(driver);

        log(Status.INFO, "Checking 'Time at Work' …");
        Assert.assertTrue(widgetPage.isTimeAtWorkWidgetVisible(),
                "'Time at Work' widget should be visible");

        log(Status.INFO, "Checking 'My Actions' …");
        Assert.assertTrue(widgetPage.isMyActionsWidgetVisible(),
                "'My Actions' widget should be visible");

        log(Status.INFO, "Checking 'Buzz Latest Posts' …");
        Assert.assertTrue(widgetPage.isBuzzWidgetVisible(),
                "'Buzz Latest Posts' widget should be visible");

        log(Status.INFO, "Checking 'Employee Distribution by Sub Unit' …");
        Assert.assertTrue(widgetPage.isEmployeeSubUnitWidgetVisible(),
                "'Employee Distribution by Sub Unit' widget should be visible");

        log(Status.INFO, "All 4 core widgets confirmed ✔");
    }
}
