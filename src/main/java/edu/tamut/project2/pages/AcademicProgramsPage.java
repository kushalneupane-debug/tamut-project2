package edu.tamut.project2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Academic Programs page: https://tamut.edu/academic-programs/index.html */
public class AcademicProgramsPage extends BasePage {

	private final By undergraduateProgramsLink = By.linkText("Undergraduate Programs");
	private final By graduateProgramsLink = By.linkText("Graduate Programs");
	private final By doctorateProgramLink = By.linkText("Doctorate Program");
	private final By onlineProgramsLink = By.linkText("Online Programs");

	/** "Learn More" link inside the "Computer Science, B.S." program card. */
	private final By computerScienceLearnMore = By.xpath(
			"//div[contains(@class, 'title')][starts-with(normalize-space(.), 'Computer Science')]"
					+ "/following-sibling::div[contains(@class, 'button')]/a[normalize-space() = 'Learn More']");

	public AcademicProgramsPage(WebDriver driver) {
		super(driver);
		wait.until(d -> d.getCurrentUrl().contains("academic-programs"));
	}

	public boolean isUndergraduateProgramsDisplayed() {
		return isDisplayed(undergraduateProgramsLink);
	}

	public boolean isGraduateProgramsDisplayed() {
		return isDisplayed(graduateProgramsLink);
	}

	public boolean isDoctorateProgramDisplayed() {
		return isDisplayed(doctorateProgramLink);
	}

	public boolean isOnlineProgramsDisplayed() {
		return isDisplayed(onlineProgramsLink);
	}

	public ComputerSciencePage clickComputerScienceLearnMore() {
		WebElement learnMore = firstVisible(computerScienceLearnMore);
		scrollIntoView(learnMore);
		learnMore.click();
		switchToNewestWindow();
		return new ComputerSciencePage(driver);
	}
}
