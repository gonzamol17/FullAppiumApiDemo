package Tests;

import PO.Android.GeoLocationPage;
import PO.Android.HomePage;
import PO.Android.PickerDemoPage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.time.Month;
import java.util.Locale;

public class TestPickerDemo extends AndroidBaseTest {

    HomePage hp;
    PickerDemoPage pdp;



    @Test
    public void testPickerDemo() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        pdp = hp.selectPickeremoOption();
        String month = "May";
        String day = "13";
        pdp.selectMonth(month);
        pdp.selectDay(day);
        pdp.selectLearnMoreBtn();
        int monthNumber = Month.valueOf(month.toUpperCase(Locale.ROOT)).getValue();
        System.out.println(monthNumber);
        String expectedResult = "On this day (" + monthNumber + "/" + day + ")";
        String actualResult = pdp.getTheDateSalected();
        Assert.assertTrue(actualResult.contains(expectedResult));
        Thread.sleep(2000);


    }
}
