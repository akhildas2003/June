package Pagepkg;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchModule {

	WebDriver driver;

	public SearchModule(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "searchInput")
	WebElement searchBox;

	public void searchArticle(String text) {
		searchBox.clear();
		searchBox.sendKeys(text);
		searchBox.sendKeys(Keys.ENTER);
	}
}
