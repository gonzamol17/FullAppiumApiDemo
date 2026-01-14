package PO.Android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import Utils.AndroidActions;

import java.util.List;

public class CartPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
    private List<WebElement> productPrices;
    @AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement priceLbl;
    @AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
    private WebElement terms;
    @AndroidFindBy(id="android:id/button1")
    private WebElement acceptButton;
    @AndroidFindBy(className="android.widget.CheckBox")
    private WebElement checkBox;
    @AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
    private WebElement proceed;




    public CartPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    public double doSumOfAllProducts()  {
        int count = productPrices.size();
        double totalSum = 0;
        for (WebElement price : productPrices) {
            String amountString = price.getText();
            double priceU = Double.parseDouble(amountString.substring(1));
            totalSum = totalSum+priceU;
        }
        return totalSum;

    }

    public double showTotalSum(){
        waitForVisibility(priceLbl);
        String displaySum = priceLbl.getText();
        double displayFormattedPrice = Double.parseDouble(displaySum.substring(1));
        return displayFormattedPrice;
    }

    public void acceptTermsAndConditions(){
        longPressAction(terms);
        clickWhenReady(acceptButton);
    }

    public void submitOrders(){
        clickWhenReady(checkBox);
        clickWhenReady(proceed);
    }


}
