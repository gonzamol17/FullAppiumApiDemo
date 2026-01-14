package TestUtils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import PO.Android.FormPage;
import Utils.AppiumUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AndroidBaseTest extends AppiumUtils{

    protected static AndroidDriver driver;
    public AppiumDriverLocalService service;
    public FormPage formPage;
    private boolean firstRun = true;

    @BeforeClass
    public void ConfigureAppium() throws IOException, InterruptedException {
        // Iniciar servicio Appium
        //esto es usando configuracion local
        //String jsPath = "C:\\Users\\gonza\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js";
        /*service = new AppiumServiceBuilder()
                .withAppiumJS(new File(jsPath))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .withTimeout(Duration.ofSeconds(30))
                .build();
        service.start();*/
        //si no quisiera configurar nada y hacerlo sin depender de ese path
        //esta función que ahora tengo en la línea 45 solo es para cuando no ejecuto manualmente appium y lo ejecuto
        //por código es decir que cuando corra los test levante appium, y si abro la consola y ejecuto appium --allow-cors
        //entonces debo comentar esta línea 47
        /*service = new AppiumServiceBuilder()
                .usingAnyFreePort()
                .build();
        service.start();*/
        //Si quiero levantar appium manualmente ejecutando appium --allow-cors lo que tengo que hacer es comentar
        //las lineas de codigo desde la 53 a la 58 y ademas comentar la linea 77 tambien y habilitar la linea 75
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//resources//data.properties");
        prop.load(fis);
        String ipAddress = prop.getProperty("ipAddress");
        String port = prop.getProperty("port");
        service = startAppiumServer(ipAddress, Integer.parseInt(port));

        //lo anterior hay que hacerlo si es que no levanto appium localmente es decir como hice
        //yo ejecutando appium --allows-cors, si hago esto lo de arriba no hace falta


        // Configurar opciones UiAutomator2
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(prop.getProperty("AndroidDeviceName"));
        options.setPlatformName(prop.getProperty("platformName"));
        options.setPlatformVersion(prop.getProperty("platformVersion"));
        options.setAutomationName(prop.getProperty("automationDriver"));
        //options.setChromedriverExecutable("C:\\path\\to\\chromedriver.exe");; // descarga automática de chromedriver

        // APK a probar
        options.setApp(System.getProperty("user.dir")+"/src/test/resources/ApiDemos-debug.apk");
        // Inicializar driver esta opción es para cuando tengo levantado appium manualmente a través de la consola
        //driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        //iniciar driver esta opción es para cuando levanto la opción por código que está desde la línea 40 a 43
        driver = new AndroidDriver(service.getUrl(), options);
        Thread.sleep(3000); // espera inicial para asegurarse que la app se abra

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

    @BeforeMethod
    public void resetAppBeforeEachTest() {
        if (!firstRun) {
            driver.terminateApp("io.appium.android.apis");
            driver.activateApp("io.appium.android.apis");

            // Re-inicializar page object si es necesario
            //formPage = new FormPage(driver);
        }
        firstRun = false;
    }


    @AfterClass
    public void tearDown(){
        if (driver != null) {
            driver.quit();
        }
        if (service != null) {
            service.stop();
        }
    }



}
