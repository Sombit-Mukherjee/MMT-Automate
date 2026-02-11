package stepDefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.FlightSearchPage;
import utils.ConfigReader;

import java.time.Duration;
import java.util.Properties;

public class FlightSearchSteps {

    private FlightSearchPage flightSearchPage ;
    private ConfigReader configReader = new ConfigReader();
    private Properties prop = configReader.initProperties();

    @Given ("the user is on the MMT homepage")
    public void the_user_is_on_the_MMT_homepage(){

        String URL = prop.getProperty("url");
        DriverFactory.getDriver().get(URL);

        flightSearchPage = new FlightSearchPage(DriverFactory.getDriver());
        String title = DriverFactory.getDriver().getTitle();
        System.out.println("Page Title: " + title);
    }

    @When("the user dismisses the initial login modal")
    public void the_user_dismisses_the_initial_login_modal(){
        flightSearchPage.setDismiss();
    }

    @And("the user enters the departure city")
    public void the_user_enters_the_departure_city(){
        String departureCity = prop.getProperty("Departure_City");
        flightSearchPage.selectFrom(departureCity);
    }

    @And("the user enters the arrival city")
    public void the_user_enters_the_arrival_city(){
        String arrivalCity = prop.getProperty("Arrival_City");
        flightSearchPage.selectTo(arrivalCity);
    }

    @And("the user selects the departure date")
    public void the_user_selects_the_departure_date(){
        String departureDate = prop.getProperty("Departure_date");
        flightSearchPage.selectDate(departureDate);
    }

    @And("the user clicks on search")
    public void the_user_clicks_on_search(){
        flightSearchPage.setSearchButton();
    }

    @Then("the user should be navigated to the flight fare page")
    public void the_user_should_be_navigated_to_the_flight_fare_page(){
        boolean isDisplayed = flightSearchPage.searchPageIsDisplayed();
        Assert.assertTrue(isDisplayed, "User was NOT navigated to search results!");
    }

    @And("the user adds the Non Stop filter")
    public void the_user_adds_the_Non_Stop_filter(){
        flightSearchPage.selectFilter();
    }

    @Then("the flight fare should be visible for the first result")
        public void flightFareVisible(){
        boolean isDisplayed = flightSearchPage.flightFareIsDisplayed();
        Assert.assertTrue(isDisplayed, "Flight Fare is NOT visible!");
    }
}
