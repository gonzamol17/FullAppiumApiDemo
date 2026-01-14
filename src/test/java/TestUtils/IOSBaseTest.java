package TestUtils;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import Utils.AppiumUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;

public class IOSBaseTest extends AppiumUtils {
    public IOSDriver driver;
    public AppiumDriverLocalService service;


    @BeforeClass
    public void ConfigureAppium() throws IOException, InterruptedException {

        // Configurar opciones para iOS (XCUITest)
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//resources//data.properties");
        prop.load(fis);
        String ipAddress = prop.getProperty("ipAddress");
        String port = prop.getProperty("port");
        service = startAppiumServer(ipAddress, Integer.parseInt(port));
        XCUITestOptions options = new XCUITestOptions();
        options.setDeviceName("iPhone 14 Pro");      // nombre del simulador o dispositivo real
        options.setPlatformName("iOS");
        options.setPlatformVersion("17.0");          // versión iOS del simulador o dispositivo
        options.setAutomationName("XCUITest");

        // Ruta a la app .app o .ipa
        //options.setApp("/Users/tuUsuario/Automation/Appium/MyIOSApp.app");
        options.setApp(System.getProperty("user.dir")+"/src/test/resources/General-Store.apk");
        // Si fuera una app firmada para dispositivo real, puede ser un .ipa

        // Capacidad necesaria si es simulador:
        // options.setNoReset(true);

        // Inicializar driver iOS
        driver = new IOSDriver(new URL("http://127.0.0.1:4723/"), options);

        Thread.sleep(3000); // espera inicial opcional


    }

    @Attachment(value = "Screenshot", type = "image/png")
    public byte[] takeScreenshot() {
        return driver.getScreenshotAs(OutputType.BYTES);
    }

    @AfterMethod
    public void checkStatus(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            takeScreenshot();
        }
    }



    @AfterClass
    public void tearDown(){
        //driver.quit();
        //service.stop();
        if (driver != null) {
            driver.quit();
        }
        if (service != null) {
            service.stop();
        }
    }
}
