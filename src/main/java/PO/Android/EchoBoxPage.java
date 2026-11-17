package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EchoBoxPage extends AndroidActions {

    AndroidDriver driver;
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Echo Screen\"]")
    private WebElement mainTitle;
    @AndroidFindBy(accessibility = "messageInput")
    private WebElement txtBox;
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Save\"]")
    private WebElement btnSave;
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Here's what you said before:\"]")
    private WebElement msgPreLoaded;





    public EchoBoxPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public String getMainTitle() {
        return mainTitle.getText();
    }

    public void typeToSaySomething(String something) {
        txtBox.sendKeys(something);
    }

    public void writeAndSaveText(String text) {
        typeToSaySomething(text);
        selectBtnSave();
    }

    public void selectBtnSave() {
        btnSave.click();
    }

    public String getMsgPrePopulated() {
        return msgPreLoaded.getText();
    }

    public String getTextTypedManually(String expectedText) {
        By dynamicLocatorWithTextTyped = By.xpath(String.format("//android.widget.TextView[@text=\"%s\"]", expectedText));
        WebElement echoedText = waitForPresence(dynamicLocatorWithTextTyped);
        return echoedText.getText();
    }

    public String showMeTextTypedIntoTheBox() {
        return txtBox.getDomAttribute("text");
    }





}
