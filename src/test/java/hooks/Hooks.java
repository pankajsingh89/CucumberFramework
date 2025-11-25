package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import pages.LoginPage;

public class Hooks {

	public static WebDriver driver;
	public static LoginPage loginPage;

	// @Before execute before all scenarios

	/*
	 * @Before public void setUp() { driver = new ChromeDriver();
	 * driver.manage().window().maximize();
	 * //driver.get("https://practicetestautomation.com/practice-test-login/");
	 * loginPage = new LoginPage(driver); }
	 */

	/*
	 * @After public void tearDown() { driver.quit(); }
	 */

}
