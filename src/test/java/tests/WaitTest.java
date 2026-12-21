package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class WaitTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
    }

    @Test
    public void helloWorldAppearsAfterLoading() {
        driver.findElement(By.cssSelector("#start button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String text = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("finish"))).getText();

        Assert.assertEquals(text, "Hello World!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}