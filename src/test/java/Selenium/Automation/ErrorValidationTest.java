package Selenium.Automation;

import org.testng.annotations.Test;
import org.testng.Assert;
import java.io.IOException;
import Selenium.TestComponents.BaseTest;
import Selenium.TestComponents.Retry;
import automation.pageObjects.LoginPage;

public class ErrorValidationTest extends BaseTest {

	@Test(retryAnalyzer=Retry.class)
	public void error() throws IOException
	{
		String productName="ADIDAS ORIGINAL";
		
		LoginPage landingpage= launchApplication();
		landingpage.loginApplication("prajapati.gaurav016@gmail.com", "Gaurav@123");
		
		Assert.assertEquals("Incorrect email password.", landingpage.getErrorMessage());
	}
}
