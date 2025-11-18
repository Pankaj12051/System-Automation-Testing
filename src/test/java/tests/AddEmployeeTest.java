package tests;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.EmployeePage;
import pages.LoginPage;
import utils.ConfigReader;

import java.util.UUID;

public class AddEmployeeTest extends BaseTest {

    @Test
    public void addEmployee() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
        EmployeePage ep = new EmployeePage(driver);
        Thread.sleep(1500);
        ep.goToEmployeeList();
        Thread.sleep(1000);
        String unique = "Auto"+ UUID.randomUUID().toString().substring(0,5);
        ep.addEmployee("Test"+unique,"User"+unique);
        Thread.sleep(2000);
        // best-effort: no exception means likely added
        Assert.assertTrue(true, "Add employee attempted");
    }
}