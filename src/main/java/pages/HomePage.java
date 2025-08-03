package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class HomePage {
    private WebDriver driver;
    private By booksLink = By.linkText("Books");
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    public void navigateToBooks() {
        driver.findElement(booksLink).click();
    }
}
