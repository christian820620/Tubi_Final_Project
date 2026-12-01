import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test(priority = 1)
    public void loginHeading() {
        open("/login"); text("Welcome Back");
    }

    @Test(priority = 2)
    public void emailEntry() {
        open("/login"); WebElement e=field("email"); e.sendKeys("student@example.com"); Assert.assertEquals(e.getAttribute("value"),"student@example.com");
    }

    @Test(priority = 3)
    public void passwordMasked() {
        open("/login"); WebElement e=field("password"); e.sendKeys("Example123!"); Assert.assertEquals(e.getAttribute("type"),"password"); Assert.assertEquals(e.getAttribute("value"),"Example123!");
    }

    @Test(priority = 4)
    public void forgotPasswordLink() {
        open("/login"); link("Forgot password?");
    }

    @Test(priority = 5)
    public void registerNavigation() {
        open("/login"); click(By.linkText("Register")); url("/signup");
    }

}
