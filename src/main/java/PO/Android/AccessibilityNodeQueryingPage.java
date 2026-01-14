package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;


public class AccessibilityNodeQueryingPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(className = "android.widget.LinearLayout")
    private List<WebElement> allRows;
    @AndroidFindBy(className = "android.widget.CheckBox")
    private List<WebElement> allCheckBoxes;
    @AndroidFindBy(className = "android.widget.TextView")
    private List<WebElement> allLabels;



    public AccessibilityNodeQueryingPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // 👉 Método para recorrer e imprimir los labels
    public void printAllItemNames() {
        for (WebElement label : allLabels) {
            String text = label.getText();
            if (text != null && !text.isBlank()) {
                System.out.println("Item: " + text);
            }
        }
    }


    public long countCheckedCheckboxes() {
        return allCheckBoxes.stream()
                .filter(chk -> "true".equalsIgnoreCase(chk.getDomAttribute("checked")))
                .count();
    }

    public void printAllCheckboxStates() {
        for (int i = 0; i < allCheckBoxes.size(); i++) {
            String checked = allCheckBoxes.get(i).getDomAttribute("checked");
            System.out.println("Checkbox " + i + " checked: " + checked);
        }
    }

    // Método para seleccionar todos los checkboxes que no estén tildados
    public void selectUncheckedCheckboxes() {
        for (WebElement chk : allCheckBoxes) {
            String isChecked = chk.getDomAttribute("checked");
            if (!"true".equalsIgnoreCase(isChecked)) {
                chk.click();  // Selecciona el checkbox
            }
        }
    }

    // Método para desmarcar todos los checkboxes que estén tildados
    public void deselectCheckedCheckboxes() {
        for (WebElement chk : allCheckBoxes) {
            // Obtenemos el estado actual del checkbox
            String isChecked = chk.getDomAttribute("checked"); // funciona con Appium
            // Si está tildado, hacemos click para destildarlo
            if ("true".equalsIgnoreCase(isChecked)) {
                chk.click();
            }
        }
    }


    // Getter para obtener todos los checkboxes
    public List<WebElement> getAllCheckboxes() {
        return allCheckBoxes;
    }

    // Devuelve true si TODOS los checkboxes están desmarcados
    public boolean areAllCheckboxesUnchecked() {
        for (WebElement chk : allCheckBoxes) {
            String isChecked = chk.getDomAttribute("checked");
            if ("true".equalsIgnoreCase(isChecked)) {
                return false; // encontramos uno marcado
            }
        }
        return true; // todos desmarcados
    }


}
