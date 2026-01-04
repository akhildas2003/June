package Testpkg;

import org.testng.annotations.Test;

import Basepkg.Baseclass;
import Pagepkg.Homepage;
import Pagepkg.ScrollPage;

public class ScrollTest extends Baseclass {

	@Test
	public void scrollUpAndDownTest() throws InterruptedException {
		Homepage home = new Homepage(driver);
		home.clickEnglish();

		ScrollPage scroll = new ScrollPage(driver);
		scroll.scrollDown();
		Thread.sleep(3000);

		scroll.scrollUp();
		Thread.sleep(3000);

	}
}
