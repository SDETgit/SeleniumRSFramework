package ShubhamLearning.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ShubhamLearning.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userPassword")
	WebElement userPassword;

	@FindBy(id = "login")
	WebElement login;

	@FindBy(xpath = "//div[@aria-label='Incorrect email or password.']")
	WebElement errorPopUp;

	public String errorMessage() {
		waitForVisibilityOfElement(errorPopUp);
		return errorPopUp.getText();
	}

	public CataloguePage loginAplication(String email, String Password) {
		userEmail.sendKeys(email);
		userPassword.sendKeys(Password);
		login.click();
		CataloguePage cp = new CataloguePage(driver);
		return cp;
	}

	public void goToLangingPage() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	// driver.findElement(By.id("userEmail")).sendKeys("API_JAVA@gmail.com");
	// driver.findElement(By.id("userPassword")).sendKeys("IamKing@123");
	// driver.findElement(By.id("login")).click();

}
