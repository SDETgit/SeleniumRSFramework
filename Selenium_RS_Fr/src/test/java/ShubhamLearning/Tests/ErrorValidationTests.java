package ShubhamLearning.Tests;

import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.event.ActionEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chromium.ChromiumNetworkConditions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import ShubhamLearning.TestComponents.BaseTests;
import ShubhamLearning.TestComponents.retry;
import ShubhamLearning.pageObjects.CartPage;
import ShubhamLearning.pageObjects.CataloguePage;
import ShubhamLearning.pageObjects.LandingPage;
import ShubhamLearning.pageObjects.CheckoutPage;
import ShubhamLearning.pageObjects.ConfirmationPage;

public class ErrorValidationTests extends BaseTests {
	@Test (groups = {"ErrorValidation"})
	public void SubmitOrder() throws IOException {

		CataloguePage cp = lp.loginAplication("API_JAVA@gmail.com", "Iam123");

		Assert.assertEquals(lp.errorMessage(), "Incorrect email or password.");

		// Catalogue page

	}
	
	@Test ( retryAnalyzer = retry.class)
	public void verifyProductDisplayedt() {
		String productName = "ZARA COAT 3";

		// Landing page will be taken care by Before method

		// Login
		CataloguePage cp = lp.loginAplication("API_JAVA@gmail.com", "IamKing@123");
		// Catalogue page
		cp.productList();
		cp.getProductByName(productName);
		cp.addProductToCart(productName);
		// catalogue page
		CartPage cart = cp.goToCart();
		// cart page
		Boolean match = cart.verifyProductDisplayed("ZARA COAT 3");
		// Valiation always be in the test not in methods of Page objects
		Assert.assertFalse(match);
	}
}
