package edu.tamut.project2.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import edu.tamut.project2.pages.AcademicProgramsPage;
import edu.tamut.project2.pages.ComputerSciencePage;
import edu.tamut.project2.pages.VisitUsPage;

/** Test Case 3: Verify "Computer Science" department page can be reached from the main page. */
public class TestAcademicsComputerScience extends BaseTest {

	@Test
	public void testComputerScienceFromAcademics() {
		// Step 2: click "Academics" in the top navigation bar
		AcademicProgramsPage academicsPage = mainPage.clickAcademics();
		assertTrue(academicsPage.isUndergraduateProgramsDisplayed(), "Undergraduate Programs link");
		assertTrue(academicsPage.isGraduateProgramsDisplayed(), "Graduate Programs link");
		assertTrue(academicsPage.isDoctorateProgramDisplayed(), "Doctorate Program link");
		assertTrue(academicsPage.isOnlineProgramsDisplayed(), "Online Programs link");

		// Step 3: scroll to "Computer Science" and click "Learn More"
		ComputerSciencePage csPage = academicsPage.clickComputerScienceLearnMore();
		assertTrue(csPage.isAccreditationDisplayed(), "Accreditation link");
		assertTrue(csPage.isFacultyDisplayed(), "Faculty link");
		assertTrue(csPage.isApplyDisplayed(), "Apply link");
		assertTrue(csPage.isVisitUsDisplayed(), "Visit Us link");

		// Step 4: click "Visit Us"
		VisitUsPage visitUsPage = csPage.clickVisitUs();
		assertTrue(visitUsPage.isUpcomingEventsDisplayed(), "Upcoming Events link");
		assertTrue(visitUsPage.isScheduleCampusTourDisplayed(), "Schedule a Campus Tour link");
		assertTrue(visitUsPage.isVirtualTourDisplayed(), "Virtual Tour link");
		assertTrue(visitUsPage.getTitle().contains("Visit Us"), "Page title contains Visit Us");
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Computer Science page tests completed!");
	}
}
