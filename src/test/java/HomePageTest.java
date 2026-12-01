import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    @Test(priority = 1)
    public void homeTitle() {
        open("/"); Assert.assertTrue(driver.getTitle().toLowerCase().contains("tubi"));
    }

    @Test(priority = 2)
    public void recommendedSection() {
        open("/"); text("Recommended");
    }

    @Test(priority = 3)
    public void popularSection() {
        open("/"); text("Most Popular");
    }

    @Test(priority = 4)
    public void contentCards() {
        open("/"); Assert.assertTrue(visible(CONTENT).isDisplayed());
    }

    @Test(priority = 5)
    public void secureConnection() {
        open("/"); Assert.assertTrue(driver.getCurrentUrl().startsWith("https://"));
    }

}
