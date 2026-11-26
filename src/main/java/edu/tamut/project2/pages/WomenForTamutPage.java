package edu.tamut.project2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Women for A&M-Texarkana page: https://tamut.edu/alumni/wam/index.html */
public class WomenForTamutPage extends BasePage {

	private final By makeScholarshipDonationLink = By.linkText("Make a Scholarship Donation");
	private final By joinWomenLink = By.partialLinkText("Join Women for A&M");

	public WomenForTamutPage(WebDriver driver) {
		super(driver);
		wait.until(d -> d.getTitle().contains("Women for A&M"));
	}

	public boolean isMakeScholarshipDonationDisplayed() {
		return isDisplayed(makeScholarshipDonationLink);
	}

	public boolean isJoinWomenDisplayed() {
		return isDisplayed(joinWomenLink);
	}

	/** The site writes the title with or without the hyphen, so compare without it. */
	public boolean titleIncludesWomenForTamut() {
		return getTitle().replace("-", " ").contains("Women for A&M Texarkana");
	}
}
