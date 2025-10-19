package nakulgupta.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import nakulgupta.TestComponents.BaseTests;
import nakulgupta.pageobjects.CartPage;
import nakulgupta.pageobjects.CheckoutPage;
import nakulgupta.pageobjects.LandingPage;
import nakulgupta.pageobjects.ProductCatalogue;
import nakulgupta.pageobjects.ordersPage;

public class StandAloneTest extends BaseTests {
	String productName = "ZARA COAT 3";

	@Test

	public void submitOrder() throws InterruptedException, IOException {

		
		ProductCatalogue productcatalogue = landingPage.loginApplication("nakulgupta086@gmail.com", "Nakul@999");

		List<WebElement> products = productcatalogue.getProductList();
		productcatalogue.addProductToCart(productName);

		Thread.sleep(3000);
		CartPage cartpage = productcatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.goToCheckout();
		checkoutpage.chooseCountry();

		Thread.sleep(2000);
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//body//app-root//button[2]")).click();
		driver.findElement(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")).click();

		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("ThANKYOU FOR THE ORDER."));

	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	
	public void verifyOrderItem()
	{
		ProductCatalogue productcatalogue = landingPage.loginApplication("nakulgupta086@gmail.com", "Nakul@999");
		ordersPage orderpage = productcatalogue.goToOrdersPage();
		Assert.assertTrue(orderpage.VerifyOrdersDisplay(productName));

		
	}

}
