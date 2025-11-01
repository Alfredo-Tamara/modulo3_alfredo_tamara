// src/test/java/pages/BasePage.java
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        PageFactory.initElements(driver, this);
    }

    protected WebElement waitVisible(WebElement el) {
        return wait.until(ExpectedConditions.visibilityOf(el));
    }

    protected WebElement waitClickable(WebElement el) {
        return wait.until(ExpectedConditions.elementToBeClickable(el));
    }

    protected void click(WebElement el) {
        waitClickable(el).click();
    }

    protected void type(WebElement el, String text) {
        waitVisible(el).clear();
        el.sendKeys(text);
    }

    protected void selectByVisibleText(WebElement selectEl, String text) {
        waitVisible(selectEl);
        new Select(selectEl).selectByVisibleText(text);
    }

    protected boolean containsText(WebElement el, String expected) {
        return waitVisible(el).getText().contains(expected);
    }

    protected void jsClick(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }
}
