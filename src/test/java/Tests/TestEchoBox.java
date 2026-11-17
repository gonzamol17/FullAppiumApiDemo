package Tests;

import PO.Android.EchoBoxPage;
import PO.Android.HomePage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestEchoBox extends AndroidBaseTest {

    HomePage hp;
    EchoBoxPage ebp;

    @Test
    public void testEchoBox() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        ebp = hp.selectTheEchoBoxOption();
        Assert.assertEquals("Echo Screen", ebp.getMainTitle());
        String txtTyped = "Siempre al Top";
        ebp.typeToSaySomething(txtTyped);
        ebp.selectBtnSave();
        Assert.assertEquals("Here's what you said before:", ebp.getMsgPrePopulated());
        Assert.assertEquals(txtTyped, ebp.getTextTypedManually(txtTyped));
        Thread.sleep(2000);


    }
}
