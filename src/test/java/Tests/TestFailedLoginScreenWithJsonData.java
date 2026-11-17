package Tests;

import PO.Android.HomePage;
import PO.Android.LoginPage;
import TestUtils.AndroidBaseTest;
import Utils.DataProviders;
import Utils.JsonDataProviders;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestFailedLoginScreenWithJsonData extends AndroidBaseTest {


    HomePage hp;
    LoginPage lp;

    @Test(dataProvider = "loginDataFromJson", dataProviderClass = JsonDataProviders.class)
    public void testFailedLoginWithJsonFile(String user, String pass, String expectedMsg) throws InterruptedException {

        hp = new HomePage(driver);
        lp = hp.selectTheLoginScreenOption();
        lp.doLoginAction(user, pass);
        Assert.assertEquals(lp.showWrongLoginMsg(), expectedMsg);


    }
}
