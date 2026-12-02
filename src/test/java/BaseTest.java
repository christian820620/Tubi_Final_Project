import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import org.testng.*;
import org.testng.annotations.*;
import java.time.Duration;
import java.nio.file.*;
import java.util.*;

// We make Base test to establish tools for the other classes to use when testing the website
public abstract class BaseTest {
    protected WebDriver driver; // Allows the other classes to interact with the website
    protected WebDriverWait wait; // Allows for waits so the classes can wait for certain elements to be available
    protected static final String HOME = "https://tubitv.com"; // Establishes the website were going to be testing

    // Certain types of content is what were going to be looking for and testing mainly so we make a shortcut that the
    // classes can use to find the desired content easier such as movies, TV shows, and series. We do this by href.
    protected static final By CONTENT = By.cssSelector("a[href*='/movies/'], a[href*='/tv-shows/'], a[href*='/series/']");

    // We run this before test methods so we can set up our test environment
    @BeforeClass public void setup() {

        // Allows us to open up chrome already maximized and makes it so it doesn't have to wait for the whole page to load
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        // Opens up Chrome and gives Selenium control of it also has a timeout if the page doesn't load within 45 seconds
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Establishes a way for the test cases to open the Tubi website easier by using an already established variable (Home)
    // and whatever path is being tested, it also uses a wait so the test can run properly
    protected void open(String path) {
        driver.get(HOME + path);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        dismissPopup(); // closes any popups that might show up and mess with the tests
    }

    // Closes any popups that might show up and mess with the code
    protected void dismissPopup() {
        for (WebElement e : driver.findElements(By.cssSelector("#onetrust-accept-btn-handler, #onetrust-reject-all-handler, button:has(svg path[d^='M19.066 17.652'])"))) {
            if (e.isDisplayed() && e.isEnabled()) { e.click(); break; }
        }
    }

    // Establishes a wait for the tests to use that waits for certain elements to be visible
    protected WebElement visible(By by) {
        return wait.until(d -> d.findElements(by).stream().filter(WebElement::isDisplayed).findFirst().orElse(null));
    }

    // Establishes a way for the test to wait for certain text to appear so that it can be located
    protected void text(String expected) {
        wait.until(d -> d.findElement(By.tagName("body")).getText().toLowerCase(Locale.ROOT).contains(expected.toLowerCase(Locale.ROOT)));
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().toLowerCase(Locale.ROOT).contains(expected.toLowerCase(Locale.ROOT)));
    }

    // Establishes a method for the test to check if a link exists and can be used
    protected void link(String label) {
        WebElement e = visible(By.linkText(label));


        Assert.assertTrue(e.isEnabled());
        Assert.assertFalse(e.getAttribute("href").isBlank());
    }

    // Establishes a way for the tests to be able to find an element by scrolling to it and clicking on it
    protected void click(By by) {
        dismissPopup();
        WebElement e = visible(by);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", e);
        wait.until(ExpectedConditions.elementToBeClickable(e)).click();
    }

    // Checks if the current url contains a certain piece of text
    protected void url(String part) {
        Assert.assertTrue(
                wait.until(ExpectedConditions.urlContains(part))
        );
    }

    // Finds an HTML input field based on its type
    protected WebElement field(String type) {
        return visible(
                By.cssSelector("input[type='" + type + "']")
        );
    }

    // Checks to make sure you're on either movie, tv show, or series
    protected void catalog(String path, String heading) {
        open(path); text(heading); Assert.assertTrue(visible(CONTENT).isDisplayed());
    }

    // Takes a screenshot after you have completed the test and lets you know whether the test was a success or a failure
    @AfterMethod(alwaysRun=true) public void evidence(ITestResult result) {
        if (driver == null) return;
        if (!result.isSuccess()) {
            try {
                Path dir = Path.of("screenshots"); Files.createDirectories(dir);
                Files.write(dir.resolve(getClass().getSimpleName()+"_"+result.getName()+".png"), ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES));
            } catch (Exception e) { System.err.println("Screenshot unavailable: " + e.getMessage()); }
        }
        System.out.println(getClass().getSimpleName()+"."+result.getName()+": "+(result.isSuccess()?"PASS":"NOT PASSED"));
    }

    // closes the browser once the test is finished
    @AfterClass(alwaysRun=true) public void teardown() { if (driver != null) driver.quit(); }
}
