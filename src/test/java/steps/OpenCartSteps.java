package steps;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.*;
import io.cucumber.java.en.*;

public class OpenCartSteps {
    WebDriver driver ; // implement DriverFactory for WebDriver setup
    HomePage homePage;
    LoginPage loginPage;
    SearchResultsPage searchResultsPage;

    @Given("the user opens the OpenCart homepage")
    public void open_homepage() {
        driver.get("https://demo.opencart.com/");
        homePage = new HomePage(driver);
    }

    @When("the user navigates to My Account and clicks Login")
    public void navigate_to_login() {
        homePage.openMyAccountMenu();
        homePage.clickLogin();
        loginPage = new LoginPage(driver);
    }

    @When("the user enters valid credentials")
    public void enter_credentials() {
        loginPage.login("your_email@example.com", "your_password");
    }

    @Then("the user should see the My Account page heading")
    public void verify_account_page() {
        Assert.assertTrue(loginPage.isAccountPageHeadingPresent());
    }

    @When("the user searches for product {string}")
    public void search_product(String product) {
        homePage.searchForProduct(product);
        searchResultsPage = new SearchResultsPage(driver);
    }

    @Then("the product results should contain {string}")
    public void verify_search_results(String product) {
        Assert.assertTrue(searchResultsPage.isProductDisplayed(product));
    }

    @When("the user adds {string} to the cart")
    public void add_product_to_cart(String product) {
        searchResultsPage.addProductToCart(product);
    }

    @Then("a success message {string} should appear")
    public void verify_success_message(String message) {
        Assert.assertTrue(searchResultsPage.isSuccessMessageDisplayed(message));
    }
}
