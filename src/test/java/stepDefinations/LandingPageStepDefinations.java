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
import utils.TextContextSetUp;

public class LandingPageStepDefinations {
	public WebDriver driver;
	public String landingpageproductName;
	public String offersPageProdcut;
	TextContextSetUp textContextsetup;

	public LandingPageStepDefinations(TextContextSetUp textContextsetup) {
		this.textContextsetup = textContextsetup;
	}

	@Given("User is on GreenCart landing Page")
	public void user_is_on_green_cart_landing_page() {
		textContextsetup.driver = new ChromeDriver();
		textContextsetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		textContextsetup.driver.manage().window().maximize();
	}

	@When("User search with shotname {string} and extracted actual name of product")
	public void user_search_with_shotname_and_extracted_actual_name_of_product(String shortname)
			throws InterruptedException {

		LandingPage landingPage = new LandingPage(textContextsetup.driver);

		// textContextsetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortname);
		landingPage.search(shortname);
		Thread.sleep(3000);

//		textContextsetup.landingpageproductName = textContextsetup.driver.findElement(By.cssSelector("h4.product-name"))
//				.getText().split("-")[0].trim();

		textContextsetup.landingpageproductName = landingPage.getPoductName().split("-")[0].trim();

		System.out.println(textContextsetup.landingpageproductName + " " + "is extarctd from Homepage");

	}
}
