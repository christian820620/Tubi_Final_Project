import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeOptions;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class C1{
    // TEST CASE 1: LOGIN TESTING
    @Test(priority = 1)
    public void testLogin() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(1000);
// Invalid login
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");
            Thread.sleep(1000);
            driver.findElement(By.id("password"))
                    .sendKeys("secretsauce");
            Thread.sleep(1000);
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(1000);
// Verify error message
            boolean errorDisplayed = driver.findElement(
                    By.cssSelector("[data-test='error']")
            ).isDisplayed();
            Assert.assertTrue(errorDisplayed,
                    "Invalid login should display an error");
            System.out.println("Invalid Login Test: PASSED");
            Thread.sleep(1000);
// Valid login
            driver.findElement(By.id("password")).clear();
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
            System.out.println("Valid Login Test: PASSED");
            Thread.sleep(1000);
        } finally {
            driver.quit();
        }
    }

    // TEST CASE 4: FILE UPLOAD
    @Test(priority = 4)
    public void testFileUpload() throws Exception {
// Set download location to Windows Downloads folder
        Path downloads = Paths.get(
                System.getProperty("user.home"), "Downloads"
        );
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory",
                downloads.toAbsolutePath().toString());
        prefs.put("download.prompt_for_download", false);
        options.setExperimentalOption("prefs", prefs);
        WebDriver driver = new ChromeDriver(options);
        try {
            driver.manage().window().maximize();
// PART 1: FILE UPLOAD
            driver.get("https://the-internet.herokuapp.com/upload");
            Thread.sleep(2000);
// Create test file
            File file = new File("testfile.txt");
            Files.writeString(file.toPath(),
                    "This is a TestNG upload test.");
// Select file
            driver.findElement(By.id("file-upload"))
                    .sendKeys(file.getAbsolutePath());
            Thread.sleep(2000);
// Click Upload
            driver.findElement(By.id("file-submit")).click();
            Thread.sleep(2000);
// Verify upload
            String message = driver.findElement(
                    By.tagName("h3")
            ).getText();
            Assert.assertEquals(message, "File Uploaded!");
            String fileName = driver.findElement(
                    By.id("uploaded-files")
            ).getText();
            Assert.assertEquals(fileName, "testfile.txt");
            System.out.println("File Upload Test: PASSED");
            System.out.println("Uploaded file: " + fileName);
            Thread.sleep(2000);
// PART 2: FILE DOWNLOAD
            driver.get("https://the-internet.herokuapp.com/download");
            Thread.sleep(2000);
// File to download
            String downloadName = "sample.txt";
            Path downloadedFile = downloads.resolve(downloadName);
// Remove old file if it exists
            Files.deleteIfExists(downloadedFile);
// Click download link
            driver.findElement(By.linkText(downloadName)).click();
            Thread.sleep(2000);
// Verify downloaded file
            boolean downloaded = false;
            for (int i = 0; i < 20; i++) {
                if (Files.exists(downloadedFile)
                        && Files.size(downloadedFile) > 0) {
                    downloaded = true;
                    break;
                }
                Thread.sleep(500);
            }
            Assert.assertTrue(downloaded,
                    "File was not downloaded successfully");
            System.out.println("File Download Test: PASSED");
            System.out.println("Downloaded file: "
                    + downloadedFile.toAbsolutePath());
            Thread.sleep(3000);
        } finally {
            driver.quit();
        }
    }
    // TEST CASE 5: HANDLING MULTIPLE BROWSER TABS
    @Test(priority = 5)
    public void testWindowHandling() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
// TAB 1: SauceDemo
            driver.get("https://www.saucedemo.com/");
            String tab1 = driver.getWindowHandle();
            System.out.println("Tab 1: SauceDemo");
            Thread.sleep(2000);
// TAB 2: File Upload
            driver.switchTo().newWindow(WindowType.TAB);
            driver.get("https://the-internet.herokuapp.com/upload");
            String tab2 = driver.getWindowHandle();
            System.out.println("Tab 2: File Upload");
            Thread.sleep(2000);
// TAB 3: Selenium
            driver.switchTo().newWindow(WindowType.TAB);
            driver.get("https://www.selenium.dev/");
            String tab3 = driver.getWindowHandle();
            System.out.println("Tab 3: Selenium");
            Thread.sleep(2000);
// Verify three tabs are open
            Assert.assertEquals(driver.getWindowHandles().size(), 3);
// Switch to Tab 1
            driver.switchTo().window(tab1);
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("saucedemo.com")
            );
            System.out.println("Switched to Tab 1");
            Thread.sleep(2000);
// Switch to Tab 2
            driver.switchTo().window(tab2);
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("the-internet.herokuapp.com")
            );
            System.out.println("Switched to Tab 2");
            Thread.sleep(2000);
// Switch to Tab 3
            driver.switchTo().window(tab3);
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("selenium.dev")
            );
            System.out.println("Switched to Tab 3");
            Thread.sleep(2000);
// Close Tab 3
            driver.close();
            System.out.println("Closed Tab 3");
            driver.switchTo().window(tab2);
            Assert.assertEquals(driver.getWindowHandles().size(), 2);
            Thread.sleep(1000);
// Close Tab 2
            driver.close();
            System.out.println("Closed Tab 2");
            driver.switchTo().window(tab1);
            Assert.assertEquals(driver.getWindowHandles().size(), 1);
            Thread.sleep(1000);
// Test passes before closing final tab
            System.out.println("Window Handling Test: PASSED");
// Close Tab 1
            driver.close();
            System.out.println("Closed Tab 1");
        } finally {
            try {
                driver.quit();
            } catch (org.openqa.selenium.NoSuchSessionException ignored) {
// Session already ended after closing the last tab
            }
        }
    }
}