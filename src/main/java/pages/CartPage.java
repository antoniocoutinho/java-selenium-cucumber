package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class CartPage {
    private WebDriver driver;
    private By cartLink = By.className("cart-label");
    private By productRows = By.cssSelector(".cart-item-row");
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }
    public void openCart() {
        driver.findElement(cartLink).click();
    }
    public boolean isProductInCart() {
        return driver.findElements(productRows).size() > 0;
    }
}
