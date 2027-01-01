# Swag Labs Framework (version B)

A Selenium + TestNG + Allure test framework for [saucedemo.com](https://www.saucedemo.com), covering login, products, cart and checkout. Runs locally and in Jenkins.

## Requirements
- Java 17 or newer
- Maven
- Google Chrome
- Allure CLI (for `mvn allure:serve`)

## Running the tests

### Full suite (17 tests)
mvn clean test "-DsuiteXmlFile=testng.xml"

### Smoke suite (3 tests)
mvn clean test "-DsuiteXmlFile=testng-smoke.xml"

### Parallel suite (17 tests, 3 threads)
mvn clean test "-DsuiteXmlFile=testng-parallel.xml"

### Headless mode
Add `"-Dheadless=true"` to any command above. Example:
mvn clean test "-DsuiteXmlFile=testng.xml" "-Dheadless=true"

### Choosing a browser
Add `"-Dbrowser=chrome"` or `"-Dbrowser=edge"`.

## Allure report
mvn allure:serve "-Dallure.results.directory=../allure-results"


## Bugs found by the tests
1. **Broken product images for `problem_user`**: every product shows the same broken image (`sl-404-...jpg`). Expected: each product has its own image. Actual: all six products show the same image. Caught by `ProductsTest.productImages`.

## Merge conflict
- File: README.md
- Line: 1
- Conflict between branches `conflict-a` (version A) and `conflict-b` (version B)
- Resolution: kept version B and committed the resolved file

## Answers

**1. Bug report for problem_user images.** Title: Product images are all the same broken image for problem_user. Steps: log in as problem_user, open the products page, look at the product images. Expected: each product shows its own image. Actual: all six products show the same broken image (sl-404-Cq1a9k9X.jpg).

**2. What would you lose with a normal Assert in catalogMatches?** With a normal Assert, the test stops at the first wrong price, so the report shows only one failure. SoftAssert collects every wrong product, so the report shows all of them at once.

**3. Why must the driver be a ThreadLocal in the parallel suite?** Without ThreadLocal, all threads share one driver, so one test can close the browser while another is still using it, causing random failures.

**4. The login button id changes tomorrow. How many files change?** One file: `LoginPage.java`. The locator is a private field in that page class only, so no test needs to change.

**5. Why is the Jenkins build yellow and not red?** Yellow (UNSTABLE) means tests failed but the build itself ran. Red means the build broke, for example a compile error.

**6. Why does Jenkins read the Jenkinsfile from GitHub?** So the pipeline definition lives with the code, and every team member gets the same pipeline. Changes go through pull requests, so the pipeline is reviewed like any other code.