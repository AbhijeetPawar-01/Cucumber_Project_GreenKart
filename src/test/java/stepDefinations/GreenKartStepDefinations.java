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

public class GreenKartStepDefinations {
	public WebDriver driver;
	public String landingpageproductName;
	public String offersPageProdcut;

	@Given("User is on GreenCart landing Page")
	public void user_is_on_green_cart_landing_page() {
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

	}

	@When("User search with shotname {string} and extracted actual name of product")
	public void user_search_with_shotname_and_extracted_actual_name_of_product(String shortname)
			throws InterruptedException {
		driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortname);
		Thread.sleep(3000);
		landingpageproductName = driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();

		System.out.println(landingpageproductName + "is extarctd from Homepage");

	}

	@Then("user searched for {string} shortname in offers page")
	public void user_searched_for_shortname_in_offers_page(String shortname) throws InterruptedException {
		driver.findElement(By.linkText("Top Deals")).click();
		Thread.sleep(2000);

		Set<String> windows = driver.getWindowHandles();
		Iterator<String> iDs = windows.iterator();
		String parentWindowId = iDs.next();
		String childWindowId = iDs.next();

		driver.switchTo().window(childWindowId);

		driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys(shortname);
		offersPageProdcut = driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();

	}

	@Then("validate product name in offers page matched with the HomePage")
	public void validate_product_name_in_offers_page_matched_with_the_home_page() {

		Assert.assertEquals(offersPageProdcut, landingpageproductName);

	}
}
