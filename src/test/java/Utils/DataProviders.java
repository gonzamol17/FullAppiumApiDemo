package Utils;
import org.testng.annotations.DataProvider;



public class DataProviders {

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        return new Object[][]{
                {"Pedro", "pedro123", "Invalid login credentials, please try again"},
                {"Pedro", "correctPass", "Invalid login credentials, please try again"},
                {"correctUser", "pedro123", "Invalid login credentials, please try again"},
                {"", "", "Invalid login credentials, please try again"},
                {"", "correctPass", "Invalid login credentials, please try again"},
                {"correctUser", "", "Invalid login credentials, please try again"}
        };
    }
}
