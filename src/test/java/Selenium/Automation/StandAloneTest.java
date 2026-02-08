package Selenium.Automation;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import automation.pageObjects.CartPage;
import automation.pageObjects.CheckoutPage;
import automation.pageObjects.ConfirmationPage;
import automation.pageObjects.LoginPage;
import automation.pageObjects.ProductCatalogue;

public class StandAloneTest extends BaseTest {

	@Test
	public void submitOrder() throws IOException
	{
		String productName="ADIDAS ORIGINAL";
		
		/*Replace By Below 2 Lines
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		LoginPage landingpage=new LoginPage(driver);
		landingpage.landingPage();
		*/
		
		LoginPage landingpage= launchApplication();
		landingpage.loginApplication("prajapati.gaurav016@gmail.com", "Gaurav@1");
		
		//Waiting Products To Load
		ProductCatalogue pc=new ProductCatalogue(driver);
		
		//Adding To Cart
		List<WebElement> products=pc.getProductsList();
		pc.addToCart(productName);
		
		//Goto Cart Section
		pc.gotoCart();
		
		//Verifying Added Products
		CartPage cp= new CartPage(driver);
		boolean match= cp.verifyProductDisplay(productName);
		AssertJUnit.assertTrue(match);
		
		//Checkout
		cp.checkout();
		
		//Place Order
		CheckoutPage checkout= new CheckoutPage(driver);
		checkout.selectCountry("India");
		checkout.submitOrder();
		
		//Confirmation Page
		ConfirmationPage page= new ConfirmationPage(driver);
		String message= page.getMessage();
		AssertJUnit.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
	}

}
