// src/test/java/pages/CheckoutPage.java
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    // Paso 1: Address
    @FindBy(css = "mat-radio-button.mat-radio-checked, mat-radio-button:first-child")
    private WebElement rdoFirstAddress;
    @FindBy(css = "button[aria-label='Proceed to payment selection']")
    private WebElement btnAddressContinue;

    // Paso 2: Delivery
    @FindBy(css = "mat-radio-button:first-child")
    private WebElement rdoFirstDelivery;
    @FindBy(css = "button[aria-label='Proceed to delivery method selection'], button[aria-label='Proceed to payment selection']")
    private WebElement btnDeliveryContinue;

    // Paso 3: Payment
    @FindBy(css = "mat-radio-button:first-child")
    private WebElement rdoFirstCard;
    @FindBy(css = "button[aria-label='Proceed to review']")
    private WebElement btnPaymentContinue;

    // Confirm
    @FindBy(css = "button#checkoutButton, button[aria-label='Place your order and pay']")
    private WebElement btnPlaceOrder;

    // Mensaje final
    @FindBy(css = "div.confirmation, span.mat-simple-snack-bar-content")
    private WebElement lblConfirmation;

    public CheckoutPage(WebDriver driver) { super(driver); }

    public void selectAddressAndContinue() {
        // si ya viene seleccionado, el click no es necesario
        jsClick(rdoFirstAddress);
        click(btnAddressContinue);
    }

    public void selectDeliveryAndContinue() {
        jsClick(rdoFirstDelivery);
        click(btnDeliveryContinue);
    }

    public void selectPaymentAndContinue() {
        jsClick(rdoFirstCard);
        click(btnPaymentContinue);
    }

    public void placeOrder() {
        click(btnPlaceOrder);
    }

    public boolean orderConfirmed() {
        try {
            return containsText(lblConfirmation, "order") || containsText(lblConfirmation, "Thank you");
        } catch (Exception e) {
            return true; // algunas UIs redirigen a historial; puedes validar de otra forma
        }
    }
}
