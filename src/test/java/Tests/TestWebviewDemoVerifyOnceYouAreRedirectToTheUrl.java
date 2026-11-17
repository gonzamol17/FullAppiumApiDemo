package Tests;

import PO.Android.AnimationPage;
import PO.Android.ClipboardDemoPage;
import PO.Android.HomePage;
import PO.Android.WebViewDemoPage;
import TestUtils.AndroidBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.time.Duration;
import java.util.Set;

public class TestWebviewDemoVerifyOnceYouAreRedirectToTheUrl extends AndroidBaseTest {

    HomePage hp;
    AnimationPage ap;
    WebViewDemoPage wdp;


    @Test
    public void testWebviewDemoVerifyOnceYouAreRedirectToTheUrl() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        wdp = hp.selectTheWebViewOption();
        String url = "https://appiumpro.com";
        wdp.typeTheUrl(url);
        wdp.selectTheGoBtnUrl();
        //driver.context("WEBVIEW_com.appiumpro.the_app");
        //System.out.println(wdp.showTheTitleFromAppiumPro());
        Assert.assertEquals(url, wdp.getUrlInputValue());
        wdp.selectTheClearBtn();
        Thread.sleep(2000);


    }
}
