package Tests;

import PO.Android.HomePage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestVerifyTheTitleFromHomePage extends AndroidBaseTest {

    HomePage hp;

    @Test
    public void testVerifyTheTitleFromHomePage() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        Assert.assertEquals(hp.getMainTitleFromHome(), "TheApp");

    }
}
