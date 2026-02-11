package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public WebDriver initDriver(String browser){

        //String Browser = prop.getProperty("browser");

        if( browser.equalsIgnoreCase("chrome")){
            tlDriver.set(new ChromeDriver());
        }
        else if (browser.equalsIgnoreCase("Edge")){

            tlDriver.set(new EdgeDriver());

        }
        getDriver().manage().window().maximize();
        getDriver().manage().deleteAllCookies();

        return getDriver();
    }

    public static WebDriver getDriver(){
        return tlDriver.get();
    }
}


