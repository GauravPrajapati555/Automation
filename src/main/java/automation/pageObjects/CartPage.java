package automation.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automation.utilities.ReusableUtilities;

public class CartPage extends ReusableUtilities {

	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css=".cartSection h3")
	List<WebElement> cart;
	
	@FindBy(css=".totalRow button")
	WebElement button;
	
	public Boolean verifyProductDisplay(String productName)
	{
		boolean match=cart.stream().anyMatch(ct->ct.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public void checkout()
	{
		button.click();
	}
	
}
