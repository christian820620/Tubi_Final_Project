import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MovieDetailsTest extends BaseTest {
    //sets up the movie were going to be testing
    private void movie() { open("/movies/100047438/spider-man-homecoming"); }

    // first test verifies that the name matches the movie that is selected
    @Test(priority = 1)
    public void movieTitle() throws InterruptedException{
        movie();
        Thread.sleep(1000);
        Assert.assertTrue(visible(By.tagName("h1")).getText().toLowerCase().contains("spider-man: homecoming"));
    }


    @Test(priority = 2)
    public void releaseYear() throws InterruptedException{
        movie();
        Thread.sleep(1000);

        text("2017");
    }


    @Test(priority = 3)
    public void ageRating() throws InterruptedException{
        movie();
        Thread.sleep(1000);

        text("PG-13");
    }


    @Test(priority = 4)
    public void genre() throws InterruptedException{
        movie();
        Thread.sleep(1000);
        text("Sci-Fi");
    }


    @Test(priority = 5)
    public void remindMe() throws InterruptedException{
        movie();
        Thread.sleep(1000);
        Assert.assertTrue(visible(By.cssSelector("button:has(svg[data-test-id='icons-bell-notification'])")).isDisplayed());
    }


}
