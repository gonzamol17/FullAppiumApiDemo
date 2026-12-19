package PO.Android;
import org.openqa.selenium.NoSuchElementException;
import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.AppiumBy;
import java.util.List;

public class PickerDemoPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"monthPicker\")")
    private WebElement monthPicker;
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.CheckedTextView\")")
    private List<WebElement> months;
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"dayPicker\")")
    private WebElement dayPicker;
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Learn More\"]")
    private WebElement learnMoreBtn;
    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"android:id/alertTitle\"]")
    private WebElement alertDate;






    public PickerDemoPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    public void selectMonth(String monthToSelect){
        monthPicker.click();
        for (WebElement month : months) {
            String monthName = month.getText().trim();
            if (monthName.equalsIgnoreCase(monthToSelect)) {
                month.click();
                return;
            }
        }
        throw new NoSuchElementException("Month not found: " + monthToSelect);
    }


    public void selectDay(String dayToSelect) {
        dayPicker.click();
        String locator = "new UiScrollable(new UiSelector().className(\"android.widget.ListView\"))"
                + ".scrollIntoView(new UiSelector().text(\"" + dayToSelect + "\"))";
        driver.findElement(AppiumBy.androidUIAutomator(locator)).click();
    }

    public void selectLearnMoreBtn(){
        learnMoreBtn.click();
    }

    public String getTheDateSalected(){
        return alertDate.getText();
    }


}
