import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class c3 {
    // TEST CASE 3: SCROLLING UP AND DOWN
    @Test(priority = 3)
    public void testScrolling() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(1000);
// Login
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");
            Thread.sleep(1000);
            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            Thread.sleep(1000);
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(1000);
// Verify successful login
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Login failed"
            );
            JavascriptExecutor js = (JavascriptExecutor) driver;
// Scroll down slowly
            for (int i = 0; i < 10; i++) {
                js.executeScript("window.scrollBy(0, 100)");
                Thread.sleep(100);
            }
            Thread.sleep(1000);
// Scroll back up slowly
            for (int i = 0; i < 10; i++) {
                js.executeScript("window.scrollBy(0, -100)");
                Thread.sleep(100);
            }
            Thread.sleep(1000);
// Scroll down again
            for (int i = 0; i < 10; i++) {
                js.executeScript("window.scrollBy(0, 100)");
                Thread.sleep(100);
            }
            Thread.sleep(1000);
// Scroll back to the top
            for (int i = 0; i < 10; i++) {
                js.executeScript("window.scrollBy(0, -100)");
                Thread.sleep(100);
            }
// Verify page is back at the top
            long scrollPosition = ((Number) js.executeScript(
                    "return window.scrollY;"
            )).longValue();
            Assert.assertEquals(scrollPosition, 0L,
                    "Page should be back at the top");
            System.out.println("Scrolling Test: PASSED");
            Thread.sleep(1000);
        } finally {
            driver.quit();
        }
    }
}
