package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    @FindBy(id = "emailControl")
    private WebElement txtEmail;

    @FindBy(id = "passwordControl")
    private WebElement txtPassword;

    @FindBy(id = "repeatPasswordControl")
    private WebElement txtRepeatPassword;

    @FindBy(id = "registerButton")
    private WebElement btnRegister;

    @FindBy(css = "simple-snack-bar span")
    private WebElement toastMessage;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // 🔹 Método para registrar un nuevo usuario
    public void register(String email, String password) {
        type(txtEmail, email);
        type(txtPassword, password);
        type(txtRepeatPassword, password);
        click(btnRegister);
    }

    // 🔹 Obtener el texto del mensaje (toast)
    public String toastText() {
        try {
            return waitVisible(toastMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
