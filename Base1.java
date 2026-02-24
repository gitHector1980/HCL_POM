package com.projecthcl.pom;

import java.util.List;
// clase despues de hacer la
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//clase base se debe de hacer primero, despues de hacer la general
public class Base1 {
	//Declaramos el WebDriver como privado
	private WebDriver driver;
	//declaramos el constructor parametrizado con el WebDriver driver
	public Base1(WebDriver driver) {
	//declaramos que este es el webdriver que se va a usar	
		this.driver = driver;			
	}
	//seteamos el metodo que contenga el set up del navegador en este caso chrome
	public WebDriver chromeDriverConnectionSetUp() {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\vedde\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		//el metodo requiere un return
		return driver;
	}
	//seteamos un metodo para webelement by locator
	public WebElement findElement(By locator) {
		//el metodo requiere un return para interactuar con los locators
		return driver.findElement(locator);		
	}
	//seteamos otro metodo para webelements by locators para locators
	public List<WebElement> findElements(By locator){
		//el metodo requiere un return
		return driver.findElements(locator);
	}
	//seteamos otro metodo get text pero con WebElement
	public String getText(WebElement element) {
		//el metodo requiere un return element getText
		return element.getText();		
	}
	//seteamos otro metodo que se va a sobre cargar	
	//para hacer retrives en caso de necesitarlos
	public String getText (By locator) {
		return driver.findElement(locator).getText();
	}
	//seteamos otro metodo para sendkeys void porque no regresa nada
	//y se le manda de parametro String inputText By locator
	public void type(String inputText, By locator) {
		//como no regresa nada solo declaramos el driver en (locator)
		//y con el sendkeys con inputText
		driver.findElement(locator).sendKeys(inputText);
	}
	//seteamos otro metodo para hacer click con void que no regresa nada
	public void click(By locator) {
		driver.findElement(locator).click();		
	}
	//seteamos otro metodo booleano para ver si estan desplegados
	public Boolean isDisplayed(By locator) {
		//declaramos un try catch block para atrapar la exception
		//en caso de que no encuentre el elemento
		try {
			//aqui regresamos que el elemento esté desplegado
			//porque no está cargado, no existe o fue modificado
			return driver.findElement(locator).isDisplayed();
		 //aqui atrapamos la exception de NoSuchElementException	
		}catch(org.openqa.selenium.NoSuchElementException e) {
			return false;
		}
	}
		//setteamos el metodo void que no regresa nada 
	    //para abrir la pagina con get
		public void vist(String url) {			
			driver.get(url);			
		}
		
	}

