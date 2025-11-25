package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import hooks.Hooks;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

	private WebDriver driver;

	private LoginPage loginPage;

	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		loginPage = new LoginPage(driver);
	}

	@Given("User is on login page")
	public void user_is_on_login_page() {
		driver.get("https://practicetestautomation.com/practice-test-login/");

	}

	@When("User enters {string} and {string}")
	public void user_enters_and(String username, String password) {
		loginPage.enterUsername(username);
		loginPage.enterPassword(password);
	}

	@When("clicks login")
	public void clicks_login() {
		loginPage.clickLoginBtn();
	}

	@Then("User should be logged in successfully")
	public void user_should_be_logged_in_successfully() {

		loginPage.isLoginSuccess();
	}

	@After
	public void tearDown() {
		driver.quit();
	}
}
