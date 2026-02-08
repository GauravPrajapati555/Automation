package Selenium.Automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import automation.pageObjects.CartPage;
import automation.pageObjects.CheckoutPage;
import automation.pageObjects.ConfirmationPage;
import automation.pageObjects.LoginPage;
import automation.pageObjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTestDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String productName="ADIDAS ORIGINAL";
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		/*Replaced By Below Code- Logic Section
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.findElement(By.id("userEmail")).sendKeys("prajapati.gaurav016@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Gaurav@1");
		driver.findElement(By.id("login")).click();
		*/
		
		//Login Section
		LoginPage landingpage=new LoginPage(driver);
		landingpage.landingPage();
		landingpage.loginApplication("prajapati.gaurav016@gmail.com", "Gaurav@1");
		
		/*Replaced By Below Code- Waiting Products To Load 
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		*/
		
		//Waiting Products To Load
		ProductCatalogue pc=new ProductCatalogue(driver);
		
		/*Replaced By Below Code- Adding To Cart
		List<WebElement> products= driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod= products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals("ADIDAS ORIGINAL")).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		//Waiting For Message- To Added  
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));		//Taking time to load
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		*/
		
		//Adding To Cart
		List<WebElement> products=pc.getProductsList();
		pc.addToCart(productName);
		
		/*Replaced By Below Code-Goto Cart Section
		driver.findElement(By.cssSelector("[routerlink='/dashboard/cart']")).click();
		*/
		
		//Goto Cart Section
		pc.gotoCart();
		
		/*Replaced By Below Code- Verifying Added Products
		List<WebElement> cart= driver.findElements(By.cssSelector(".cartSection h3"));
		boolean match=cart.stream().anyMatch(ct->ct.getText().equalsIgnoreCase(productName));
		*/
		
		//Verifying Added Products
		CartPage cp= new CartPage(driver);
		boolean match= cp.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		
		/*Replaced By Below Code- Checkout
		driver.findElement(By.cssSelector(".totalRow button")).click();
		*/
		
		//Checkout
		cp.checkout();
		
		/*Replaced By Below Code- Place Order
		Actions a=new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "India").perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		*/
		
		//Place Order
		CheckoutPage checkout= new CheckoutPage(driver);
		checkout.selectCountry("India");
		checkout.submitOrder();
		
		/*Replaced By Below Code- Confirmation Page
		String msg= driver.findElement(By.cssSelector(".hero-primary")).getText();
		*/
		
		//Confirmation Page
		ConfirmationPage page= new ConfirmationPage(driver);
		String message= page.getMessage();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
		
		driver.close();
	}

}
