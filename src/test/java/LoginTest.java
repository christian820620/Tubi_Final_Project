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


    // second test verifies that you can enter in information to the login fields and log in
    @Test(priority = 2)
    public void loginInformation() throws InterruptedException {
        open("/login");
        Thread.sleep(1500);

        WebElement e=field("email");
        e.sendKeys("student@example.com");
        Thread.sleep(1500);

        WebElement r=field("password");
        r.sendKeys("Example123!");
        Thread.sleep(1500);

        Assert.assertEquals(e.getAttribute("value"),"student@example.com");
        Assert.assertEquals(r.getAttribute("type"),"password");
        Assert.assertEquals(r.getAttribute("value"),"Example123!");

        Thread.sleep(1000);
        driver.findElement(By.name("submit")).click();
        Thread.sleep(2000);
    }


    // third test verifies that the forgot password link exists and checks if you can interact with it
    @Test(priority = 3)
    public void forgotPasswordLink() throws InterruptedException {
        open("/login");
        Thread.sleep(2000);

        link("Forgot password?");

        click(By.linkText("Forgot password?"));
        Thread.sleep(2000);
    }


    // fourth test verifies that you can interact with the signup/register button
    @Test(priority = 4)
    public void registerNavigation() throws InterruptedException {
        open("/login");
        Thread.sleep(2000);

        click(By.linkText("Register"));
        Thread.sleep(2000);

        url("/signup");
    }


    // fifth test checks to see if the terms of use link works
    @Test(priority = 5)
    public void termsLink() throws InterruptedException {
        open("/login");
        Thread.sleep(1000);
        driver.findElement(By.linkText("Terms of Use")).click();
        Thread.sleep(1500);

    }


    // sixth test checks whether you can access the privacy policy link
    @Test(priority = 6)
    public void privacyLink() throws InterruptedException {
        open("/login");
        Thread.sleep(500);

        driver.findElement(By.linkText("Privacy Policy")).click();
        Thread.sleep(2000);

    }


}
