import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class c2 {// TEST CASE 2: TAKE SCREENSHOT
    @Test(priority = 2)
    public void testScreenshot() throws Exception {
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
                    "Login should redirect to inventory page"
            );
// Take screenshot
            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);
// Save screenshot
            File destination = new File("inventory_screenshot.png");
            Files.copy(
                    screenshot.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );
// Verify screenshot was saved
            Assert.assertTrue(
                    destination.exists() && destination.length() > 0,
                    "Screenshot was not saved"
            );
            System.out.println("Screenshot Test: PASSED");
            System.out.println("Screenshot saved at: "
                    + destination.getAbsolutePath());
            Thread.sleep(1000);
        } finally {
            driver.quit();
        }
    }

}
