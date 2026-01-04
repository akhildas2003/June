package Testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.Homepage;

public class HomeTest extends Baseclass {

	@Test
	public void clickEnglishTest() throws InterruptedException {

		Homepage home = new Homepage(driver);
		home.clickEnglish();

		Thread.sleep(3000);

		String actualTitle = home.Titleverification();
		System.out.println("Page Title: " + actualTitle);

		Assert.assertTrue(actualTitle.contains("Wikipedia"));
	}
}