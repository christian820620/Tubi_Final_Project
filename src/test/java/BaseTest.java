import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import org.testng.*;
import org.testng.annotations.*;
import java.time.Duration;
import java.nio.file.*;
import java.util.*;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final String HOME = "https://tubitv.com";
    protected static final By CONTENT = By.cssSelector("a[href*='/movies/'], a[href*='/tv-shows/'], a[href*='/series/']");
    @BeforeClass public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    protected void open(String path) {
        driver.get(HOME + path);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        dismissPopup();
    }
    protected void dismissPopup() {
        for (WebElement e : driver.findElements(By.cssSelector("#onetrust-accept-btn-handler, #onetrust-reject-all-handler"))) {
            if (e.isDisplayed() && e.isEnabled()) { e.click(); break; }
        }
    }
    protected WebElement visible(By by) {
        return wait.until(d -> d.findElements(by).stream().filter(WebElement::isDisplayed).findFirst().orElse(null));
    }
    protected void text(String expected) {
        wait.until(d -> d.findElement(By.tagName("body")).getText().toLowerCase(Locale.ROOT).contains(expected.toLowerCase(Locale.ROOT)));
        Assert.assertTrue(driver.findElement(By.tagName("body")).getText().toLowerCase(Locale.ROOT).contains(expected.toLowerCase(Locale.ROOT)));
    }
    protected void link(String label) {
        WebElement e = visible(By.linkText(label));
        Assert.assertTrue(e.isEnabled());
        Assert.assertFalse(e.getAttribute("href").isBlank());
    }
    protected void click(By by) {
        dismissPopup();
        WebElement e = visible(by);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", e);
        wait.until(ExpectedConditions.elementToBeClickable(e)).click();
    }
    protected void url(String part) { Assert.assertTrue(wait.until(ExpectedConditions.urlContains(part))); }
    protected WebElement field(String type) { return visible(By.cssSelector("input[type='" + type + "']")); }
    protected void catalog(String path, String heading) {
        open(path); text(heading); Assert.assertTrue(visible(CONTENT).isDisplayed());
    }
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
    @AfterClass(alwaysRun=true) public void teardown() { if (driver != null) driver.quit(); }
}
