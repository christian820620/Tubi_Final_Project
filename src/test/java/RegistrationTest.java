import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {
    @Test(priority = 1)
    public void registrationHeading() {
        open("/signup"); text("get you set up");
    }

    @Test(priority = 2)
    public void firstNameEntry() {
        open("/signup"); WebElement e=visible(By.cssSelector("input[autocomplete=given-name], input[name*=name], input[placeholder*=Name], input[type=text]")); e.sendKeys("Student"); Assert.assertEquals(e.getAttribute("value"),"Student");
    }

    @Test(priority = 3)
    public void registrationEmail() {
        open("/signup"); WebElement e=field("email"); e.sendKeys("student@example.com"); Assert.assertEquals(e.getAttribute("value"),"student@example.com");
    }

    @Test(priority = 4)
    public void registrationPassword() {
        open("/signup"); WebElement e=field("password"); e.sendKeys("Example123!"); Assert.assertEquals(e.getAttribute("value"),"Example123!");
    }

    @Test(priority = 5)
    public void signInNavigation() {
        open("/signup"); click(By.linkText("Sign In")); url("/login");
    }

}
