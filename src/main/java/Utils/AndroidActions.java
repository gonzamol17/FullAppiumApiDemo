package Utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AndroidActions extends AppiumUtils{

    protected AndroidDriver driver;
    private WebDriverWait wait;

    public AndroidActions(AndroidDriver driver){
        //super(driver);
        super();
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        setDriver(driver); // 🔥 inicializa waits

    }

    //A este metodo de abajo lo utilizaria si en el test de LongPressGestureTest
    //extiendo el test de la clase Base Test, por lo tanto en el test lo único que hago
    // es llamar a este método tantas veces necesite hacerlo
    public void longPressAction(WebElement ele){
        ((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId",
                ((RemoteWebElement)ele).getId(),"duration",2000));
    }

    public void swipeAction(WebElement ele, String direction){
        ((JavascriptExecutor)driver).executeScript("mobile: swipeGesture", ImmutableMap.of("elementId",
                ((RemoteWebElement)ele).getId(),"direction",direction, "percent", 0.020));
    }

    public void scrollToText(String text) {
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+text+"\"));"));

    }




}
