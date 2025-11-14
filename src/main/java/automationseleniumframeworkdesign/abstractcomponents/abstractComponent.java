package automationseleniumframeworkdesign.abstractcomponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import automationseleniumframeworkdesign.pageobjects.Cartpage;
import automationseleniumframeworkdesign.pageobjects.Orderpage;

public class abstractComponent {
	WebDriver driver;

	public abstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[routerlink*='cart']")
	WebElement cartboxbutton;

	@FindBy(css = "button[routerlink*='myorders']")
	WebElement ordersbutton;

	@FindBy(css = ".ng-animating")
	WebElement spinner;

	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));
	}

	public void waitForWebElementToAppear(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}

	public void waitForElementToDisappear(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	// New method to wait for spinner to disappear
	public void waitForSpinnerToDisappear() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.invisibilityOf(spinner));
		} catch (Exception e) {
			// Spinner might not appear, continue
		}
	}

	// New method to ensure element is clickable
	public void waitForElementToBeClickable(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public Cartpage cartBox() {
		// CRITICAL FIX: Wait for spinner to disappear before clicking
		waitForSpinnerToDisappear();

		// Ensure cart button is clickable
		waitForElementToBeClickable(cartboxbutton);

		cartboxbutton.click();

		Cartpage cartpage = new Cartpage(driver);
		return cartpage;
	}

	public Orderpage goToOrders() {
		// Wait for orders button to be clickable
		waitForElementToBeClickable(ordersbutton);

		Actions a = new Actions(driver);
		a.click(ordersbutton).build().perform();

		// Wait for navigation to complete
		try {
			Thread.sleep(2000); // Give time for page to load
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		Orderpage orderpage = new Orderpage(driver);
		return orderpage;
	}
}