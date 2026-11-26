package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Listener that drives Extent Reports.
 *
 * WHY a listener?
 * ───────────────
 * When @BeforeMethod fails, TestNG SKIPS the @Test body entirely.
 * If ExtentTest nodes are created inside @Test methods, skipped tests
 * produce ZERO nodes in the report — the report appears empty.
 *
 * A listener receives callbacks for EVERY event (start / pass / fail / skip)
 * regardless of whether the test body ran, so the report is always populated.
 *
 * Register this class via @Listeners on the test class OR in testng.xml.
 */
public class ExtentReportListener implements ITestListener {

    private static final ExtentReports extent = ExtentManager.getInstance();

    // ThreadLocal so parallel tests each get their own ExtentTest node
    private static final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    /** Called by test methods to log intermediate INFO / PASS / FAIL steps. */
    public static ExtentTest getTest() {
        return currentTest.get();
    }

    // ── Listener callbacks ────────────────────────────────────────────────────

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        String name        = result.getMethod().getMethodName();
        ExtentTest node    = extent.createTest(name,
                (description != null && !description.isEmpty()) ? description : name);
        currentTest.set(node);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getTest().log(Status.PASS, "✔ Test PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Throwable t = result.getThrowable();
        getTest().log(Status.FAIL,
                "✘ Test FAILED: " + (t != null ? t.getMessage() : "unknown error"));
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // Guard: onTestStart may not have fired if setup failed very early
        if (currentTest.get() == null) {
            String name = result.getMethod().getMethodName();
            currentTest.set(extent.createTest(name, name));
        }
        Throwable t = result.getThrowable();
        getTest().log(Status.SKIP,
                "⚠ Test SKIPPED" + (t != null ? " – " + t.getMessage() : " – @BeforeMethod failed"));
    }

    @Override
    public void onFinish(ITestContext context) {
        // Flush once after all tests in the suite complete
        extent.flush();
    }

    // Unused callbacks — required by interface
    @Override public void onStart(ITestContext context) {}
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
}
