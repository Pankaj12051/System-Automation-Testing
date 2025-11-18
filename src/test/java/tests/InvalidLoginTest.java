package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLogin() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login("wronguser","wrongpass");
        Thread.sleep(1500);
        // check that login form still present
        Assert.assertFalse(driver.getCurrentUrl().toLowerCase().contains("dashboard"), "Unexpectedly navigated to dashboard");
    }
}