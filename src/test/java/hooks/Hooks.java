package hooks;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;
public class Hooks {
    @Before
    public void beforeScenario() {
        // browser initialized in steps
    }
    @After
    public void afterScenario() {
        DriverFactory.closeDriver();
    }
}
