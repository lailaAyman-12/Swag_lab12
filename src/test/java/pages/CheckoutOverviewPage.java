package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage {

    private WebDriver driver;

    private By itemTotal = By.className("summary_subtotal_label");
    private By tax = By.className("summary_tax_label");
    private By total = By.className("summary_total_label");
    private By finishBtn = By.id("finish");
    private By thankYouMsg = By.className("complete-header");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    // قراءة إجمالي سعر المنتجات
    public double getItemTotal() {
        String text = driver.findElement(itemTotal).getText();
        return Double.parseDouble(text.replace("Item total: $", "").trim());
    }

    // قراءة قيمة الضريبة
    public double getTax() {
        String text = driver.findElement(tax).getText();
        return Double.parseDouble(text.replace("Tax: $", "").trim());
    }

    // قراءة الإجمالي النهائي
    public double getTotal() {
        String text = driver.findElement(total).getText();
        return Double.parseDouble(text.replace("Total: $", "").trim());
    }

    // الضغط على زر Finish
    public void clickFinish() {
        driver.findElement(finishBtn).click();
    }

    // التأكد من ظهور رسالة الشكر
    public boolean isThankYouDisplayed() {
        return driver.findElement(thankYouMsg).isDisplayed();
    }
}