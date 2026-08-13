package de.demowebshop.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class TestBase {
    WebDriver driver;
    @BeforeMethod
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }
    @AfterMethod (enabled = false)
    public void tearDown(){
        if (driver != null){
            driver.quit();
        }
    }

    public void type(By input, String text) {
        click(input);
        driver.findElement(input).clear();
        driver.findElement(input).sendKeys(text);
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    //9. создаем рандомность для имейла: прописали в тест базе новый метод newEmail
    public String newEmail() {
        int i = (int) ((System.currentTimeMillis() / 1000) % 3600);
        String email = "max" + i + "@gmail.com";
        return email;
    }

    //прописали методы для проверки регистрации я не поняла из просто скопировала
    public boolean isLogOutPresent() {
        return isElementPresent(By.cssSelector("[href='/logout']"));
    }
// особенно этот не поняла что за локатор и почему тут и к чему что
    public boolean isElementPresent(By locator){
        return !driver.findElements(locator).isEmpty();
    }
}
