package Tests;

import PO.Android.AccessibilityNodeQueryingPage;
import PO.Android.AccessibilityPage;
import PO.Android.HomePage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.util.List;

import static io.qameta.allure.Allure.step;

public class TestVerifyAllItemsFromHomePage extends AndroidBaseTest {

    HomePage hp;

    @Test
    public void testVerifyIfAllItemsFromHomePageIsPresent() throws MalformedURLException, InterruptedException {

        step("Accessibility_Node_Querying");
        hp = new HomePage(driver);
        List<String> expectedHomeItems = List.of(
                "Access'ibility",
                "Accessibility",
                "Animation",
                "App",
                "Content",
                "Graphics",
                "Media",
                "NFC",
                "OS",
                "Preference",
                "Text",
                "Views"
        );
        List<String> actualHomeItems =hp.getAllItemsFromHome();
        for (int i = 0; i < actualHomeItems.size(); i++) {
            System.out.println("Item " + (i + 1) + ": " + actualHomeItems.get(i));
        }
        Assert.assertEquals(actualHomeItems, expectedHomeItems,"La lista del Home no coincide con la esperada"
        );

    }

}
