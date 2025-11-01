// src/test/java/pages/AddressPage.java
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddressPage extends BasePage {

    @FindBy(id = "address") private WebElement txtCountry;       // algunos builds usan country/address; ajusta si cambia
    @FindBy(id = "name")    private WebElement txtName;
    @FindBy(id = "mobile")  private WebElement txtMobile;
    @FindBy(id = "zipCode") private WebElement txtZip;
    @FindBy(id = "address") private WebElement txtAddress;       // si se duplica con country, revisa IDs actuales
    @FindBy(id = "city")    private WebElement txtCity;
    @FindBy(id = "state")   private WebElement txtState;

    @FindBy(css = "button#submitButton, button[aria-label='Submit']")
    private WebElement btnSubmit;

    // Botón para agregar dirección
    @FindBy(css = "button.mat-focus-indicator.btn-new-address")
    private WebElement btnAddAddress;

    public AddressPage(WebDriver driver) { super(driver); }

    public void openSaved() {
        driver.get("https://juice-shop.herokuapp.com/#/address/saved");
    }

    public void clickAddAddress() {
        click(btnAddAddress);
    }

    public void addAddress(String name, String mobile, String zip, String address, String city, String state, String country) {
        type(txtName, name);
        type(txtMobile, mobile);
        type(txtZip, zip);
        type(txtAddress, address);
        type(txtCity, city);
        type(txtState, state);
        type(txtCountry, country);
        click(btnSubmit);
    }

    public boolean addressListed(String fragment) {
        WebElement item = driver.findElement(org.openqa.selenium.By.xpath("//*[contains(@class,'mat-card')]//*[contains(text(),'" + fragment + "')]"));
        return item.isDisplayed();
    }
}

