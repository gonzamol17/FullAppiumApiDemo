package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AnimationPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(className = "android.widget.LinearLayout")
    private List<WebElement> allRows;
    @AndroidFindBy(accessibility = "Cloning")
    private WebElement animationCloning;



    public AnimationPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void selectAnimationCloning(){
        animationCloning.click();
    }





}

