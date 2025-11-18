package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver;
    private By dashboardHeader = By.xpath("//*[contains(text(),'Dashboard')]");
    private By userDropdown = By.cssSelector("p.oxd-userdropdown-name, .oxd-userdropdown-name, .user-name");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardDisplayed() {
        return !driver.findElements(dashboardHeader).isEmpty();
    }

    public void openUserDropdown() {
        if (!driver.findElements(userDropdown).isEmpty()) {
            driver.findElement(userDropdown).click();
        }
    }
}