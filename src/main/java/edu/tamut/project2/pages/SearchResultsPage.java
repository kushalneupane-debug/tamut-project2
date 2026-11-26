package edu.tamut.project2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Search results page: https://tamut.edu/search/index.html?q=... */
public class SearchResultsPage extends BasePage {

	public SearchResultsPage(WebDriver driver) {
		super(driver);
		wait.until(d -> d.getCurrentUrl().contains("/search/"));
	}

	/** Title links of the search results whose text contains the given words. */
	private By resultLinkContaining(String text) {
		return By.xpath("//a[contains(@class, 'gs-title')][contains(normalize-space(.), '" + text + "')]");
	}

	public boolean isResultLinkDisplayed(String text) {
		return isDisplayed(resultLinkContaining(text));
	}

	public String getFirstResultHref(String text) {
		WebElement link = firstVisible(resultLinkContaining(text));
		String href = link.getAttribute("data-ctorig");
		return href != null ? href : link.getAttribute("href");
	}

	private void click(By resultLink) {
		WebElement link = firstVisible(resultLink);
		scrollIntoView(link);
		link.click();
		switchToNewestWindow();
	}

	/** First "Computer Science" result that points to the Computer Science department page. */
	public ComputerSciencePage clickFirstComputerScienceResult() {
		click(By.xpath("//a[contains(@class, 'gs-title')][contains(normalize-space(.), 'Computer Science')]"
				+ "[contains(@data-ctorig, '/computer-science/index.html')]"));
		return new ComputerSciencePage(driver);
	}

	/** First "Women" result that is the "Women for A&M Texarkana" page (not a course syllabus PDF). */
	public WomenForTamutPage clickFirstWomenResult() {
		click(resultLinkContaining("Women for A&M"));
		return new WomenForTamutPage(driver);
	}
}
