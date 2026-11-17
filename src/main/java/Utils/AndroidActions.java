package Utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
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

    public void goBack() {
        driver.navigate().back();
        //este es la forma nativa por si .back() no funciona
        //((AndroidDriver) driver).pressKey(
        //        new KeyEvent(AndroidKey.BACK)
        //);

    }

    public void scrollDown() {

        ((JavascriptExecutor) driver).executeScript(
                "mobile: scrollGesture",
                ImmutableMap.of(
                        "left", 100,
                        "top", 300,
                        "width", 500,
                        "height", 1200,
                        "direction", "down",
                        "percent", 0.8
                )
        );
    }

    public void allowLocationOnlyThisTime() {

        By permissionButton = AppiumBy.androidUIAutomator(
                "new UiSelector().textMatches(\"(?i)Only this time|Solo esta vez\")"
        );
        wait.until(ExpectedConditions.elementToBeClickable(permissionButton)).click();
    }



}
