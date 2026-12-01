import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserNavigationTest extends BaseTest {
    @Test(priority = 1)
    public void homeToLogin() {
        open("/"); click(By.linkText("Sign In")); url("/login");
    }

    @Test(priority = 2)
    public void homeToRegister() {
        open("/"); click(By.linkText("Register")); url("/signup");
    }

    @Test(priority = 3)
    public void backNavigation() {
        open("/login"); open("/signup"); driver.navigate().back(); url("/login"); text("Welcome Back");
    }

    @Test(priority = 4)
    public void forwardNavigation() {
        open("/login"); open("/signup"); driver.navigate().back(); url("/login"); driver.navigate().forward(); url("/signup");
    }

    @Test(priority = 5)
    public void refreshCatalog() {
        open("/category/most_popular"); driver.navigate().refresh(); text("Most Popular"); Assert.assertTrue(visible(CONTENT).isDisplayed());
    }

}
