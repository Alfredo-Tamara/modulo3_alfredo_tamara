// src/test/java/pages/LoginPage.java
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "email")     private WebElement txtEmail;
    @FindBy(id = "password")  private WebElement txtPassword;
    @FindBy(id = "loginButton") private WebElement btnLogin;

    // Un label genérico con el username (varía según UI)
    @FindBy(css = "button[aria-label='Show/hide account menu']")
    private WebElement btnAccountMenu;

    public LoginPage(WebDriver driver) { super(driver); }

    public void open() {
        driver.get("https://juice-shop.herokuapp.com/#/login");
    }

    public void login(String email, String password) {
        type(txtEmail, email);
        type(txtPassword, password);
        click(btnLogin);
    }

    public boolean accountMenuVisible() {
        try {
            return waitVisible(btnAccountMenu).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
