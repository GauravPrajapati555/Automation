package automation.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automation.utilities.ReusableUtilities;

public class OrderPage extends ReusableUtilities {

	WebDriver driver;
	
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> ProductNames;
	
	@FindBy(css=".totalRow button")
	WebElement button;
	
	public Boolean verifyOrderHistory(String productName)
	{
		boolean match=ProductNames.stream().anyMatch(ct->ct.getText().equalsIgnoreCase(productName));
		return match;
	}
	
}
