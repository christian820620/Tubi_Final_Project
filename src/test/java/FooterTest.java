import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FooterTest extends BaseTest {
    // first test verifies if the Help Center link works
    @Test(priority = 1)
    public void helpCenter() throws InterruptedException{
        open("/");
        link("Help Center");
        Thread.sleep(500);
    }

    // second test verifies if the Terms Of Use link works
    @Test(priority = 2)
    public void termsOfUse() throws InterruptedException{
        open("/"); link("Terms of Use");
        Thread.sleep(500);
    }

    // third test verifies if the Contact Support link works
    @Test(priority = 3)
    public void contactSupport() throws InterruptedException{
        open("/"); link("Contact Support");
        Thread.sleep(500);
    }

    // fourth test verifies if the Accessibility link works
    @Test(priority = 4)
    public void accessibility() throws InterruptedException{
        open("/"); link("Accessibility");
        Thread.sleep(500);
    }

    // fifth test verifies if the Supported Devices link works
    @Test(priority = 5)
    public void supportedDevices() throws InterruptedException{
        open("/"); link("Supported Devices");
        Thread.sleep(500);
    }

}
