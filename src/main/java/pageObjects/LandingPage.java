package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	public WebDriver driver;

	public LandingPage(WebDriver driver) {

		this.driver = driver;
	}

	By search = By.xpath("//input[@type='search']");
	By productName = By.cssSelector("h4.product-name");
	By topdeals =By.linkText("Top Deals");

	// textContextsetup.driver.findElement(By.linkText("Top Deals")).click();
	public void search(String name) {

		driver.findElement(search).sendKeys(name);
	}

	public void getSearchText() {

		driver.findElement(search).getText();
	}

	public String getPoductName() {

		return driver.findElement(productName).getText();
	}

	public void selectTopDeals() {
		driver.findElement(topdeals).click();
	}
}
