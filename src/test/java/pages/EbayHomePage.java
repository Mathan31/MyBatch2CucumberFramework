package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import utils.PropertyReader;

public class EbayHomePage {
	/**
	 * 1. Each Application page should map to Java Class
	 * 2. Each Page class should have corresponding locators in it
	 * 3. Each actions related to that specific page should be in the class
	 * 4. Each method should perform only one actions
	 */
	private WebDriver driver;
	private By productNameTxt = By.id("gh-ac");
	private By prodCatagoryDrop = By.id("gh-cat");
	private By searchButton = By.xpath("//span[text()='Search']");
	private By searchResult = By.xpath("(//h1[@class='srp-controls__count-heading']/span)[1]");
	private String sURL = PropertyReader.readDataFromPropertyFile("environment", "ebay");
	
	public EbayHomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void navigateToEbay() {
		driver.get(sURL);
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		}
	
	public void enterSearchText(String prodName) {
		WebElement oSearch;
		oSearch = driver.findElement(productNameTxt);
		oSearch.clear();
		oSearch.sendKeys(prodName);
	}
	
	public void selectProdCatagory(String prodCatagory) {
		WebElement oDropdown;
		oDropdown = driver.findElement(prodCatagoryDrop);
		Select oSelect = new Select(oDropdown); // Select class is prefered only for a dropdown with select tag.
		oSelect.selectByVisibleText(prodCatagory);
	}

	public void clickOnSearchButton() {
		WebElement oBtn = driver.findElement(searchButton);
		oBtn.click();
	}
	
	public String getSearchResult() {
		WebElement result;
		result = driver.findElement(searchResult);
		String resultText = result.getText();
		return resultText;
	}

}
