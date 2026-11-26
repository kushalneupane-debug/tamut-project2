package edu.tamut.project2.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import edu.tamut.project2.pages.AlumniPage;
import edu.tamut.project2.pages.WomenForTamutPage;

/** Test Case 5: Verify navigation from the Alumni page to "Women for A&M-Texarkana". */
public class TestAlumniWomen extends BaseTest {

	@Test
	public void testWomenForTamutFromAlumni() {
		// Step 2: click "Alumni & Friends" in the top navigation bar
		AlumniPage alumniPage = mainPage.clickAlumniAndFriends();
		assertTrue(alumniPage.isOrderAlumniBrickDisplayed(), "Order Alumni Brick link");
		assertTrue(alumniPage.isAlumniAssociationDisplayed(), "Alumni Association link");
		assertTrue(alumniPage.isUpdateAlumniInformationDisplayed(), "Update Alumni Information link");
		assertTrue(alumniPage.isWomenForTamutDisplayed(), "Women for A&M-Texarkana link");

		// Step 3: click "Women for A&M-Texarkana"
		WomenForTamutPage womenPage = alumniPage.clickWomenForTamut();
		assertTrue(womenPage.isMakeScholarshipDonationDisplayed(), "Make a Scholarship Donation link");
		assertTrue(womenPage.isJoinWomenDisplayed(), "Join Women for A&M-Texarkana link");
		assertTrue(womenPage.titleIncludesWomenForTamut(), "Title includes Women for A&M-Texarkana");
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Women TAMUT page tests completed!");
	}
}
