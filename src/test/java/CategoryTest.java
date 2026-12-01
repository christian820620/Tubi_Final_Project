import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CategoryTest extends BaseTest {
    @Test(priority = 1)
    public void moviesCatalog() {
        catalog("/category/movies","Movies");
    }

    @Test(priority = 2)
    public void recentlyAdded() {
        catalog("/category/recently_added","Recently Added");
    }

    @Test(priority = 3)
    public void mostPopular() {
        catalog("/category/most_popular","Most Popular");
    }

    @Test(priority = 4)
    public void trending() {
        catalog("/category/trending","Trending");
    }

    @Test(priority = 5)
    public void entertainment() {
        catalog("/category/entertainment","Entertainment");
    }

}
