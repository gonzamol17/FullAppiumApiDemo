package Tests;

import PO.Android.AnimationPage;
import PO.Android.HomePage;
import PO.Android.WebViewDemoPage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestVerifyToSeeAPopUpIfYouTipAWrongUrlFromWebviewDemo extends AndroidBaseTest {

    HomePage hp;
    AnimationPage ap;
    WebViewDemoPage wdp;


    @Test
    public void testVerifyToSeeAPopUpIfYouTipAWrongUrlFromWebviewDemo() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        wdp = hp.selectTheWebViewOption();
        String url = "https://appiumpro.com.";
        wdp.typeTheUrl(url);
        wdp.selectTheGoBtnUrl();
        String textFromPopUp = wdp.showTheTextFromPopUp();
        Assert.assertTrue(textFromPopUp.contains("you are not allowed"));
        Assert.assertTrue(wdp.isVisibleThePopUp());
        wdp.closeThePopUp();
        Assert.assertFalse(wdp.isVisibleThePopUp());
        Thread.sleep(2000);


    }
}
