import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTabsTest extends BaseTest {

    // first test you can select the browse button
    @Test(priority = 1)
    public void browseLink() throws InterruptedException{
        open("/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("button:has(svg path[d^='M19.066 17.652'])")
        ));
        dismissPopup();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("button:has(svg[data-test-id='icons-arrowhead-down'])")
        )).click();

        Thread.sleep(2000);

        text("All Categories");
    }


    // second test verifies that you can select the movies link
    @Test(priority = 2)
    public void moviesLink() throws InterruptedException{
        open("/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Movies")
        )).click();

        Thread.sleep(2000);
    }


    // third test verifies that the user can select the tv shows link
    @Test(priority = 3)
    public void showsLink() throws InterruptedException{
        open("/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("TV Shows")
        )).click();

        Thread.sleep(2000);
    }


    // fourth test verifies that you can select the Live TV link
    @Test(priority = 4)
    public void liveLink() throws InterruptedException{
        open("/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.linkText("Live TV")
        )).click();

        Thread.sleep(2000);
    }


    // fifth test verifies that you can select the Espanol link
    @Test(priority = 5)
    public void spanishLink() throws InterruptedException{
        open("/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[@role='menuitem' and normalize-space()='Español']")
        )).click();

        Thread.sleep(2000);
    }


    // sixth test verifies that you can select the tubi kids link
    @Test(priority = 6)
    public void kidsLink() throws InterruptedException{
        open("/");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[@role='menuitem' and normalize-space()='Tubi Kids']")
        )).click();

        Thread.sleep(2000);
    }


}
