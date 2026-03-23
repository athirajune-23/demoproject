package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;
	
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']")WebElement managenewsmoreinfo;

	@FindBy(xpath="//a[@data-toggle=\"dropdown\"]")WebElement admin;
	@FindBy(xpath="//i[@class='ace-icon fa fa-power-off']")WebElement logout;
	@FindBy(xpath="//button[text()='Sign In']")WebElement signin;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public ManageNewsPage clickOnManageNewsMoreInfo() {
		managenewsmoreinfo.click();
		return new ManageNewsPage(driver);
	}
	
	
	
	
	
	
	
	
	
	
	public void clickOnAdminButton()
	{
		admin.click();
    }
	
	public void ClickOnNewLogoutButton()
	{
		logout.click();
	}
	
	public boolean isSignInDisplayed()
	{
		return signin.isDisplayed();
		
	}

}
