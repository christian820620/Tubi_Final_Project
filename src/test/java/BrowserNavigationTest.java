import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

// this test the browser navigation
public class BrowserNavigationTest extends BaseTest {

    // first test to check the login
    @Test(priority = 1)
    public void homeToLogin()  throws InterruptedException{
        open("/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("button:has(svg path[d^='M19.066 17.652'])")
        ));
        dismissPopup();

        Thread.sleep(1500);
        click(By.linkText("Sign In"));

        Thread.sleep(1500);
        url("/login");
    }


    // second test checks the registration button
    @Test(priority = 2)
    public void homeToRegister() throws InterruptedException{
        open("/");
        Thread.sleep(1500);

        click(By.linkText("Register"));
        Thread.sleep(1500);

        url("/signup");
    }


    // third test checks the backwards navigation button
    @Test(priority = 3)
    public void backNavigation() throws InterruptedException{
        Thread.sleep(1500);
        open("/login");// opens the login page

        Thread.sleep(1500);
        open("/signup");// opens the signup page

        Thread.sleep(1500);
        driver.navigate().back(); // navigates back to the signup page
        Thread.sleep(1500);

        url("/login");
        text("Welcome Back");
    }


    // fourth test checks the forward navigation button
    @Test(priority = 4)
    public void forwardNavigation() throws InterruptedException{
        Thread.sleep(1500);
        open("/login");
        Thread.sleep(1500);

        open("/signup");
        Thread.sleep(1500);

        driver.navigate().back(); // navigates backwards so you can navigate forward
        Thread.sleep(1500);


        url("/login");
        driver.navigate().forward(); // navigates forward
        Thread.sleep(1500);

        url("/signup");
    }


    // fifth test checks the refresh page button
    @Test(priority = 5)
    public void refreshCatalog() throws InterruptedException{
        Thread.sleep(1500);
        open("/category/most_popular");
        Thread.sleep(1500);

        driver.navigate().refresh();
        Thread.sleep(1500);

        text("Most Popular");

        Assert.assertTrue(visible(CONTENT).isDisplayed());
    }

}
