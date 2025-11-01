package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BasketPage extends BasePage {

    @FindBy(css = "mat-table mat-row:first-child button[aria-label='Add to Basket']")
    private WebElement btnAddFirstProduct;

    @FindBy(id = "checkoutButton")
    private WebElement btnCheckout;

    @FindBy(css = "button[aria-label='Proceed to checkout']")
    private WebElement btnProceedToCheckout;

    @FindBy(css = ".confirmation, .confirmation-message, .mat-simple-snack-bar-content")
    private WebElement lblOrderConfirmed;

    public BasketPage(WebDriver driver) {
        super(driver);
    }

    // 🔹 Añadir el primer producto disponible al carrito
    public void addFirstProductToBasket() {
        click(btnAddFirstProduct);
    }

    // 🔹 Realiza el checkout con dirección y tarjeta guardadas
    public void checkoutWithSavedAddressAndCard() {
        click(btnCheckout);
        click(btnProceedToCheckout);
    }

    // 🔹 Verifica si la orden fue confirmada
    public boolean isOrderConfirmed() {
        try {
            return waitVisible(lblOrderConfirmed).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
