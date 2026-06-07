package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {
	public WebDriver driver;

	public OffersPage(WebDriver driver) {
		this.driver = driver;
	}

	By search = By.xpath("//input[@id='search-field']");

	By productName = By.cssSelector("tr td:nth-child(1)");

	public void searchitem(String itemName) {

		driver.findElement(search).sendKeys(itemName);
	}

	public void getSearchText() {
		driver.findElement(search).getText();
	}

	public String getProductByName() {
		return driver.findElement(productName).getText();
	}

}
