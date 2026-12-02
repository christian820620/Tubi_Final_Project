import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class HomePageTest extends BaseTest {
    // first test checks the homepage of tubi and makes sure it's correct
    @Test(priority = 1)
    public void homeTitle() throws InterruptedException{
        open("/");

        new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> !d.getTitle().isEmpty());

        System.out.println("Page Title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("tubi"));
        Thread.sleep(750);
    }

    // second test verifies the recommended section is on the homepage
    @Test(priority = 2)
    public void recommendedSection() throws InterruptedException{
        open("/"); text("Recommended");
        Thread.sleep(750);
    }

    // third test verifies the most popular section is on the homepage
    @Test(priority = 3)
    public void popularSection() throws InterruptedException{
        open("/"); text("Most Popular");
        Thread.sleep(750);
    }

    // fourth test verifies the content cards are on the homepage
    @Test(priority = 4)
    public void contentCards() throws InterruptedException{
        open("/"); Assert.assertTrue(visible(CONTENT).isDisplayed());
        Thread.sleep(750);
    }

    // fifth test verifies the tubi homepage has a secure connection
    @Test(priority = 5)
    public void secureConnection() throws InterruptedException{
        open("/"); Assert.assertTrue(driver.getCurrentUrl().startsWith("https://"));
        Thread.sleep(750);
    }

}
