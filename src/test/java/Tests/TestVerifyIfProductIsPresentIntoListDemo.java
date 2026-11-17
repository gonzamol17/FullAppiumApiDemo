package Tests;

import PO.Android.HomePage;
import PO.Android.ListDemoPage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.util.List;

import static io.qameta.allure.Allure.step;

public class TestVerifyIfProductIsPresentIntoListDemo extends AndroidBaseTest {

    HomePage hp;
    ListDemoPage ldp;

    @Test
    public void testVerifyIfProductIsPresentIntoListDemo() throws MalformedURLException, InterruptedException {

        step("List Demo-Verify the Qty of Items");
        hp = new HomePage(driver);
        ldp = hp.selectTheListDemoOption();
        String searchItem = "SAP";
        boolean isFound = ldp.isItemPresent(searchItem);
        if (isFound) {
            System.out.println("Found item: " + searchItem);
        } else {
            System.out.println("Item NOT found: " + searchItem);
        }
        Assert.assertTrue(isFound, "Item was not found in the list: " + searchItem);
    }

}
