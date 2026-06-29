package ShubhamLearning.Tests;

import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.event.ActionEvent;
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

import ShubhamLearning.pageObjects.CartPage;
import ShubhamLearning.pageObjects.CataloguePage;
import ShubhamLearning.pageObjects.LandingPage;

public class standAloneTest2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		String productName = "ZARA COAT 3";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		LandingPage lp = new LandingPage(driver);
		// Landing page
		lp.goToLangingPage();
		// Login
		lp.loginAplication("API_JAVA@gmail.com", "IamKing@123");

		// Catalogue page
		CataloguePage cp = new CataloguePage(driver);
		cp.productList();

		cp.getProductByName(productName);
		cp.addProductToCart(productName);
		// catalogue page

		cp.goToCart();

		// cart page

		CartPage cart = new CartPage(driver);
		Boolean match = cart.verifyProductDisplayed(productName);

		// Valiation always be in the test not in methods of Page objects
		Assert.assertTrue(match);
		cart.goToCheckOut();

		driver.findElement(By.xpath("//input[@placeholder=\"Select Country\"]")).sendKeys("India");

		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();

		Thread.sleep(5000);
		WebElement placeOrder = driver.findElement(By.cssSelector(".action__submit"));
		Actions ac = new Actions(driver);
		ac.moveToElement(placeOrder).perform();

		placeOrder.click();

		String message = driver.findElement(By.cssSelector(".hero-primary")).getText();

		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));

		driver.close();
	}
}
