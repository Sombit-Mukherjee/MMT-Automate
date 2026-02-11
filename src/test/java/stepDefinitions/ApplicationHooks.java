package stepDefinitions;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import java.util.Properties;
public class ApplicationHooks {

   private WebDriver driver;
   private ConfigReader configReader;
   private Properties prop;
   private DriverFactory driverFactory;

   @Before(order = 0)
    public void getProperty(){
       configReader = new ConfigReader();
       prop = configReader.initProperties();
   }

   @Before( order = 1)
    public void launchbrowser(){
       String browserName = prop.getProperty("browser");
       driverFactory = new DriverFactory();
       driver = driverFactory.initDriver(browserName);
   }

   @After(order = 0)
    public void quitBrowser(){
       driver.quit();
   }

}
