package Tests;

import PO.Android.DualWebViewDemoPage;
import PO.Android.HomePage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestVerifyTwoTextFromDualWebviewDemo extends AndroidBaseTest {

    HomePage hp;
    DualWebViewDemoPage dwp;

    @Test
    public void testVerifyTwoTextFromDualWebviewDemo() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        dwp = hp.selectTheDualWebviewDemoOption();
        Assert.assertEquals(dwp.getTextNumber1(), "This is webview '1'");
        Assert.assertEquals(dwp.getTextNumber2(), "This is webview '2'");
        Thread.sleep(2000);


    }
}
