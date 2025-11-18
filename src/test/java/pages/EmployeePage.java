package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class EmployeePage {
    private WebDriver driver;
    private By pimLink = By.linkText("PIM");
    private By employeeList = By.linkText("Employee List");
    private By addButton = By.xpath("//button[contains(.,'Add') or contains(.,'Add Employee')]");
    private By firstName = By.name("firstName");
    private By lastName = By.name("lastName");
    private By saveButton = By.xpath("//button[contains(.,'Save')]");
    private By searchName = By.xpath("//input[@placeholder='Type for hints...'] | //input[contains(@class,'oxd-input') and @placeholder]");

    public EmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToEmployeeList() {
        if (!driver.findElements(pimLink).isEmpty()) driver.findElement(pimLink).click();
        if (!driver.findElements(employeeList).isEmpty()) driver.findElement(employeeList).click();
    }

    public void addEmployee(String fName, String lName) {
        if (!driver.findElements(addButton).isEmpty()) driver.findElement(addButton).click();
        if (!driver.findElements(firstName).isEmpty()) {
            driver.findElement(firstName).sendKeys(fName);
        }
        if (!driver.findElements(lastName).isEmpty()) {
            driver.findElement(lastName).sendKeys(lName);
        }
        if (!driver.findElements(saveButton).isEmpty()) driver.findElement(saveButton).click();
    }

    public boolean searchEmployee(String name) {
        if (!driver.findElements(searchName).isEmpty()) {
            WebElement s = driver.findElement(searchName);
            s.clear();
            s.sendKeys(name);
            s.sendKeys(Keys.ENTER);
            // simple check: presence of table row
            return !driver.findElements(By.xpath("//div[contains(@class,'oxd-table-card') or //a[contains(.,'"+name+"')]]")).isEmpty();
        }
        return false;
    }
}