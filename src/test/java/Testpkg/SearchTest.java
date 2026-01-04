package Testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.Homepage;
import Pagepkg.SearchModule;

public class SearchTest extends Baseclass {

	@Test
	public void searchClimateTest() throws InterruptedException {

		Homepage home = new Homepage(driver);
		home.clickEnglish();

		Thread.sleep(3000);

		SearchModule search = new SearchModule(driver);
		search.searchArticle("climate");

		String title = driver.getTitle();
		System.out.println("Page title: " + title);

		Assert.assertTrue(title.contains("climate"));
	}
}
