package pages;

import org.openqa.selenium.*;

public class SearchResultsPage {
    WebDriver driver;
    public SearchResultsPage(WebDriver driver) { this.driver = driver; }
    public boolean isProductDisplayed(String productName) {
        return driver.findElements(By.linkText(productName)).size() > 0;
    }
    public void addProductToCart(String productName) {
        WebElement productElement = driver.findElement(By.linkText(productName));
        WebElement parent = productElement.findElement(By.xpath("./ancestor::div[contains(@class,'product-thumb')]"));
        parent.findElement(By.xpath(".//button[contains(@onclick, 'cart.add')]")).click();
    }
    public boolean isSuccessMessageDisplayed(String message) {
        return driver.findElements(By.xpath("//*[contains(text(),'" + message + "')]")).size() > 0;
    }
}

