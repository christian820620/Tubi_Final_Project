import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IntegrationTest extends BaseTest {

    // first test you can select the menu button
    @Test(priority = 1)
    public void menuButton() throws InterruptedException{
        open("/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[.//svg[@data-test-id='icons-menu']]")
        ));

        Thread.sleep(1500);

        text("Close");
    }

    // second test verifies that you can select one of the options in the popular catalog
    @Test(priority = 2)
    public void catalogToContent() throws InterruptedException{
        open("/category/most_popular");
        Thread.sleep(2000);

        WebElement e=visible(CONTENT); String target=e.getAttribute("href"); click(CONTENT);

        wait.until(d -> !d.getCurrentUrl().contains("/category/most_popular"));
        Assert.assertEquals(java.net.URI.create(driver.getCurrentUrl()).getPath(),java.net.URI.create(target).getPath());
        Thread.sleep(2500);
    }

    // third test verifies that the user can navigate to the register page fom the login page
    // and from the sign-up page to the sign-in page
    @Test(priority = 3)
    public void loginRegisterLogin() throws InterruptedException{
        open("/login");
        Thread.sleep(2000);

        click(By.linkText("Register"));
        Thread.sleep(2000);

        url("/signup");
        Thread.sleep(2000);

        click(By.linkText("Sign In"));
        Thread.sleep(2000);

        url("/login");
        Thread.sleep(2000);

        text("Welcome Back");
    }

    // fourth test
    @Test(priority = 4)
    public void loginFormRetainsEmail() throws InterruptedException{
        open("/login");
        Thread.sleep(2000);

        WebElement e=field("email");
        Thread.sleep(2000);

        e.sendKeys("student@example.com");
        Thread.sleep(2000);

        field("password").sendKeys("Example123!");
        Thread.sleep(2000);

        Assert.assertEquals(e.getAttribute("value"),"student@example.com");
    }

    // fifth test verifies that you can navigate from the home page to the most popular page
    // then back to the home page
    @Test(priority = 5)
    public void catalogBackToHome() throws InterruptedException{
        open("/");
        Thread.sleep(2000);

        click(By.partialLinkText("Most Popular"));
        Thread.sleep(2000);

        url("/category/most_popular");
        Thread.sleep(2000);

        driver.navigate().back();
        Thread.sleep(2000);

        wait.until(d -> java.net.URI.create(d.getCurrentUrl()).getPath().equals("/"));
        Thread.sleep(2000);

        text("Recommended");
    }

}
