package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ClipboardDemoPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(accessibility = "messageInput")
    private WebElement enterTextField;
    @AndroidFindBy(accessibility = "setClipboardText")
    private WebElement btnSetClipboard;
    @AndroidFindBy(accessibility = "refreshClipboardText")
    private WebElement btnRefreshClipboard;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Here's the clipboard text:\")")
    private WebElement newClipboardTextAdded;



    public ClipboardDemoPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void typeText(String text) {
        enterTextField.sendKeys(text);
    }

    public void setClipboardText() {
        btnSetClipboard.click();
    }

    public String getTextFromTextBox() {
       return enterTextField.getText();
    }

    public void refreshClipboardText() {
        btnRefreshClipboard.click();
    }

    public String getTheNewTextOnceYouRefresh() {
        return newClipboardTextAdded.getText();
    }

}
