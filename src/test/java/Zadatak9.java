import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Zadatak9 {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.navigate().to("https://demoqa.com/");
    }

    @Test
    public void webTables() {
        clickOnElements();
        List<WebElement> sidebarList = driver.findElements(By.className("text"));
        clickOnElement("Web Tables", sidebarList);

        List<WebElement> deleteButtons = driver.findElements(By.cssSelector("span[title='Delete']"));
        for (int i = 0; i < deleteButtons.size(); i++) {
            deleteButton().click();
        }

        WebElement addButton = driver.findElement(By.id("addNewRecordButton"));
        addButton.click();

        WebElement firstName = driver.findElement(By.id("firstName"));
        WebElement lastName = driver.findElement(By.id("lastName"));
        WebElement email = driver.findElement(By.id("userEmail"));
        WebElement age = driver.findElement(By.id("age"));
        WebElement salary = driver.findElement(By.id("salary"));
        WebElement department = driver.findElement(By.id("department"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        firstName.clear();
        firstName.sendKeys("Kevin");
        lastName.clear();
        lastName.sendKeys("Malone");
        email.clear();
        email.sendKeys("k.malone@mail.com");
        age.clear();
        age.sendKeys("42");
        salary.clear();
        salary.sendKeys("10000");
        department.clear();
        department.sendKeys("Accounting");
        submitButton.click();

        List<WebElement> rows = driver.findElements(By.className("rt-tr-group"));
        Assert.assertTrue(rows.get(0).getText().contains("Kevin"));
        Assert.assertTrue(rows.get(0).getText().contains("Malone"));
        Assert.assertTrue(rows.get(0).getText().contains("k.malone@mail.com"));
        Assert.assertTrue(rows.get(0).getText().contains("42"));
        Assert.assertTrue(rows.get(0).getText().contains("10000"));
        Assert.assertTrue(rows.get(0).getText().contains("Accounting"));

    }

    public WebElement deleteButton() {
        return driver.findElement(By.cssSelector("span[title='Delete']"));
    }

    public void clickOnElements() {
        List<WebElement> element = driver.findElements(By.className("card-body"));
        for (int i = 0; i < element.size(); i++) {
            if (element.get(i).getText().equals("Elements")) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", element.get(i));
                element.get(i).click();
                break;
            }
        }
    }

    public void clickOnForms() {
        List<WebElement> element = driver.findElements(By.className("card-body"));
        for (int i = 0; i < element.size(); i++) {
            if (element.get(i).getText().equals("Forms")) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", element.get(i));
                element.get(i).click();
                break;
            }
        }
    }

    public void clickOnElement(String elementName, List<WebElement> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getText().equals(elementName)) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView(true);", list.get(i));
                list.get(i).click();
                break;
            }
        }
    }

}
