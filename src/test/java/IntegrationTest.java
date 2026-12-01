import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IntegrationTest extends BaseTest {
    @Test(priority = 1)
    public void homeToPopularCatalog() {
        open("/"); click(By.partialLinkText("Most Popular")); url("/category/most_popular"); Assert.assertTrue(visible(CONTENT).isDisplayed());
    }

    @Test(priority = 2)
    public void catalogToContent() {
        open("/category/most_popular"); WebElement e=visible(CONTENT); String target=e.getAttribute("href"); click(CONTENT); wait.until(d -> !d.getCurrentUrl().contains("/category/most_popular")); Assert.assertEquals(java.net.URI.create(driver.getCurrentUrl()).getPath(),java.net.URI.create(target).getPath());
    }

    @Test(priority = 3)
    public void loginRegisterLogin() {
        open("/login"); click(By.linkText("Register")); url("/signup"); click(By.linkText("Sign In")); url("/login"); text("Welcome Back");
    }

    @Test(priority = 4)
    public void loginFormRetainsEmail() {
        open("/login"); WebElement e=field("email"); e.sendKeys("student@example.com"); field("password").sendKeys("Example123!"); Assert.assertEquals(e.getAttribute("value"),"student@example.com");
    }

    @Test(priority = 5)
    public void catalogBackToHome() {
        open("/"); click(By.partialLinkText("Most Popular")); url("/category/most_popular"); driver.navigate().back(); wait.until(d -> java.net.URI.create(d.getCurrentUrl()).getPath().equals("/")); text("Recommended");
    }

}
