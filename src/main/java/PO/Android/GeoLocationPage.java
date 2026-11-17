package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class GeoLocationPage extends AndroidActions {

    AndroidDriver driver;
    @AndroidFindBy(uiAutomator = "new UiSelector().textStartsWith(\"Latitude:\")")
    private WebElement txtLatitude;
    @AndroidFindBy(uiAutomator = "new UiSelector().textStartsWith(\"Longitude:\")")
    private WebElement txtLongitude;
    @AndroidFindBy(uiAutomator = "new UiSelector().textStartsWith(\"Accuracy:\")")
    private WebElement txtAccuracy;





    public GeoLocationPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public String getLatitude() {
        return txtLatitude.getText();
    }

    public String getLongitude() {
        return txtLongitude.getText();
    }

    public String getAccuracy() {
        return txtAccuracy.getText();
    }

}
