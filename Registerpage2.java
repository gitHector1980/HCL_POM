package com.projecthcl.pom;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// segunda clase localizadores 
//y acciones sobre esta pagina y hereda de la clase base	
public class Registerpage2 extends Base1{
	//copiamos los locators que ya teniamos declarados en la clase de
	//mercury tours y creamos 2 metodos
	By registerLinkLocator = By.linkText("REGISTER");	
	By registerPageLocator = By.xpath("//img[@src='images/mast_register.gif']");
	
	By userNameLocator = By.id("email");	
	By paswordNameLocator = By.name("password");
	By confirmPasswordLocator = By.cssSelector("input[name='confirmPassword']");
	By registerButtonLocator = By.name("submit");
	
	By homePage = By.xpath("(//a[@href='index.php'])[1]");
	By arubaHomeImage = By.xpath("//img[@alt='Featured Destination: Aruba']");
	By userNameHomeLocator = By.name("userName");
	By userNamePasswordHomeLocator = By.name("password");
	By submitHomeButtonLocator = By.name("submit");
	By successMessageLocator = By.xpath("//h3[contains(text(), 'Login Successfully')]");
	//Nuevo locator
	By registeredmessage = By.tagName("font");
	//y agregamos el contrusctor que ya tiene la clase base
	public Registerpage2(WebDriver driver) {
		super(driver);		
	}
	//Metodo 1 si está disponible el registerPage locator
	//ingresa/ escribe lo que contengan las variables de 
	//usernameLocator, paswordNameLocator confirmará 
	//lo que contenga confirmPasswordLocator y dará click al registerButton
	public void registerUser() throws InterruptedException {
		
		click(registerLinkLocator);
		Thread.sleep(2000);
		if(isDisplayed(registerPageLocator)) {
			type("qualityadmin",userNameLocator);
			type("pass1", paswordNameLocator);
			type("pass1", confirmPasswordLocator);
			
			click(registerButtonLocator);
		}else {
			System.out.println("Register page was not found");
		}
		
	}
	//En este metodo solo se verifica que se haga el retrive del texto
	//del elemento numero 5 de la lista de webElements que creamos
	public String registerMessage() {
		List<WebElement> fonts = findElements(registeredmessage);
		return getText(fonts.get(5));
	}	

}
