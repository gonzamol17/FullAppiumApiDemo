package Tests;

import PO.Android.AnimationPage;
import PO.Android.ClipboardDemoPage;
import PO.Android.HomePage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class TestClipboardDemo extends AndroidBaseTest {

    HomePage hp;
    AnimationPage ap;
    ClipboardDemoPage cpd;



    @Test
    public void testVerifyTheClipboardFuncionality() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        cpd = hp.selectTheClipBoardOption();
        String textToWrite = "Gonzalo";
        cpd.typeText(textToWrite);
        cpd.setClipboardText();
        cpd.refreshClipboardText();
        Assert.assertEquals(cpd.getTextFromTextBox(), textToWrite);
        Assert.assertEquals(cpd.getTheNewTextOnceYouRefresh(), "Here's the clipboard text:");
        String textToWrite1 = "Otra vez";
        String combinedText = textToWrite+" "+textToWrite1;
        cpd.typeText(combinedText);
        cpd.setClipboardText();
        cpd.refreshClipboardText();
        String finalText = cpd.getTextFromTextBox();
        Assert.assertEquals(finalText, combinedText, "El texto copiado no contiene ambos textos.");
        String copiedText = cpd.getTheNewTextOnceYouRefresh();  // Obtener el texto refrescado
        Assert.assertEquals(copiedText, "Here's the clipboard text:", "El título no es el esperado.");

    }
}
