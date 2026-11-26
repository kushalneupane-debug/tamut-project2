# Project 2 - Page Object Model (Selenium + TestNG)

UI automation for five test cases on <https://tamut.edu>, written with the Page Object Model.

| # | Test class | Test case |
|---|------------|-----------|
| 1 | `TestVisitUs` | "Visit Us" page from the About menu |
| 2 | `TestSearchComputerScience` | Computer Science appears first in search, then Visit Us |
| 3 | `TestAcademicsComputerScience` | Computer Science reached from Academics, then Visit Us |
| 4 | `TestSearchWomen` | "Women for A&M-Texarkana" appears first in search |
| 5 | `TestAlumniWomen` | Alumni & Friends to "Women for A&M-Texarkana" |

## Structure

```
src/main/java/edu/tamut/project2/pages/   page objects (MainPage, VisitUsPage, SearchResultsPage,
                                          AcademicProgramsPage, ComputerSciencePage, AlumniPage,
                                          WomenForTamutPage, BasePage)
src/test/java/edu/tamut/project2/tests/   TestNG test classes + BaseTest (browser setup/teardown)
testng.xml                                TestNG suite with the five test cases
```

## Run

- Eclipse: right-click `testng.xml` > Run As > TestNG Suite
- Maven: `mvn test`

Requires JDK 17+ and Google Chrome. Selenium Manager downloads the matching ChromeDriver automatically.
