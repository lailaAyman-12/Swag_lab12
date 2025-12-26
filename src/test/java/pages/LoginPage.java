package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Waiter;

public class LoginPage {

    private WebDriver driver;
    private Waiter waiter;

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginBtn = By.id("login-button");
    private By errorMsg = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waiter = new Waiter(driver);
    }

    // فتح صفحة تسجيل الدخول
    public void openLoginPage(String url) {
        driver.get(url);
    }

    // إدخال اسم المستخدم
    public void enterUsername(String username) {
        waiter.waitForVisibility(usernameField).clear();
        waiter.waitForVisibility(usernameField).sendKeys(username);
    }

    // إدخال كلمة المرور
    public void enterPassword(String password) {
        waiter.waitForVisibility(passwordField).clear();
        waiter.waitForVisibility(passwordField).sendKeys(password);
    }

    // الضغط على زر تسجيل الدخول
    public void clickLogin() {
        waiter.waitForClickability(loginBtn).click();
    }

    // تسجيل الدخول مباشرة
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // قراءة رسالة الخطأ (للـ Negative Scenarios)
    public String getErrorMessage() {
        return waiter.waitForVisibility(errorMsg).getText();
    }
}