package ShubhamLearning.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ShubhamLearning.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = ".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(css = ".totalRow button")
	WebElement ButtonCheckOut;

	public Boolean verifyProductDisplayed(String  productName) {
		Boolean match = cartProducts.stream().anyMatch(p -> p.getText().equalsIgnoreCase(productName));
		
		return match;

	}

	public CheckoutPage goToCheckOut() {
		ButtonCheckOut.click();
		return new CheckoutPage(driver);
		
	
	}
	// driver.findElement(By.id("userEmail")).sendKeys("API_JAVA@gmail.com");
	// driver.findElement(By.id("userPassword")).sendKeys("IamKing@123");
	// driver.findElement(By.id("login")).click();

}
