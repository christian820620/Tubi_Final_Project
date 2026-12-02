import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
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


    // second test verifies the content cards are on the homepage
    @Test(priority = 2)
    public void contentCards() throws InterruptedException{
        open("/"); Assert.assertTrue(visible(CONTENT).isDisplayed());
        Thread.sleep(750);
    }


    // third test verifies the tubi homepage has a secure connection
    @Test(priority = 3)
    public void secureConnection() throws InterruptedException{
        open("/"); Assert.assertTrue(driver.getCurrentUrl().startsWith("https://"));
        Thread.sleep(750);
    }


    // fourth test verifies the recommended section is on the homepage
    @Test(priority = 4)
    public void recommendedSection() throws InterruptedException{
        open("/");

        text("Recommended");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.web-row-header__title"))).click();

        Thread.sleep(2000);
    }


    // fifth test verifies that the user can click on the movie night section
    @Test(priority = 5)
    public void movieSection() throws InterruptedException{
        open("/");


        text("Movie Night");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='/category/movie_night']")
        )).click();

        Thread.sleep(2000);
    }


    // sixth test verifies that the user can click on the most popular section
    @Test(priority = 6)
    public void popularSection() throws InterruptedException{
        open("/");


        text("Most Popular");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='/category/most_popular']")
        )).click();

        Thread.sleep(3000);
    }


    // seventh test verifies if you can click the search button
    @Test(priority = 7)
    public void searchTest() throws InterruptedException{
        open("/");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='/search']")
        )).click();

        Thread.sleep(3000);

    }
}
