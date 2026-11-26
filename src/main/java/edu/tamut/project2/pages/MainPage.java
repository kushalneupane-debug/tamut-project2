package edu.tamut.project2.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** TAMUT main page: https://tamut.edu */
public class MainPage extends BasePage {

	private static final String URL = "https://tamut.edu";

	@FindBy(id = "searchBox")
	private WebElement searchBox;

	@FindBy(xpath = "//a[@title = 'About TAMUT']")
	private WebElement aboutMenu;

	@FindBy(xpath = "//a[@title = 'About TAMUT']/following-sibling::ul//a[normalize-space() = 'Visit Us']")
	private WebElement visitUsItem;

	@FindBy(xpath = "//ul[contains(@class, 'main-nav')]/li/a[normalize-space() = 'Academics']")
	private WebElement academicsMenu;

	@FindBy(xpath = "//a[normalize-space() = 'Alumni & Friends']")
	private WebElement alumniAndFriendsLink;

	public MainPage(WebDriver driver) {
		super(driver);
	}

	public void open() {
		driver.get(URL);
	}

	public void hoverOverAbout() {
		new Actions(driver).moveToElement(aboutMenu).perform();
	}

	/** About menu > Visit Us */
	public VisitUsPage clickVisitUsFromAboutMenu() {
		hoverOverAbout();
		wait.until(ExpectedConditions.elementToBeClickable(visitUsItem)).click();
		return new VisitUsPage(driver);
	}

	public AcademicProgramsPage clickAcademics() {
		wait.until(ExpectedConditions.elementToBeClickable(academicsMenu)).click();
		return new AcademicProgramsPage(driver);
	}

	public AlumniPage clickAlumniAndFriends() {
		wait.until(ExpectedConditions.elementToBeClickable(alumniAndFriendsLink)).click();
		return new AlumniPage(driver);
	}

	public SearchResultsPage search(String searchInput) {
		wait.until(ExpectedConditions.elementToBeClickable(searchBox));
		searchBox.sendKeys(searchInput + Keys.ENTER);
		return new SearchResultsPage(driver);
	}
}
