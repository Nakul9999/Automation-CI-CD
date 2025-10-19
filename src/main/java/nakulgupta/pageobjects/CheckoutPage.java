package nakulgupta.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import nakulgupta.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath= "//input[@placeholder='Select Country']")
	WebElement selectCountry;
	
	@FindBy(xpath= "//body//app-root//button[2]")
	WebElement submitButt;
	
	
	public void chooseCountry()
	{
		
		Actions a = new Actions(driver);
		a.sendKeys(selectCountry, "India").build().perform();
		
	}
	
	
	
}
