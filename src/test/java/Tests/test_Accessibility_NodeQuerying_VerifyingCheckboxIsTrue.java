package Tests;

import PO.Android.AccessibilityNodeQueryingPage;
import PO.Android.AccessibilityPage;
import PO.Android.HomePage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;


import java.net.MalformedURLException;

import static io.qameta.allure.Allure.step;


public class test_Accessibility_NodeQuerying_VerifyingCheckboxIsTrue extends AndroidBaseTest {
    HomePage hp;
    AccessibilityPage ap;
    AccessibilityNodeQueryingPage aqp;

    @Test
    public void test_Accessibility_VerifyIf3CheckboxAreChecked() throws MalformedURLException, InterruptedException {

        step("Accessibility_Node_Querying");
        hp = new HomePage(driver);
        hp.selectAccessibilityOption();
        ap = new AccessibilityPage(driver);
        ap.selectAccessibilityNodeQuerying();
        aqp = new AccessibilityNodeQueryingPage(driver);
        aqp.printAllItemNames();
        aqp.printAllCheckboxStates();
        long checkedCount = aqp.countCheckedCheckboxes();
        Assert.assertEquals(checkedCount, 3, "El número de checkboxes seleccionados no es 3");


    }
}
