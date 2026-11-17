package Tests;

import PO.Android.HomePage;
import PO.Android.LoginPage;
import TestUtils.AndroidBaseTest;
import Utils.JsonDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestVerifyLoginWithoutCredentials extends AndroidBaseTest {


    HomePage hp;
    LoginPage lp;

    @Test
    public void testVerifyLoginWithoutCredentials() throws InterruptedException {

        hp = new HomePage(driver);
        lp = hp.selectTheLoginScreenOption();
        lp.tapLoginButton();
        lp.okBtnToClosePopUpWithInvalidCredential();
        Assert.assertTrue(lp.getLoginTitle(), "El título de Login no está visible");
        Thread.sleep(2000);



    }
}
