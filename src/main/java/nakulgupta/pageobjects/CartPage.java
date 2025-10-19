package nakulgupta.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import nakulgupta.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	@FindBy(css = ".cart h3")
	private List<WebElement> cartProducts;

	@FindBy(css = ".totalRow button")
	WebElement checkoutEle;

	public CartPage(WebDriver driver)

	{

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public Boolean VerifyProductDisplay(String productName) {

		Boolean match = cartProducts.stream().anyMatch(cp -> cp.getText().equalsIgnoreCase(productName));
		return match;

	}

	public CheckoutPage goToCheckout()

	{

		checkoutEle.click();
		CheckoutPage checkoutpage = new CheckoutPage(driver);
		return checkoutpage;

	}

}
