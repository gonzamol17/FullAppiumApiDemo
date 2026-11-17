package Tests;

import PO.Android.EchoBoxPage;
import PO.Android.HomePage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestVerifyThatTurnBackTheEchoBoxIsClean extends AndroidBaseTest {

    HomePage hp;
    EchoBoxPage ebp;

    @Test
    public void testVerifyThatTurnBackTheEchoBoxIsClean() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        ebp = hp.selectTheEchoBoxOption();
        String firstText = "first text";
        String secondText = "second text";
        ebp.writeAndSaveText(firstText);
        ebp.writeAndSaveText(secondText);
        Assert.assertEquals(secondText, ebp.showMeTextTypedIntoTheBox());
        ebp.goBack();
        hp.selectTheEchoBoxOption();
        ebp.showMeTextTypedIntoTheBox();
        Assert.assertEquals("Say something new", ebp.showMeTextTypedIntoTheBox(), "El texto mostrado no es el esperado");
        Thread.sleep(2000);


    }


}
