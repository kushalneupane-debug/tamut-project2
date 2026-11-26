package edu.tamut.project2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Computer Science page: https://tamut.edu/academic-programs/computer-science/index.html */
public class ComputerSciencePage extends BasePage {

	private final By accreditationLink = By.linkText("Accreditation");
	private final By facultyLink = By.linkText("Faculty");
	// The page currently labels this button "Apply to A&M Texarkana Today".
	private final By applyLink = By.partialLinkText("Apply");
	private final By visitUsLink = By.linkText("Visit Us");

	public ComputerSciencePage(WebDriver driver) {
		super(driver);
		wait.until(d -> d.getTitle().contains("Computer Science"));
	}

	public boolean isAccreditationDisplayed() {
		return isDisplayed(accreditationLink);
	}

	public boolean isFacultyDisplayed() {
		return isDisplayed(facultyLink);
	}

	public boolean isApplyDisplayed() {
		return isDisplayed(applyLink);
	}

	public boolean isVisitUsDisplayed() {
		return isDisplayed(visitUsLink);
	}

	public VisitUsPage clickVisitUs() {
		WebElement visitUs = firstVisible(visitUsLink);
		scrollIntoView(visitUs);
		visitUs.click();
		switchToNewestWindow();
		return new VisitUsPage(driver);
	}
}
