package com.projecthcl.pom;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

class SignIn_Test {

	private WebDriver driver;
	SignInpage3 signInPage;
	
	@BeforeEach
	void setUp() throws Exception {
		signInPage = new SignInpage3(driver);
		driver = signInPage.chromeDriverConnectionSetUp();
		signInPage.vist("https://demo.guru99.com/test/newtours");
	}

	@AfterEach
	void tearDown() throws Exception {
		driver.quit();
	}

	@Test
	void test() throws InterruptedException {
		signInPage.signIn();
		Thread.sleep(2000);
		assertTrue(signInPage.isHomePageDisplayed());
	}

}
