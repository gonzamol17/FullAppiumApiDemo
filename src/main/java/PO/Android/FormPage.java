package PO.Android;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import Utils.AndroidActions;


public class FormPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
    private WebElement nameField;
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='Female']")
    private WebElement femaleOption;
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='Male']")
    private WebElement maleOption;
    @AndroidFindBy(id="android:id/text1")
    private WebElement countrySelection;
    @AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
    private WebElement shopButton;




    public FormPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }


    public void setName(String name) {
        waitForVisibility(nameField);
        nameField.sendKeys(name);
        driver.hideKeyboard();
    }


    public void setGender(String gender) {
        if (gender.equalsIgnoreCase("Female")) {
            //femaleOption.click();
            clickWhenReady(femaleOption);
        }
        else clickWhenReady(maleOption);
    }

    public void setCountrySelection(String countryName) {
        clickWhenReady(countrySelection);
        scrollToText(countryName);
        WebElement country = waitForPresence(By.xpath("//android.widget.TextView[@text='" + countryName + "']"));
        country.click();
    }

    public ProductPage selectShopButton() {
        clickWhenReady(shopButton);
        return new ProductPage(driver);
    }

    public void setActivity(){
        ((JavascriptExecutor) driver).executeScript(
                "mobile: startActivity",
                ImmutableMap.of(
                        "component", "com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"
                )
        );

    }





}
