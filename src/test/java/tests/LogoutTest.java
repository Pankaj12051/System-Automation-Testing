package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

public class LogoutTest extends BaseTest {

    @Test
    public void logoutWorks() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
        DashboardPage dp = new DashboardPage(driver);
        Thread.sleep(1500);
        dp.openUserDropdown();
        // try clicking logout by link text
        try {
            if (!driver.findElements(org.openqa.selenium.By.linkText("Logout")).isEmpty()) {
                driver.findElement(org.openqa.selenium.By.linkText("Logout")).click();
            } else if (!driver.findElements(org.openqa.selenium.By.xpath("//*[contains(.,'Logout')]")).isEmpty()) {
                driver.findElement(org.openqa.selenium.By.xpath("//*[contains(.,'Logout')]")).click();
            }
        } catch (Exception e) {
            // ignore
        }
        Thread.sleep(1000);
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("login") || driver.getTitle().toLowerCase().contains("login"), "Logout may have failed");
    }
}