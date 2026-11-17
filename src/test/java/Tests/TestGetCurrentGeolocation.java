package Tests;

import PO.Android.*;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

import static io.qameta.allure.Allure.step;

public class TestGetCurrentGeolocation extends AndroidBaseTest {

    HomePage hp;
    GeoLocationPage glp;


    @Test
    public void testGetCurrentGeolocation() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);
        glp = hp.selectGeoLocationDemoOption();
        hp.allowLocationOnlyThisTime();

        String latitude = glp.getLatitude();
        String longitude = glp.getLongitude();
        String accuracy = glp.getAccuracy();

        System.out.println("Latitude: " + latitude);
        System.out.println("Longitude: " + longitude);
        System.out.println("Accuracy: " + accuracy);


        Thread.sleep(2000);


    }

}
