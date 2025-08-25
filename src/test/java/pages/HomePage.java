package pages;


import org.openqa.selenium.*;

public class HomePage {
    WebDriver driver;

    By myAccountMenu = By.xpath("//span[text()='My Account']");
    By loginButton = By.linkText("Login");
    By searchBox = By.name("search");
    By searchButton = By.xpath("//button[@type='button' and contains(@class,'search')]");

    public HomePage(WebDriver driver) { this.driver = driver; }

    public void openMyAccountMenu() { driver.findElement(myAccountMenu).click(); }
    public void clickLogin() { driver.findElement(loginButton).click(); }
    public void searchForProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
    }
}
