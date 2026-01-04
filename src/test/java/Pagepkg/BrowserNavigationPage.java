
package Pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class BrowserNavigationPage {

	WebDriver driver;

	public BrowserNavigationPage(WebDriver driver) {
		this.driver = driver;
	}

	By searchBox = By.name("search");

	public void SearchArticle(String text) {
		driver.findElement(searchBox).sendKeys(text, Keys.ENTER);
		;
	}

	public void navigateForward() {
		driver.navigate().forward();
	}

	public void navigateBack() {
		driver.navigate().back();
	}
}
