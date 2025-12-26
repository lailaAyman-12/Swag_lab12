package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage {

    private WebDriver driver;

    private By completeHeader = By.className("complete-header");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    // التأكد من ظهور رسالة إتمام الطلب
    public boolean isOrderComplete() {
        return driver.findElement(completeHeader).isDisplayed();
    }
}