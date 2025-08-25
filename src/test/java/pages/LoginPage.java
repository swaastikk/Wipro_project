package pages;

import org.openqa.selenium.*;

public class LoginPage {
    WebDriver driver;

    By emailField = By.id("input-email");
    By passwordField = By.id("input-password");
    By loginButton = By.xpath("//input[@type='submit']");
    By accountPageHeading = By.xpath("//h2[text()='My Account']");

    public LoginPage(WebDriver driver) { this.driver = driver; }
    public void login(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }
    public boolean isAccountPageHeadingPresent() {
        return driver.findElements(accountPageHeading).size() > 0;
    }
}
