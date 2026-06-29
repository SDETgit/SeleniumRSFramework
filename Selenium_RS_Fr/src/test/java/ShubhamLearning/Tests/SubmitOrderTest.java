package ShubhamLearning.Tests;

import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.event.ActionEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chromium.ChromiumNetworkConditions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ShubhamLearning.TestComponents.BaseTests;
import ShubhamLearning.pageObjects.CartPage;
import ShubhamLearning.pageObjects.CataloguePage;
import ShubhamLearning.pageObjects.LandingPage;
import ShubhamLearning.pageObjects.OrderPage;
import ShubhamLearning.pageObjects.CheckoutPage;
import ShubhamLearning.pageObjects.ConfirmationPage;

public class SubmitOrderTest extends BaseTests {
	String productName = "ZARA COAT 3";

	// public void SubmitOrder(String username, String password, String productName)
	// throws IOException {
	@Test(dataProvider = "getData", groups = "Purchase")

	public void SubmitOrder(HashMap<String, String> input) throws IOException {

		// Landing page will be taken care by Before method

		// Login
		CataloguePage cp = lp.loginAplication(input.get("email"), input.get("password"));

		// Catalogue page

		cp.productList();

		cp.getProductByName(input.get("productName1"));
		cp.addProductToCart(input.get("productName1"));
		// catalogue page

		CartPage cart = cp.goToCart();

		// cart page

		Boolean match = cart.verifyProductDisplayed(input.get("productName1"));

		// Valiation always be in the test not in methods of Page objects
		Assert.assertTrue(match);

		CheckoutPage cop = cart.goToCheckOut();

		// Checkout page
		cop.selectCountry("India");
		ConfirmationPage conpage = cop.placeOrder();

		// Confirmation page

		Assert.assertTrue(conpage.orderConfirmationMessage().equalsIgnoreCase("Thankyou for the order."));

		System.out.println("Test is passed ");
	}

	@Test(dependsOnMethods = { "SubmitOrder" })
	public void OrderHistroyTest() throws IOException {

		// Login
		CataloguePage cp = lp.loginAplication("API_JAVA@gmail.com", "IamKing@123");
		OrderPage op = cp.goToOrders();

		Assert.assertTrue(op.VerifyOrderDisplay(productName));
		// Catalogue page

	}

	/*
	 * @DataProvider public Object[][] getData() throws IOException {
	 * 
	 * 
	 * HashMap<String, String> hm = new HashMap<String, String>(); hm.put("email",
	 * "API_JAVA@gmail.com"); hm.put("password", "IamKing@123");
	 * hm.put("productName1", "ZARA COAT 3");
	 * 
	 * HashMap<String, String> hm1 = new HashMap<String, String>(); hm1.put("email",
	 * "API_JAVA@gmail.com"); hm1.put("password", "IamKing@123");
	 * hm1.put("productName1", "ADIDAS ORIGINAL");
	 * 
	 * //List<HashMap<String, String>> data = readJsonToMap( //
	 * System.getProperty("user.dir") +
	 * "\\src\\test\\java\\ShubhamLearning\\data\\TestData.json"); //return new
	 * Object[][] { { data.get(0) }, { data.get(1) } };
	 * 
	 * return new Object[][] { { hm }, {hm1} }; }
	 */

	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = readJsonToMap(
				System.getProperty("user.dir") + "\\src\\test\\java\\ShubhamLearning\\data\\TestData.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

	/*
	 * @DataProvider public Object[][] getData(){
	 * 
	 * return new Object[][] {{"API_JAVA@gmail.com",
	 * "IamKing@123","ZARA COAT 3"},{"API_JAVA@gmail.com",
	 * "IamKing@123","ADIDAS ORIGINAL"}}; }
	 */

}
