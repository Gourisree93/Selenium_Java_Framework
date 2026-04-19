package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterUsername(String userName) {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
	}

	public void enterPassword(String password) {
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
	}

	public void clickLoginButton() {
		driver.findElement(By.id("login-button")).click();
	}
}