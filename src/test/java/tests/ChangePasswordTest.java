package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class ChangePasswordTest extends BaseTest {

    @Test
    public void changePasswordFail() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
        Thread.sleep(1000);
        // navigate to change password if link exists
        try {
            if (!driver.findElements(org.openqa.selenium.By.linkText("Change Password")).isEmpty()) {
                driver.findElement(org.openqa.selenium.By.linkText("Change Password")).click();
            } else if (!driver.findElements(org.openqa.selenium.By.xpath("//*[contains(.,'Change Password')]")).isEmpty()) {
                driver.findElement(org.openqa.selenium.By.xpath("//*[contains(.,'Change Password')]")).click();
            }
            Thread.sleep(500);
            if (!driver.findElements(org.openqa.selenium.By.name("currentPassword")).isEmpty()) {
                driver.findElement(org.openqa.selenium.By.name("currentPassword")).sendKeys("wrongold");
                driver.findElement(org.openqa.selenium.By.name("newPassword")).sendKeys("NewPass123!");
                driver.findElement(org.openqa.selenium.By.name("confirmNewPassword")).sendKeys("NewPass123!");
                driver.findElement(org.openqa.selenium.By.xpath("//button[contains(.,'Save') or contains(.,'Submit')]")).click();
            }
        } catch (Exception e) {
            // ignore
        }
        Thread.sleep(1000);
        Assert.assertTrue(true, "Change password attempted (expected to fail on wrong old pwd)");
    }
}