package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import java.util.*;

public class HomePage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement btnOpenCart;
    @AndroidFindBy(accessibility = "Accessibility")
    private WebElement accessibilityOption;
    @AndroidFindBy(id="android:id/text1")
    private List<WebElement> listItemsHome;
    @AndroidFindBy(accessibility = "Animation")
    private WebElement animationOption;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"TheApp\")")
    private WebElement mainTitleFromHome;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Echo Box\")")
    private WebElement echoBoxOption;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Login Screen\")")
    private WebElement loginScreenOption;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Clipboard Demo\")")
    private WebElement clipBoardDemoOption;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Webview Demo\")")
    private WebElement webViewDemoOption;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Dual Webview Demo\")")
    private WebElement dualWebviewDemoOption;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"List Demo\")")
    private WebElement listDemoOption;
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='RNE__LISTITEM__padView']")
    private List<WebElement> listItems;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Photo Demo\")")
    private WebElement photoDemoOption;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Geolocation Demo\")")
    private WebElement geoLocationDemoOption;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Picker Demo\")")
    private WebElement pickerDemoOption;




    public HomePage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    public void selectAccessibilityOption(){
        accessibilityOption.click();
    }

    public List<String> getAllItemsFromHome(){
        List<String> itemsTitles = new ArrayList<>();
        for (WebElement item : listItemsHome) {
            itemsTitles.add(item.getText());
        }
        return itemsTitles;
    }

    public void selectAnimationOption(){
        animationOption.click();
    }


    public String getMainTitleFromHome(){
        return mainTitleFromHome.getText();
    }

    public EchoBoxPage selectTheEchoBoxOption(){
        echoBoxOption.click();
        return new EchoBoxPage(driver);
    }

    public LoginPage selectTheLoginScreenOption(){
        loginScreenOption.click();
        return new LoginPage(driver);
    }

    public ClipboardDemoPage selectTheClipBoardOption(){
        clipBoardDemoOption.click();
        return new ClipboardDemoPage(driver);
    }

    public WebViewDemoPage selectTheWebViewOption(){
        webViewDemoOption.click();
        return new WebViewDemoPage(driver);
    }

    public DualWebViewDemoPage selectTheDualWebviewDemoOption(){
        dualWebviewDemoOption.click();
        return new DualWebViewDemoPage(driver);
    }

    public ListDemoPage selectTheListDemoOption(){
        listDemoOption.click();
        return new ListDemoPage(driver);
    }

    public PhotoDemoPage selectThePhotoDemoOption(){
        photoDemoOption.click();
        return new PhotoDemoPage(driver);
    }

    public GeoLocationPage selectGeoLocationDemoOption() {
        geoLocationDemoOption.click();
        return new GeoLocationPage(driver);
    }

    public PickerDemoPage selectPickeremoOption() {
        pickerDemoOption.click();
        return new PickerDemoPage(driver);
    }



}
