package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;
    private By username = By.cssSelector("input[name='username'], input#txtUsername, input[name='userName']");
    private By password = By.cssSelector("input[name='password'], input#txtPassword");
    private By loginBtn = By.cssSelector("button[type='submit'], input[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {
        WebElement u = driver.findElement(username);
        u.clear();
        u.sendKeys(user);
        WebElement p = driver.findElement(password);
        p.clear();
        p.sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
}