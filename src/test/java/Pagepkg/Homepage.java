package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	WebDriver driver;

	public Homepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "js-link-box-en")
	WebElement englishLink;

	public void clickEnglish() {
		englishLink.click();
	}

	public String Titleverification() {
		return driver.getTitle();
	}

}
