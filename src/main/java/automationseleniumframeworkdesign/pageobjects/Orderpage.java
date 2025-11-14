package automationseleniumframeworkdesign.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import automationseleniumframeworkdesign.abstractcomponents.abstractComponent;

public class Orderpage extends abstractComponent {
	public WebDriver driver;

	public Orderpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//tr/td[2]")
	List<WebElement> orderlistitem;

	@FindBy(css="tbody tr")
	List<WebElement> orderRows;

	// Multiple locator options to try
	By orderTableLocator = By.cssSelector("tbody");
	By orderTableRows = By.cssSelector("tbody tr");


	public boolean getNameFromOrderList(String productname) {
		try {
			// Wait for the table to be present
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.presenceOfElementLocated(orderTableLocator));

			// Wait a bit for data to populate
			Thread.sleep(2000);

			// If no items found with XPath, print all available elements
			if (orderlistitem.isEmpty()) {
				System.err.println("ERROR: No order items found with xpath //tr/td[2]");
				System.err.println("Trying to find all table cells...");

				// Try to find all cells in the table
				List<WebElement> allCells = driver.findElements(By.cssSelector("tbody tr td"));
				System.err.println("Total cells found: " + allCells.size());

				for (int i = 0; i < allCells.size(); i++) {
					System.err.println("Cell " + i + ": " + allCells.get(i).getText());
				}

				// Try getting second column specifically
				List<WebElement> secondColumn = driver.findElements(By.cssSelector("tbody tr td:nth-child(2)"));
				System.err.println("Second column cells: " + secondColumn.size());
				secondColumn.forEach(cell -> System.err.println("  -> " + cell.getText()));

				return false;
			}

			// Print what we found
			System.out.println("=== Checking Orders ===");
			System.out.println("Total order items found: " + orderlistitem.size());
			System.out.println("Looking for: '" + productname + "'");

			// Check each item
			for (WebElement item : orderlistitem) {
				String itemText = item.getText().trim();
				System.out.println("Found order: '" + itemText + "'");

				// Try multiple comparison methods
				if (itemText.equalsIgnoreCase(productname.trim())) {
					System.out.println("MATCH FOUND!");
					return true;
				}

				// Also try contains for partial match
				if (itemText.toLowerCase().contains(productname.toLowerCase().trim())) {
					System.out.println("PARTIAL MATCH FOUND!");
					return true;
				}
			}

			System.out.println("No match found for: " + productname);
			return false;

		} catch (Exception e) {
			System.err.println("Exception in getNameFromOrderList: " + e.getMessage());
			e.printStackTrace();
			return false;
		}
	}
}