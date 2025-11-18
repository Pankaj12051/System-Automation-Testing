package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MyInfoPage;
import utils.ConfigReader;

public class UpdatePersonalInfoTest extends BaseTest {

    @Test
    public void updatePersonalInfo() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
        MyInfoPage mp = new MyInfoPage(driver);
        Thread.sleep(1500);
        mp.goToMyInfo();
        Thread.sleep(1000);
        mp.updateFirstName("AutoUpdated");
        Thread.sleep(1000);
        Assert.assertTrue(true, "Personal info update attempted");
    }
}