package com.projecthcl.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//clase numero 3 heredando de la pagina Base1
public class SignInpage3 extends Base1 {
	//nos traemos los locators solo de la pagina home
	By userHomePage = By.xpath("(//a[@href='index.php'])[1]");
	By arubaHomeImage = By.xpath("//img[@alt='Featured Destination: Aruba']");
	By userNameHomeLocator = By.name("userName");
	By userNamePasswordHomeLocator = By.name("password");
	By submitHomeButtonLocator = By.name("submit");
	By successMessageLocator = By.xpath("//h3[contains(text(), 'Login Successfully')]");
	//declaramos el constructor que lo hace por default
	public SignInpage3(WebDriver driver) {
		super(driver);
		
	}
	//creamos 2 metodos el primero sign in
	public void signIn () {
		if(isDisplayed(userNameHomeLocator)) {
			type("qualityadmin", userNameHomeLocator);
			type("pass1", userNamePasswordHomeLocator );
			click(submitHomeButtonLocator);
		}else{
			System.out.println("username textbox was not present");
		}
		 
	}
	//Metodo booleano dnd conprobaremos si el inicio de sesion fue
	//exitoso
	public boolean isHomePageDisplayed() {
		return isDisplayed(successMessageLocator);
	}	

}
