import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // first test verifies that the login page displays the correct heading
    @Test(priority = 1)
    public void loginHeading() throws InterruptedException {
        open("/login");
        Thread.sleep(1500);
        text("Welcome Back");
    }

    // second test verifies that you can input an email into the provided field
    @Test(priority = 2)
    public void emailEntry() throws InterruptedException {
        open("/login");
        Thread.sleep(1500);

        WebElement e=field("email");
        e.sendKeys("student@example.com");
        Thread.sleep(1500);

        Assert.assertEquals(e.getAttribute("value"),"student@example.com");
    }

    // third test verifies that you can enter a password into the given password field
    @Test(priority = 3)
    public void passwordMasked() throws InterruptedException {
        open("/login");
        Thread.sleep(1500);

        WebElement e=field("password");
        e.sendKeys("Example123!");
        Thread.sleep(1500);

        Assert.assertEquals(e.getAttribute("type"),"password");
        Assert.assertEquals(e.getAttribute("value"),"Example123!");
    }

    // fourth test verifies that the forgot password link exists and checks if you can interact with it
    @Test(priority = 4)
    public void forgotPasswordLink() throws InterruptedException {
        open("/login");
        Thread.sleep(2000);

        link("Forgot password?");

        click(By.linkText("Forgot password?"));
        Thread.sleep(2000);
    }

    //fifth test verifies that you can interact with the signup/register button
    @Test(priority = 5)
    public void registerNavigation() throws InterruptedException {
        open("/login");
        Thread.sleep(2000);

        click(By.linkText("Register"));
        Thread.sleep(2000);

        url("/signup");
    }

}
