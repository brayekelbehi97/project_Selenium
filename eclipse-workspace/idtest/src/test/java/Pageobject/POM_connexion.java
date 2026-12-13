package Pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class POM_connexion{
	
	public static WebDriver driver;
	
	// create constructor 
		public POM_connexion(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
	
		// identification des éléments 
		
		@FindBy (how=How.NAME,  using ="email")
		public static WebElement Email;
		
		@FindBy (how=How.NAME, using="password")
		public static WebElement password;
		
		@FindBy (how=How.XPATH, using ="//button[@data-qa='login-button']")
		public static WebElement Login;
		
		
		@FindBy (how=How.XPATH, using ="//b[normalize-space()='Brayek behi']")
		public static WebElement name_profil;
		
		
		//                              CREATION DES METHODS
		
		public void input_email(String e) {
			Email.sendKeys(e);
			
		}
		
		public void input_pass(String p) {
			password.sendKeys(p);
			
		}
		
		public void Login_BT() {
			Login.click();
			
		}
		
		public String verify_profil() {
			String name_obt;
			name_obt=name_profil.getText();
			return name_obt;
		}
		
		
		
		
}