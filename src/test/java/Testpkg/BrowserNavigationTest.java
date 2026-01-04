package Testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.BrowserNavigationPage;

public class BrowserNavigationTest extends Baseclass {

	@Test
	public void verifyBrowserNavigationOnly() throws InterruptedException {

		BrowserNavigationPage bn = new BrowserNavigationPage(driver);

		bn.SearchArticle("Laptop");
		Thread.sleep(3000);

		bn.navigateBack();
		Thread.sleep(3000);
		Assert.assertTrue(driver.getTitle().contains("Wikipedia"));
		System.out.println("Back navigation verified");

		bn.navigateForward();
		Thread.sleep(3000);
		Assert.assertTrue(driver.getTitle().contains("Laptop"));
		System.out.println("Forward navigation verified");
	}
}
