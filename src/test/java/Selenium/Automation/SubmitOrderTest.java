package Selenium.Automation;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.Data.DataReader;
import Selenium.TestComponents.BaseTest;
import automation.pageObjects.CartPage;
import automation.pageObjects.CheckoutPage;
import automation.pageObjects.ConfirmationPage;
import automation.pageObjects.LoginPage;
import automation.pageObjects.OrderPage;
import automation.pageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

	String productName="ADIDAS ORIGINAL";
	
	@Test(dataProvider="getdataJson",groups= {"OnlyOrder"})
	public void submitOrder(HashMap<String,String> input) throws IOException
	{	
		LoginPage landingpage= launchApplication();
		landingpage.loginApplication(input.get("email"), input.get("password"));
		
		//Waiting Products To Load
		ProductCatalogue pc=new ProductCatalogue(driver);
		
		//Adding To Cart
		List<WebElement> products=pc.getProductsList();
		pc.addToCart(input.get("product"));
		
		//Goto Cart Section
		pc.gotoCart();
		
		//Verifying Added Products
		CartPage cp= new CartPage(driver);
		boolean match= cp.verifyProductDisplay(input.get("product"));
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
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
	}

	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() throws IOException 
	{
		LoginPage landingpage= launchApplication();
		landingpage.loginApplication("prajapati.gaurav016@gmail.com", "Gaurav@1");
		OrderPage op= landingpage.gotoOrderPage();
		Assert.assertTrue(op.verifyOrderHistory(productName));
	}
	
	/*@DataProvider
	public Object[][] getdataParameter()
	{
		return new Object [][] {{"prajapati.gaurav016@gmail.com","Gaurav@1","ADIDAS ORIGINAL"},{"shetty@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
	}*/
	
	/*@DataProvider
	public Object[][] getdataHashMap()
	{
		HashMap<String,String> map= new HashMap<String,String>();
		map.put("email", "prajapati.gaurav016@gmail.com");
		map.put("password", "Gaurav@1");
		map.put("product", "ADIDAS ORIGINAL");
		
		HashMap<String,String> map1= new HashMap<String,String>();
		map1.put("email", "shetty@gmail.com");
		map1.put("password", "Iamking@000");
		map1.put("product", "ADIDAS ORIGINAL");
		
		return new Object [][] {{map},{map1}};
	}*/
	
	@DataProvider
	public Object[][] getdataJson() throws IOException
	{
		DataReader dr= new DataReader();
		List<HashMap<String, String>> data= dr.getJsonData(System.getProperty("user.dir")+"\\src\\test\\java\\Selenium\\Data\\PurchaseOrder.json");
		
		return new Object [][] {{data.get(0)}};
	}
	
}
