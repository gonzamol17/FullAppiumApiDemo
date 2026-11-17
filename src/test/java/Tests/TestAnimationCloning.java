package Tests;

import PO.Android.*;
import TestUtils.AndroidBaseTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

import static io.qameta.allure.Allure.step;

public class TestAnimationCloning extends AndroidBaseTest {

    HomePage hp;
    AnimationPage ap;


    @Test
    public void testVerifyOnceYouRunSeeTheCorrectBalls() throws MalformedURLException, InterruptedException {

        hp = new HomePage(driver);

    }
}
