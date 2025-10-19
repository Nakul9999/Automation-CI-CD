package nakulgupta.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import nakulgupta.TestComponents.BaseTests;
import nakulgupta.pageobjects.ProductCatalogue;

public class ErrorValidations extends BaseTests {

	@Test

	public void submitOrder() throws InterruptedException, IOException {

		String productName = "ZARA COAT 3";
		ProductCatalogue productcatalogue = landingPage.loginApplication("nakulgupta086@gmail.com", "Naku@999");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	
	}

}
