package PO.Android;

import Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class ListDemoPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(accessibility = "Accessibility Node Querying")
    private WebElement accessibilityNodeQuery;





    public ListDemoPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    public List<String> getAllItemsFromListDemo(){

        Set<String> allItems = new LinkedHashSet<>();

        String lastItem = "";
        boolean endReached = false;

        while (!endReached) {

            List<WebElement> visibleItems = driver.findElements(
                    By.xpath("//android.view.ViewGroup[@resource-id='RNE__LISTITEM__padView']")
            );

            for (WebElement item : visibleItems) {

                String text = "";

                try {
                    text = item.findElement(
                            By.xpath(".//android.widget.TextView")
                    ).getText();
                } catch (Exception ignored) {}

                if (!text.isEmpty()) {
                    allItems.add(text);
                    lastItem = text;
                }
            }

            scrollDown();

            List<WebElement> afterScroll = driver.findElements(
                    By.xpath("//android.view.ViewGroup[@resource-id='RNE__LISTITEM__padView']")
            );

            String newLast = "";

            for (WebElement item : afterScroll) {

                try {
                    newLast = item.findElement(
                            By.xpath(".//android.widget.TextView")
                    ).getText();
                } catch (Exception ignored) {}
            }

            if (newLast.equals(lastItem)) {
                endReached = true;
            }
        }

        return new ArrayList<>(allItems);
    }

    public boolean isItemPresent(String searchItem) {
        return getAllItemsFromListDemo().stream()
                .anyMatch(item -> item.equalsIgnoreCase(searchItem));
    }


}
