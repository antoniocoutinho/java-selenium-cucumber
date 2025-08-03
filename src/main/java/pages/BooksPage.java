package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class BooksPage {
    private WebDriver driver;
    private By firstAddToCartBtn = By.xpath("(//input[@value='Add to cart'])[1]");
    public BooksPage(WebDriver driver) {
        this.driver = driver;
    }
    public void addFirstBookToCart() {
        driver.findElement(firstAddToCartBtn).click();
    }
}
