package Pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class page_object_CreateAccount{
	
	public static WebDriver driver;
	
	// create constructor 
	public page_object_CreateAccount(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	// identification of the elements
	
	
	// Create methods
	
	
	
}
