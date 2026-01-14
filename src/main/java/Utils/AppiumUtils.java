package Utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;


//aca creo métodos que entiendo que puede servir para Android o para Ios, si es que tengo un framework para ambas
//plataformas, entonces este clase extenderá en AndroidActions o en IosActions

public class AppiumUtils {

    protected AppiumDriver driver;
    private WebDriverWait wait;
    public AppiumDriverLocalService service;


    //public AppiumUtils(AppiumDriver driver) {
        //this.driver = driver;
        //this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    //}

    public AppiumUtils() {
    }

    // 🔥 SOLO cuando hay driver
    protected void setDriver(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public double getFormattedAmount(String amount){
        double price = Double.parseDouble(amount.substring(1));
        return price;
    }

    protected void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected void waitForClickability(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected void clickWhenReady(WebElement element) {
        waitForClickability(element);
        element.click();
    }

    protected void sendKeysWhenVisible(WebElement element, String text) {
        waitForVisibility(element);
        element.sendKeys(text);
    }

    public List<HashMap<String,String>> getJsonData(String jsonFilePath) throws IOException {
        Path path = Paths.get(jsonFilePath);
        byte[] bytes = Files.readAllBytes(path); // Puede lanzar IOException
        String jsonContent = new String(bytes, StandardCharsets.UTF_8);

        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(
                jsonContent,
                new TypeReference<List<HashMap<String, String>>>() {}
        );
        return data;
    }

    public AppiumDriverLocalService startAppiumServer(String ipAddress, int port) {
        service = new AppiumServiceBuilder()
                .usingAnyFreePort()
                .build();
        service.start();
        return service;
    }



}
