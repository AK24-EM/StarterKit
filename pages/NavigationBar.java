package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationBar {
    private WebDriver driver;

    public NavigationBar(WebDriver driver) {
        this.driver = driver;
    }

    public void openPIM() {
        driver.findElement(
                By.xpath("//span[text()='PIM']"))
                .click();
    }

    public void openAdmin() {
        driver.findElement(
                By.xpath("//span[text()='Admin']"))
                .click();
    }

    public void openLeave() {
        driver.findElement(
                By.xpath("//span[text()='Leave']"))
                .click();
    }

    public void openDirectory() {
        driver.findElement(
                By.xpath("//span[text()='Directory']"))
                .click();
    }

    public void openRecruitment() {
        driver.findElement(
                By.xpath("//span[text()='Recruitment']"))
                .click();
    }

    public void openMyInfo() {
        driver.findElement(
                By.xpath("//span[text()='My Info']"))
                .click();
    }

}