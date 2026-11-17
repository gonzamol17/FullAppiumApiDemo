package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class WebViewDemoPage extends AndroidActions {

    AndroidDriver driver;
    @AndroidFindBy(accessibility = "urlInput")
    private WebElement urlTextBox;
    @AndroidFindBy(accessibility = "navigateBtn")
    private WebElement btnGoToTheUrl;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Your weekly appium newsletter.\")")
    private WebElement titlePage;
    @AndroidFindBy(accessibility = "clearBtn")
    private WebElement clearBtn;
    @AndroidFindBy(id = "android:id/alertTitle")
    private WebElement textFromPopUp;
    @AndroidFindBy(id = "android:id/button1")
    private WebElement okToClosePopUp;
    @AndroidFindBy(id = "android:id/parentPanel")
    private WebElement alertPopUp;
    //Aca comenté los locadores de arriba y puse estos de abajo porque trabajan mejor para elementos dinamicos como los popups
    //private By alertPopUpBy = By.id("android:id/parentPanel");
    //private By textFromPopUpBy = By.id("android:id/alertTitle");
    //private By okToClosePopUpBy = By.id("android:id/button1");





    public WebViewDemoPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void typeTheUrl(String url) {
        urlTextBox.sendKeys(url);
    }

    public void selectTheGoBtnUrl() {
        btnGoToTheUrl.click();
    }

    public String showTheTitleFromAppiumPro() {
        return titlePage.getText();
    }

    public String getUrlInputValue() {
       return urlTextBox.getDomAttribute("text");
    }

    public void selectTheClearBtn() {
        clearBtn.click();
    }

    public String showTheTextFromPopUp() {
        return textFromPopUp.getText();

    }

    public void closeThePopUp() {
        okToClosePopUp.click();
    }

    public boolean isVisibleThePopUp() {
        try {
            return alertPopUp.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }



}
