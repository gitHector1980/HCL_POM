package com.projecthcl.pom;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

class Register_Test {
	//Declaramos primero el webdriver driver
	private WebDriver driver;
	//Creamos un objecto de tipo RegisterPage3 
	//para usar los metodos de esa pagina
	Registerpage2 registerPage;

	@BeforeEach
	void setUp() throws Exception {
		registerPage  = new Registerpage2(driver); 
		driver = registerPage.chromeDriverConnectionSetUp();
		registerPage.vist("https://demo.guru99.com/test/newtours");
	}
	

	@AfterEach
	void tearDown() throws Exception {
		driver.quit();
	}

	@Test
	void test() throws InterruptedException {
		registerPage.registerUser();
		assertEquals("Note: Your user name is qualityadmin.", registerPage.registerMessage());
	}

}
