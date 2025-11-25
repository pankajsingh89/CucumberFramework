package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage{

	public WebDriver driver;

	private By usernameField = By.id("username");
	private By passwordField = By.id("password");
	private By submitButton = By.id("submit");

	private By successMessage = By.xpath("//h2[contains(text(),'Logged In Successfully')]");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterUsername(String username) {
		driver.findElement(usernameField).sendKeys(username);
		
	}
	
	public void enterPassword(String pass) {
		driver.findElement(passwordField).sendKeys(pass);
	}
	
	public void clickLoginBtn() {
		driver.findElement(submitButton).click();
	}
	
	public boolean isLoginSuccess() {
        return driver.findElements(successMessage).size() > 0;
    }
}
