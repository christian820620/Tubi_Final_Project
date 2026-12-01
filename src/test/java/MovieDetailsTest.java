import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MovieDetailsTest extends BaseTest {
    private void movie() { open("/movies/550824/the-hunger-games"); }
    @Test(priority = 1)
    public void movieTitle() {
        movie(); Assert.assertTrue(visible(By.tagName("h1")).getText().toLowerCase().contains("hunger games"));
    }

    @Test(priority = 2)
    public void releaseYear() {
        movie(); text("2012");
    }

    @Test(priority = 3)
    public void ageRating() {
        movie(); text("PG-13");
    }

    @Test(priority = 4)
    public void genre() {
        movie(); text("Sci-Fi");
    }

    @Test(priority = 5)
    public void watchlistControl() {
        movie(); text("Add to My List");
    }

}
