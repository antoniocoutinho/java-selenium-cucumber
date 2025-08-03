package stepdefinitions;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.BooksPage;
import pages.CartPage;
import pages.HomePage;
import utils.DriverFactory;
public class CartSteps {
    WebDriver driver = DriverFactory.getDriver();
    HomePage homePage = new HomePage(driver);
    BooksPage booksPage = new BooksPage(driver);
    CartPage cartPage = new CartPage(driver);
    @Given("user accesses the e-commerce website")
    public void accessSite() {
        driver.get("https://demowebshop.tricentis.com/");
    }
    @When("they navigate to the books section")
    public void accessBooks() {
        homePage.navigateToBooks();
    }
    @When("adds the first book to the cart")
    public void addBook() {
        booksPage.addFirstBookToCart();
    }
    @Then("the book should appear in the shopping cart")
    public void checkCart() {
        cartPage.openCart();
        Assertions.assertTrue(cartPage.isProductInCart());
    }
}
