package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class DualWebViewDemoPage extends AndroidActions {

    AndroidDriver driver;
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"This is webview '1'\"]")
    private WebElement text1;
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"This is webview '2'\"]")
    private WebElement text2;






    public DualWebViewDemoPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public String getTextNumber1() {
        return text1.getText();
    }

    public String getTextNumber2() {
        return text2.getText();
    }


}
