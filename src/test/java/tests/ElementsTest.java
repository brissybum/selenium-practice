package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;

public class ElementsTest {
    WebDriver driver;
    WebDriverWait wait;
    String base = "https://the-internet.herokuapp.com";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // // 1. DROPDOWN: uses the Select class (only works on <select> elements)
    // @Test
    // public void selectOption2() {
    //     driver.get(base + "/dropdown");
    //     Select dd = new Select(driver.findElement(By.id("dropdown")));
    //     dd.selectByVisibleText("Option 2");
    //     Assert.assertEquals(dd.getFirstSelectedOption().getText(), "Option 2");
    // }

    // // 2. ALERTS: switch to the browser pop-up, read it, accept or dismiss it
    // @Test
    // public void acceptAndDismissAlerts() {
    //     driver.get(base + "/javascript_alerts");

    //     driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
    //     Alert confirm = wait.until(ExpectedConditions.alertIsPresent());
    //     Assert.assertEquals(confirm.getText(), "I am a JS Confirm");
    //     confirm.dismiss(); // clicks Cancel
    //     Assert.assertEquals(driver.findElement(By.id("result")).getText(), "You clicked: Cancel");

    //     driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
    //     Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
    //     prompt.sendKeys("Andrew");
    //     prompt.accept(); // clicks OK
    //     Assert.assertEquals(driver.findElement(By.id("result")).getText(), "You entered: Andrew");
    // }

    // 3. IFRAME: switch in, read, switch back out
    // @Test
    // public void readTextInsideIframe() {
    //     driver.get(base + "/iframe");
    //     driver.switchTo().frame("mce_0_ifr");
    //     String text = driver.findElement(By.id("tinymce")).getText();
    //     Assert.assertTrue(text.contains("Your content goes here."));

    //     driver.switchTo().defaultContent(); // back to the main page
    //     String heading = driver.findElement(By.tagName("h3")).getText();
    //     Assert.assertTrue(heading.contains("Editor"));
    // }

    // 4. NEW WINDOW: switch with window handles
    @Test
    public void switchToNewWindow() {
        driver.get(base + "/windows");
        String original = driver.getWindowHandle();
        driver.findElement(By.linkText("Click Here")).click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(original))
                driver.switchTo().window(handle);
        }
        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "New Window");

        driver.close(); // close the new tab
        driver.switchTo().window(original); // go back
        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "Opening a new window");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
