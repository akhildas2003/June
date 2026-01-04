package Pagepkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class ScrollPage {

	WebDriver driver;
	JavascriptExecutor js;

	public ScrollPage(WebDriver driver) {
		this.driver = driver;
		js = (JavascriptExecutor) driver;
	}

	public void scrollDown() {
		js.executeScript("window.scrollBy(0, 1000)");
	}

	public void scrollUp() {
		js.executeScript("window.scrollBy(0, -1000)");
	}

}
