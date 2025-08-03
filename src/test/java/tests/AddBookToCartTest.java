package tests;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import pages.BooksPage;
import pages.CartPage;
import pages.HomePage;
import utils.DriverFactory;
public class AddBookToCartTest {
    private WebDriver driver;
    private HomePage homePage;
    private BooksPage booksPage;
    private CartPage cartPage;
    @BeforeEach
    public void setup() {
        driver = DriverFactory.getDriver();
        driver.get("https://demowebshop.tricentis.com/");
        homePage = new HomePage(driver);
        booksPage = new BooksPage(driver);
        cartPage = new CartPage(driver);
    }
    @Test
    public void testAddBookToCart() {
        homePage.navigateToBooks();
        booksPage.addFirstBookToCart();
        cartPage.openCart();
        Assertions.assertTrue(cartPage.isProductInCart(), "Product not found in the cart");
    }
    @AfterEach
    public void teardown() {
        DriverFactory.closeDriver();
    }
}
