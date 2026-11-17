package Tests;

import PO.Android.HomePage;
import PO.Android.ListDemoPage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.util.List;
import java.util.Set;

import static io.qameta.allure.Allure.step;

public class TestVerifyFromListDemoTheQtyOfItems extends AndroidBaseTest {


    HomePage hp;
    ListDemoPage ldp;

    @Test
    public void testVerifyFromListDemoTheQtyOfItems() throws MalformedURLException, InterruptedException {

        step("List Demo-Verify the Qty of Items");
        hp = new HomePage(driver);
        ldp = hp.selectTheListDemoOption();
        List<String> items  = ldp.getAllItemsFromListDemo();

        System.out.println("TOTAL ITEMS: " + items.size());
        for (String item : items) {
            System.out.println(item);
        }
        Assert.assertTrue(items.size() > 0, "La lista no tiene items");
        Assert.assertTrue(items.size()== 30);

    }
}
