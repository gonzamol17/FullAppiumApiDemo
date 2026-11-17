package Utils;

import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class JsonDataProviders extends AppiumUtils{

    @DataProvider(name = "loginDataFromJson")
    public Object[][] loginDataFromJson() throws IOException {
        String path = System.getProperty("user.dir") + "/src/main/java/Utils/loginData.json";
        List<HashMap<String, String>> list = getJsonData(path);

        // Convertimos List<HashMap> a Object[][]
        Object[][] data = new Object[list.size()][3];
        for (int i = 0; i < list.size(); i++) {
            HashMap<String, String> map = list.get(i);
            data[i][0] = map.get("user");
            data[i][1] = map.get("pass");
            data[i][2] = map.get("expectedMsg");
        }
        return data;
    }
}
