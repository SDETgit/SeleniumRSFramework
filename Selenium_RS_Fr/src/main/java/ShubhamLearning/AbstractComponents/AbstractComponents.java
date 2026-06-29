package ShubhamLearning.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ShubhamLearning.pageObjects.CartPage;
import ShubhamLearning.pageObjects.OrderPage;

public class AbstractComponents {

	WebDriver driver;

	public AbstractComponents(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
	WebElement cart;
	
	@FindBy(xpath = "//button[@routerlink=\"/dashboard/myorders\"]")
	WebElement Orders;

	public void waitForElementToAppear(By FindBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(FindBy));

	}

	public void waitForVisibilityOfElement(WebElement FindBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfAllElements(FindBy));

	}
	public void waitForElementToDisapear(WebElement FindBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(FindBy));

	}

	public void waitForElementToBeClickable(By meesage2) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(meesage2)))
		;

	}

	public CartPage goToCart() {
		cart.click();
		CartPage cart = new CartPage(driver);
		return cart;
	}
	
	public OrderPage goToOrders() {
		Orders.click();
		OrderPage OrderPa = new OrderPage(driver);
		return OrderPa;
	}
}
