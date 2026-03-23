package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Login extends Base{
	
	@Test
	public void verifyTheUserIsAbleToLoginUsingValidCredentials()
	{
		String username = "admin";
		String password = "admin";
		
		WebElement usernamefield = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		usernamefield.sendKeys(username);
		WebElement passwordfield = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		passwordfield.sendKeys(password);
		WebElement button = driver.findElement(By.xpath("//button[text()='Sign In']"));
		button.click();
		
	}
	
	@Test
	public void verifyTheUserIsAbleToLoginUsingInvalidUsernameAndValidPassword()
	{
		String username = "123admin";
		String password = "admin";
		
		WebElement usernamefield = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		usernamefield.sendKeys(username);
		WebElement passwordfield = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		passwordfield.sendKeys(password);
		WebElement button = driver.findElement(By.xpath("//button[text()='Sign In']"));
		button.click();
		
		
	}
	
	@Test
	public void verifyTheUserIsAbleToLoginUsingValidUsernameAndInvalidPassword()
	{
		String username = "admin";
		String password = "admin0000000";
		
		WebElement usernamefield = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		usernamefield.sendKeys(username);
		WebElement passwordfield = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		passwordfield.sendKeys(password);
		WebElement button = driver.findElement(By.xpath("//button[text()='Sign In']"));
		button.click();
		
		
	}
	@Test
	public void verifyTheUserIsAbleToLoginUsingInvalidUsernameAndInvalidPassword()
	{
		String username = "admin00000000";
		String password = "admin0000000";
		
		WebElement usernamefield = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		usernamefield.sendKeys(username);
		WebElement passwordfield = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		passwordfield.sendKeys(password);
		WebElement button = driver.findElement(By.xpath("//button[text()='Sign In']"));
		button.click();
		
		
	}
	

}
