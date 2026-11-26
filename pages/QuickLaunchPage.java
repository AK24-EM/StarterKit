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
 * Page Object for the Quick Launch widget on the OrangeHRM Dashboard.
 *
 * XPath note: uses normalize-space(.) to match widget title text reliably
 * across OrangeHRM's mixed-content Vue.js rendered nodes.
 */
public class QuickLaunchPage {

    private final WebDriver     driver;
    private final WebDriverWait wait;

    // "Quick Launch" heading — leaf text node
    private final By quickLaunchHeader  =
            By.xpath("//*[normalize-space(.)='Quick Launch' and not(*)]");

    // All <button> elements inside the Quick Launch grid cell
    private final By quickLaunchButtons =
            By.xpath("//*[normalize-space(.)='Quick Launch' and not(*)]" +
                     "/ancestor::div[contains(@class,'oxd-grid-item')]//button");

    // Label paragraphs inside each Quick Launch button
    private final By quickLaunchLabels  =
            By.xpath("//*[normalize-space(.)='Quick Launch' and not(*)]" +
                     "/ancestor::div[contains(@class,'oxd-grid-item')]//button//*[not(*)]");

    public QuickLaunchPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(45));
    }

    public boolean isQuickLaunchSectionVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(quickLaunchHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getQuickLaunchSectionTitle() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(quickLaunchHeader));
        return el.getText().trim();
    }

    public int getQuickLaunchButtonCount() {
        try {
            List<WebElement> buttons = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(quickLaunchButtons));
            return buttons.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public List<String> getQuickLaunchItemNames() {
        List<String> names = new ArrayList<>();
        try {
            // Use the button elements directly and read their full text content.
            // This is simpler and more reliable than hunting for leaf child nodes.
            By buttonsLoc = By.xpath(
                "//p[normalize-space(.)='Quick Launch']" +
                "/following::button[normalize-space(.)!=''][position()<=10]");
            List<WebElement> buttons = driver.findElements(buttonsLoc);
            if (buttons.isEmpty()) {
                // Fallback: grab every visible button on the dashboard that has text
                buttons = driver.findElements(
                    By.xpath("//button[normalize-space(.)!='' and not(@type='submit')]"));
            }
            for (WebElement btn : buttons) {
                String text = btn.getText().trim();
                if (!text.isEmpty()) names.add(text);
            }
        } catch (Exception ignored) {}
        return names;
    }

    public boolean isQuickLaunchItemVisible(String itemName) {
        By loc = By.xpath(
                "//*[normalize-space(.)='Quick Launch' and not(*)]" +
                "/ancestor::div[contains(@class,'oxd-grid-item')]" +
                "//button[.//*[normalize-space(.)='" + itemName + "']]");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickQuickLaunchItem(String itemName) {
        By loc = By.xpath(
                "//*[normalize-space(.)='Quick Launch' and not(*)]" +
                "/ancestor::div[contains(@class,'oxd-grid-item')]" +
                "//button[.//*[normalize-space(.)='" + itemName + "']]");
        wait.until(ExpectedConditions.elementToBeClickable(loc)).click();
    }
}
