import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FooterTest extends BaseTest {
    @Test(priority = 1)
    public void helpCenter() {
        open("/"); link("Help Center");
    }

    @Test(priority = 2)
    public void termsOfUse() {
        open("/"); link("Terms of Use");
    }

    @Test(priority = 3)
    public void contactSupport() {
        open("/"); link("Contact Support");
    }

    @Test(priority = 4)
    public void accessibility() {
        open("/"); link("Accessibility");
    }

    @Test(priority = 5)
    public void supportedDevices() {
        open("/"); link("Supported Devices");
    }

}
