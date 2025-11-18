package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyInfoPage {
    private WebDriver driver;
    private By myInfoLink = By.linkText("My Info");
    private By editButton = By.xpath("//button[contains(.,'Edit')]");
    private By firstName = By.name("firstName");
    private By saveButton = By.xpath("//button[contains(.,'Save')]");

    public MyInfoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToMyInfo() {
        if (!driver.findElements(myInfoLink).isEmpty()) driver.findElement(myInfoLink).click();
    }

    public void updateFirstName(String newName) {
        if (!driver.findElements(editButton).isEmpty()) driver.findElement(editButton).click();
        if (!driver.findElements(firstName).isEmpty()) {
            driver.findElement(firstName).clear();
            driver.findElement(firstName).sendKeys(newName);
        }
        if (!driver.findElements(saveButton).isEmpty()) driver.findElement(saveButton).click();
    }
}