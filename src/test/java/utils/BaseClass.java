package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseClass {
    protected WebDriver driver;
    private WebDriverWait wait;

    public BaseClass(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public void waitForElementVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement getElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clickElement(By locator){
        getElement(locator).click();
    }

    public void clickElementByJS(By locator) {
        WebElement element = getElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("arguments[0].click();", element);
    }

    public void selectDropdown(By inputLocator, String valueToSelect) {
        // 1. Click and type
        clickElementByJS(inputLocator);

        WebElement input = getElement(inputLocator);

        input.sendKeys(valueToSelect);

        // 2. Wait for the list and click the correct item
        // This is the generic XPath for MMT's suggestions
        By optionLocator = By.xpath("//li//p[contains(text(), '" + valueToSelect + "')]");

        try {
            waitForElementVisible(optionLocator);
            //driver.findElement(optionLocator).click();
            clickElementByJS(optionLocator);
        } catch (Exception e) {
            System.out.println("Failed to select option: " + valueToSelect);
            e.printStackTrace();
        }


    }
}
