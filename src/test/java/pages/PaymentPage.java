package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage {

    @FindBy(css = "input[name='cardnumber']")
    private WebElement txtCardNumber;

    @FindBy(css = "input[name='expMonth']")
    private WebElement txtMonth;

    @FindBy(css = "input[name='expYear']")
    private WebElement txtYear;

    @FindBy(css = "input[name='name']")
    private WebElement txtName;

    @FindBy(css = ".mat-card, .saved-card")
    private WebElement savedCardsList;

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    public void addCard(String name, String card, String month, String year) {
        type(txtName, name);
        type(txtCardNumber, card);
        type(txtMonth, month);
        type(txtYear, year);
        jsClick(txtYear); // simula clic para forzar guardado
    }

    public boolean isAnyCardVisible() {
        try {
            return waitVisible(savedCardsList).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
