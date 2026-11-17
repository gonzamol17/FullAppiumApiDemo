package Tests;

import PO.Android.HomePage;
import PO.Android.LoginPage;
import TestUtils.AndroidBaseTest;
import Utils.DataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestFailedLoginScreenWithDataProvider extends AndroidBaseTest {

    HomePage hp;
    LoginPage lp;

    @Test(dataProvider = "invalidLoginData", dataProviderClass = DataProviders.class)
    public void testFailedLoginWithDataProvider(String user, String pass, String expectedMsg) throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        lp = hp.selectTheLoginScreenOption();
        lp.doLoginAction(user, pass);
        Assert.assertEquals(expectedMsg, lp.showWrongLoginMsg());
        Thread.sleep(2000);


    }
}
