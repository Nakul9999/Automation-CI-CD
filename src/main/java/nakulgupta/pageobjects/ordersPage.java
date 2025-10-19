package nakulgupta.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import nakulgupta.AbstractComponents.AbstractComponent;

public class ordersPage extends AbstractComponent {
	
WebDriver driver;
	
	public ordersPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css="tr td:nth-child(3)")
	private List<WebElement> findOrder;
	
	public Boolean VerifyOrdersDisplay(String productName) {

		Boolean match = findOrder.stream().anyMatch(cp -> cp.getText().equalsIgnoreCase(productName));
		return match;
	
	
	}
}
