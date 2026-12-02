
# Tubi - Automated Software Testing

## About the Project

This project was created for the CEN 4072 Software Testing course at Florida Gulf Coast University. The purpose of this project is to test different features of the Tubi streaming platform using automated software testing tools.

Our goal is to verify that the website functions as expected, identify potential issues, and demonstrate how automated testing can improve software reliability.

## Website Under Test

https://tubitv.com/

## Tools and Technologies

- Java
- Selenium WebDriver
- TestNG
- Apache Maven
- IntelliJ IDEA
- Google Chrome
- Git and GitHub

## Test Suite

The project contains 8 test classes, each with 5 test methods, for a total of 40 automated test cases.

| Class | Testing Area |
| --- | --- |
| HomePageTest | Homepage functionality |
| LoginTest | Login page and input fields |
| RegistrationTest | Account registration |
| CategoryTest | Content categories |
| MovieDetailsTest | Movie information and controls |
| FooterTest | Footer links and resources |
| BrowserNavigationTest | Browser navigation |
| HomePageTabsTest | Multiple features working together |

The BaseTest class contains shared browser setup, cleanup, and reusable testing methods.

## Running the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Load the Maven dependencies.
4. Make sure Google Chrome is installed.
5. Run individual test classes or execute testng.xml to run the complete test suite.
6. Review the TestNG results.

Screenshots are automatically generated when tests fail to assist with troubleshooting.

## Project Status

Currently in development and testing. Test cases are being reviewed and updated based on execution results.

## Course Information

- University: Florida Gulf Coast University
- Course: CEN 4072 - Software Testing
- Semester: Fall 2026
- Assignment: Final Project
