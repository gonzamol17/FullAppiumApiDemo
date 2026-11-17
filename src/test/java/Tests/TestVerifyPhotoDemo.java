package Tests;

import PO.Android.HomePage;
import PO.Android.LoginPage;
import PO.Android.PhotoDemoPage;
import TestUtils.AndroidBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestVerifyPhotoDemo extends AndroidBaseTest {

    HomePage hp;
    PhotoDemoPage fdp;


    @Test
    public void testVerifyPhotoDemo() throws InterruptedException {

        hp = new HomePage(driver);
        fdp = hp.selectThePhotoDemoOption();
        Assert.assertEquals(fdp.getPhotosCount(),6);
        fdp.selectPhoto(1);
        Thread.sleep(500);
        Assert.assertEquals(fdp.showSubTitlePhoto(), "Selected Photo");
        fdp.selectOkButton();
        Assert.assertEquals(fdp.showTitleSection(), "Photo Library. Tap a photo!");
        Thread.sleep(2000);



    }
}
