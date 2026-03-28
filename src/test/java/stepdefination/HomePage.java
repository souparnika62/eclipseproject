package stepdefination;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePage {

    @Given("User is logged into the application")
    public void user_is_logged_into_the_application() {
        System.out.println("User is logged into the application");
    }

    @When("User selects sort option")
    public void user_selects_sort_option() {
        System.out.println("User selects sort option");
    }

    @Then("Products should be sorted by lowest price first")
    public void products_should_be_sorted_by_lowest_price_first() {
        System.out.println("Products should be sorted by lowest price first");
    }

    @When("User clicks on menu button")
    public void user_clicks_on_menu_button() {
        System.out.println("User clicks on menu button");
    }

    @Then("Side menu should be displayed")
    public void side_menu_should_be_displayed() {
        System.out.println("Side menu should be displayed");
    }

    @And("User clicks on logout link")
    public void user_clicks_on_logout_link() {
        System.out.println("User clicks on logout link");
    }

    @Then("User should be redirected to login page")
    public void user_should_be_redirected_to_login_page() {
        System.out.println("User should be redirected to login page");
    }

}