// src/test/java/pages/Banners.java
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Banners extends BasePage {

    @FindBy(css = "button[aria-label='dismiss cookie message'], button[aria-label='Me want it!']")
    private WebElement btnCookie;

    @FindBy(css = "button[aria-label='Close Welcome Banner']")
    private WebElement btnWelcome;

    public Banners(WebDriver driver) {
        super(driver);
    }

    public void dismissAll() {
        try { click(btnCookie); } catch (Exception ignored) {}
        try { click(btnWelcome); } catch (Exception ignored) {}
    }
}
