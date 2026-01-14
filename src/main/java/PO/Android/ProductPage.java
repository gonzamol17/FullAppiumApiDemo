package PO.Android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import Utils.AndroidActions;

import java.util.List;

public class ProductPage extends AndroidActions {

    AndroidDriver driver;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")
    private List<WebElement> btnAddToCart;
    @AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement btnOpenCart;




    public ProductPage(AndroidDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

    }

    public void selectBtnAddToCart(int index) throws InterruptedException {
        clickWhenReady(btnAddToCart.get(index));
    }

    public CartPage goCartPage () {
        clickWhenReady(btnOpenCart);
        return new CartPage(driver);

    }


}
