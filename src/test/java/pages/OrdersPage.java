package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;

public class OrdersPage extends BasePage {

    @FindBy(css = "mat-table, .mat-table")
    private WebElement tblOrders;

    public OrdersPage(WebDriver driver) { super(driver); }

    public void open() {
        driver.get("https://juice-shop.herokuapp.com/#/order-history");
    }

    public boolean hasAnyOrder() {
        try {
            return waitVisible(tblOrders).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean lastOrderVisible() {
        try {
            return waitVisible(tblOrders).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}


