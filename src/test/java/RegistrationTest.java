import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    // first test verifies that you can access the registration page
    @Test(priority = 1)
    public void registrationHeading() throws InterruptedException{
        open("/signup");
        Thread.sleep(1500);
        text("get you set up");
    }

    // second test verifies if you can input correct information into the given fields
    @Test(priority = 2)
    public void firstNameEntry() throws InterruptedException{
        open("/signup");
        Thread.sleep(1500);

        WebElement e=visible(By.id("firstName-field"));
        e.sendKeys("Student");
        Thread.sleep(1000);

        WebElement r=field("email");
        r.sendKeys("student@example.com");
        Thread.sleep(1000);

        WebElement t=field("password");
        t.sendKeys("Example123!");
        Thread.sleep(1000);

        Assert.assertEquals(t.getAttribute("value"),"Example123!");
        Assert.assertEquals(r.getAttribute("value"),"student@example.com");
        Assert.assertEquals(e.getAttribute("value"),"Student");
    }


    // third test checks if the email field can detect an incorrect email
    @Test(priority = 3)
    public void incorrectEmail() throws InterruptedException{
        open("/signup");
        Thread.sleep(1500);

        WebElement e=field("email");
        e.sendKeys("example.com");
        WebElement r=visible(By.id("firstName-field"));
        r.sendKeys("a");
        Thread.sleep(2000);

        text("Invalid email address");
    }


    // fourth test checks if the password field can detect a password that's too short
    @Test(priority = 4)
    public void shortPassword() throws InterruptedException{
        open("/signup");
        Thread.sleep(1500);

        WebElement e=field("password");
        e.sendKeys("Ex");
        WebElement r=visible(By.id("firstName-field"));
        r.sendKeys("a");
        Thread.sleep(2000);

        text("Length must be between 6 and 30");
    }


    // fifth test checks if the sign-in button works
    @Test(priority = 5)
    public void signInNavigation() throws InterruptedException{
        open("/signup");
        Thread.sleep(1500);

        click(By.linkText("Sign In"));
        Thread.sleep(1500);

        url("/login");
    }

}
