package AutomationseleniumFrameworkDesign.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import AutomationseleniumFrameworkDesign.testcomponent.Basetest;
import automationseleniumframeworkdesign.pageobjects.Cartpage;
import automationseleniumframeworkdesign.pageobjects.Checkoutpage;
import automationseleniumframeworkdesign.pageobjects.Orderconfimation;
import automationseleniumframeworkdesign.pageobjects.Orderpage;
import automationseleniumframeworkdesign.pageobjects.Productcatalogue;

public class StandardAloneTest extends Basetest {

	@Test(dataProvider = "getData", groups = { "purchase" })
	public void submitOrderTest(HashMap<String, String> input) throws IOException {

		Productcatalogue productcatalogue = lan.loginAction(input.get("email"), input.get("password"));

		List<WebElement> products = productcatalogue.getProductList();
		productcatalogue.addToCart(input.get("product"));

		Cartpage cartpage = productcatalogue.cartBox();

		boolean match = cartpage.cartItemVerification(input.get("product"));
		Assert.assertTrue(match);
		Checkoutpage checkoutpage = cartpage.checkOut();
		checkoutpage.selectCountry("Ind");

		Orderconfimation orderconfirmation = checkoutpage.placeTheOrder();
		String message = orderconfirmation.orderConfirmationmessage();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods = { "submitOrderTest" }, dataProvider = "getData")
	public void orderPageTest(HashMap<String, String> input) {
		// Login with the same credentials used for ordering
		Productcatalogue productcatalogue = lan.loginAction(input.get("email"), input.get("password"));
		Orderpage orderpage = lan.goToOrders();

		// Verify the product that was ordered with this specific account
		boolean isProductPresent = orderpage.getNameFromOrderList(input.get("product"));
		Assert.assertTrue(isProductPresent, "Product '" + input.get("product") + "' not found in orders");
	}



	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJasonData(System.getProperty("user.dir")
				+ "\\src\\test\\java\\AutomationseleniumFrameworkDesign\\data\\test.Json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

}