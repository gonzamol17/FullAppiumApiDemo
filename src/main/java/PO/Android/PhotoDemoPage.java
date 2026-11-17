package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class PhotoDemoPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(className = "android.widget.ImageView")
    private List<WebElement> photos;
    @AndroidFindBy(id = "android:id/alertTitle")
    private WebElement titlePhoto;
    @AndroidFindBy(id = "android:id/button1")
    private WebElement btnOk;
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Photo Library. Tap a photo!\")")
    private WebElement titleSection;





    public PhotoDemoPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    public void selectPhoto(int index){
        photos.get(index).click();
    }

    public int getPhotosCount(){
        return photos.size();
    }

    public String showSubTitlePhoto(){
        return titlePhoto.getText();
    }

    public void selectOkButton(){
        btnOk.click();
    }

    public String showTitleSection(){
        return titleSection.getText();
    }


}
