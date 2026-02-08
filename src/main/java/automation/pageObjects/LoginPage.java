package automation.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automation.utilities.ReusableUtilities;

public class LoginPage extends ReusableUtilities {

	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void landingPage()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	
	@FindBy(id="userEmail")
	WebElement Email;
	
	@FindBy(id="userPassword")
	WebElement Password;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement error;
	
	@FindBy(id="login")
	WebElement submit;
	
	public void loginApplication(String userEmail, String userPass)
	{
		Email.sendKeys(userEmail);
		Password.sendKeys(userPass);
		submit.click();
	}
	
	public String getErrorMessage()
	{
		waitElement(error);
		return error.getText();
	}
}
