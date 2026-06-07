package stepDefinations;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import utils.TextContextSetUp;

public class OffersPageStepDefination {
	public WebDriver driver;
	public String offersPageProduct;
	TextContextSetUp textContextsetup;
	public String landingpageproductName;

	public OffersPageStepDefination(TextContextSetUp textContextsetup) {
		this.textContextsetup = textContextsetup;

	}

	@Then("user searched for {string} shortname in offers page")
	public void user_searched_for_shortname_in_offers_page(String shortname) throws InterruptedException {

//		textContextsetup.driver.findElement(By.linkText("Top Deals")).click();
		Thread.sleep(2000);
		switchToOffersPage(); // craetted seperate method below
//		Set<String> windows = textContextsetup.driver.getWindowHandles();
//		Iterator<String> iDs = windows.iterator();
//		String parentWindowId = iDs.next();
//		String childWindowId = iDs.next();
//
//		textContextsetup.driver.switchTo().window(childWindowId);
		Thread.sleep(2000);
		OffersPage offerpage = new OffersPage(textContextsetup.driver);

		// textContextsetup.driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys(shortname);
		offerpage.searchitem(shortname);
		offersPageProduct = offerpage.getProductByName();
		// offersPageProduct = textContextsetup.driver.findElement(By.cssSelector("tr
		// td:nth-child(1)")).getText();

		System.out.println(offersPageProduct);

	}

	// *******************method to switch to offersPge*********************

	public void switchToOffersPage() {
//		textContextsetup.driver.findElement(By.linkText("Top Deals")).click();
		LandingPage landingpage = new LandingPage(textContextsetup.driver);
		landingpage.selectTopDeals();
		Set<String> windows = textContextsetup.driver.getWindowHandles();
		Iterator<String> iDs = windows.iterator();
		String parentWindowId = iDs.next();
		String childWindowId = iDs.next();

		textContextsetup.driver.switchTo().window(childWindowId);
	}

	@Then("validate product name in offers page matched with the HomePage")
	public void validate_product_name_in_offers_page_matched_with_the_home_page() throws InterruptedException {
		Thread.sleep(2000);

		Assert.assertEquals(offersPageProduct, textContextsetup.landingpageproductName);

	}
}
