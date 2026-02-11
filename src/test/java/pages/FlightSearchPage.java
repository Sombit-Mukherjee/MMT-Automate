package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BaseClass;

import java.time.Duration;

public class FlightSearchPage extends BaseClass {



    By dismiss = By.xpath("//span[@class ='commonModal__close']");
    By From = By.xpath("//label[@for='fromCity']");
    By FromPlaceholder = By.xpath("//input[@placeholder='From']");
    By To = By.xpath("//label[@for='toCity']");
    By ToPlaceholder = By.xpath("//input[@placeholder='To']");
    By NextMonthButton = By.xpath("//span[@aria-label = 'Next Month']");
    By searchButton = By.xpath("//a[contains(@class, 'widgetSearchBtn')]");
    By nonStopFilter = By.xpath("(//p[@class='checkboxTitle' and contains(text(), 'Non Stop')])[1]");
    By flightFare = By.xpath("(//div[contains(@class , 'priceSection')]//span[contains(@class, 'blackFont')])[1]");
    By searchPage = By.xpath("//button[text() = 'SEARCH']");
    By departureDateTrigger = By.xpath("//label[@for='departure']");

    public FlightSearchPage(WebDriver driver){
        super(driver);

    }

    public void setDismiss(){
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement closeButton = wait.until(ExpectedConditions.visibilityOfElementLocated(dismiss));
            clickElement(dismiss);
        }catch (Exception e){

        }
    }

    public void selectFrom(String FromCity){
        clickElementByJS(From);
        selectDropdown(FromPlaceholder,FromCity);
    }

    public void selectTo(String ToCity){
        clickElementByJS(To);
        selectDropdown(ToPlaceholder, ToCity);
    }

    public void selectDate(String dateToSelect){

        try{
            clickElementByJS(departureDateTrigger);
        } catch (Exception e) {
            System.out.println("Could not click Departure Label. Assuming calendar is open.");
        }

        String dynamicXpath = "//div[@class='DayPicker-Day' and contains(@aria-label, '" + dateToSelect +"')]";

        while(true){
            try {
                WebElement dateElement = driver.findElement(By.xpath(dynamicXpath));
                if(dateElement.getAttribute("class").contains("disabled")){
                    throw new RuntimeException("Date is disabled/ paset date selected");
                }

                //dateElement.click();
                clickElementByJS(By.xpath(dynamicXpath));
                break;
            } catch (Exception e) {
                try{
                    //driver.findElement(NextMonthButton).click();
                    clickElementByJS(NextMonthButton);
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        }
    }

    public void setSearchButton(){
        clickElementByJS(searchButton);
    }

    public boolean searchPageIsDisplayed(){
        try{
            WebDriverWait longwait = new WebDriverWait(driver, Duration.ofSeconds(20));
            //waitForElementVisible(searchPage);
            //return driver.findElement(searchPage).isDisplayed();
            return longwait.until(ExpectedConditions.urlContains("search"));
        } catch (Exception e) {
            return false;
        }
    }

    public void selectFilter(){
        clickElement(nonStopFilter);
    }

    public boolean flightFareIsDisplayed(){
        try{
            waitForElementVisible(flightFare);
            return driver.findElement(flightFare).isDisplayed();
        }catch (Exception e){
            return false;
        }
    }




}
