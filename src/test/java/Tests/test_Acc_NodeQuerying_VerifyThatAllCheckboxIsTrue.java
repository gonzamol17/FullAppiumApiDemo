package Tests;

import PO.Android.AccessibilityNodeQueryingPage;
import PO.Android.AccessibilityPage;
import PO.Android.HomePage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.net.MalformedURLException;
import static io.qameta.allure.Allure.step;

public class test_Acc_NodeQuerying_VerifyThatAllCheckboxIsTrue extends AndroidBaseTest {

    HomePage hp;
    AccessibilityPage ap;
    AccessibilityNodeQueryingPage aqp;

    @Test
    public void test_Accessibility_VerifyIfCheckboxAreAllChecked() throws MalformedURLException, InterruptedException {

        step("Accessibility_Node_Querying");
        hp = new HomePage(driver);
        hp.selectAccessibilityOption();
        ap = new AccessibilityPage(driver);
        ap.selectAccessibilityNodeQuerying();
        aqp = new AccessibilityNodeQueryingPage(driver);
        aqp.selectUncheckedCheckboxes();
        Thread.sleep(500);
        long finalChecked = aqp.countCheckedCheckboxes();
        Assert.assertEquals(finalChecked, aqp.getAllCheckboxes().size(), "Todos los checkboxes deberían estar seleccionados");

    }
}
