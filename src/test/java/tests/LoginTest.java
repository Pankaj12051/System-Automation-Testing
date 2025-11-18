package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
        DashboardPage dp = new DashboardPage(driver);
        // small wait for page load
        Thread.sleep(2000);
        Assert.assertTrue(dp.isDashboardDisplayed(), "Dashboard not displayed after login");
    }
}