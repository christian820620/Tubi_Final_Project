import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CategoryTest extends BaseTest {

    // first test checks the movie catalog
    @Test(priority = 1)
    public void moviesCatalog() throws InterruptedException{
        catalog("/category/movies","Movies");
        Thread.sleep(3000);
    }


    // second test checks the recently added
    @Test(priority = 2)
    public void recentlyAdded() throws InterruptedException{
        catalog("/category/recently_added","Recently Added");
        Thread.sleep(3000);
    }


    // third test checks the most popular
    @Test(priority = 3)
    public void mostPopular() throws InterruptedException{
        catalog("/category/most_popular","Most Popular");
        Thread.sleep(3000);
    }


    // fourth test checks the trending
    @Test(priority = 4)
    public void trending() throws InterruptedException{
        catalog("/category/trending","Trending");
        Thread.sleep(3000);
    }


    // fifth test checks the entertainment
    @Test(priority = 5)
    public void entertainment() throws InterruptedException{
        catalog("/category/entertainment","Entertainment");
        Thread.sleep(3000);
    }


}
