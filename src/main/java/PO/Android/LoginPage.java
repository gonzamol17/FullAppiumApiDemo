package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends AndroidActions {

    AndroidDriver driver;
    @AndroidFindBy(accessibility = "loginBtn")
    private WebElement btnLogin;
    @AndroidFindBy(id = "android:id/message")
    private WebElement warningMsg;
    @AndroidFindBy(accessibility = "username")
    private WebElement username;
    @AndroidFindBy(accessibility = "password")
    private WebElement password;
    @AndroidFindBy(id = "android:id/button1")
    private WebElement btnOkAfterLogin;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Login\")")
    private WebElement titleLogin;





    public LoginPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void enterUserName(String usuario) {
        username.sendKeys(usuario);;
    }

    public void enterPassword(String pass){
        password.sendKeys(pass);
    }

    public void tapLoginButton(){
        btnLogin.click();
    }

    public void doLoginAction(String usuario, String pass){
        enterUserName(usuario);
        enterPassword(pass);
        tapLoginButton();
    }

    public String showWrongLoginMsg(){
        return warningMsg.getText();
    }

    public void okBtnToClosePopUpWithInvalidCredential(){
        btnOkAfterLogin.click();
    }

    public boolean getLoginTitle(){
        return titleLogin.isDisplayed();
    }

}
