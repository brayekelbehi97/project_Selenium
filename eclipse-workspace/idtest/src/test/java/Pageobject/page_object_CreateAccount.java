package Pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class page_object_CreateAccount{
	
	public static WebDriver driver;
	
	// create constructor 
	public page_object_CreateAccount(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	// identification of the elements
	
	@FindBy (how=How.XPATH, using="//i[@class='fa fa-lock']")
	public static WebElement sign_login;
	
	@FindBy (how=How.NAME, using="name")
	public static WebElement name;
	
	@FindBy (how=How.XPATH, using="//input[@data-qa='signup-email']")
	public static WebElement mail_address;
	
	@FindBy (how=How.XPATH, using="//button[@data-qa='signup-button']")
	public static WebElement bt_signup;
	
	
	@FindBy (how=How.ID, using ="uniform-id_gender1")
	public static WebElement Mr;
	
	@FindBy (how=How.ID, using ="uniform-id_gender2")
	public static WebElement Mrs;
	
	@FindBy (how=How.ID, using="password")
	public static WebElement input_password;
	
	@FindBy (how=How.ID, using ="days")
	public static WebElement day;
	
	@FindBy (how=How.NAME, using ="months")
	public static WebElement month;
	
	@FindBy (how=How.ID, using ="years")
	public static WebElement years;
	
	@FindBy (how=How.XPATH, using ="//input[@data-qa='first_name']")
	public static WebElement first_Name;
	
	@FindBy (how=How.XPATH, using ="//input[@data-qa='last_name']")
	public static WebElement last_name; 
	
	@FindBy (how=How.ID, using="company")
	public static WebElement input_company;
	
	@FindBy (how=How.ID, using ="address1")
	public static WebElement input_addr1;
	
	@FindBy (how=How.ID, using="address2")
	public static WebElement input_addr2;
	
	@FindBy (how=How.CSS, using ="#country")
	public static WebElement country;
	
	@FindBy (how=How.ID, using="state")
	public static WebElement input_state;
	
	
	@FindBy (how=How.ID, using ="city")
	public static WebElement input_city;
	
	@FindBy (how=How.XPATH, using ="//input[@data-qa='zipcode']")
	public static WebElement input_zipcode;
	
	@FindBy (how=How.ID, using ="mobile_number")
	public static WebElement mobile_number;
	
	@FindBy (how=How.XPATH, using="//button[normalize-space()='Create Account']")
	public static WebElement create_account;
	
	@FindBy (how=How.XPATH, using ="//b[normalize-space()='Account Created!']")
	public static WebElement msg_obt;

	
	
	// ------------------------Create methods ---------------
	
	public void URL(String url) {
		driver.get(url);
	}
	
	public void click_signLog() {
		sign_login.click();
		
	}
	
	public void input_name(String n) {
		name.sendKeys(n);
		
	}
	
	public void input_mail(String e) {
		mail_address.sendKeys(e);
		
	}
	
	public void bt_signup() {
		bt_signup.click();
		
	}
	
	public void choose_sex(String title) {
		
		if(title.equals("Mr")) {
			Mr.click();
			
		}
		else {
			Mrs.click();
		}
		
		
	}
	
	public void input_password(String p) {
		input_password.sendKeys(p);
		
	}
	
	public void select_birth(String d, String m, String y) {
		
		Select select= new Select (day);
		select.selectByValue(d);
		
		Select sel2= new Select (month);
		sel2.selectByValue(m);
		
		Select sel3= new Select (years);
		sel3.selectByValue(y);
	}
	
	
	public void first_last_name(String fn,String l) {
		 first_Name.sendKeys(fn);
		 last_name.sendKeys(l);
		
	}
	
	
	public void input_company(String c) {
		input_company.sendKeys(c);
		
	}
	
	public void addr(String addr1, String addr2) {
		input_addr1.sendKeys(addr1);
		input_addr2.sendKeys(addr2);
		
	}
	
	public void country (String cr) {
		country.sendKeys(cr);
		
	}
	
	public void stat_city(String s, String c) {
		input_state.sendKeys(s);
		input_city.sendKeys(c);
		
		
	}
	
	public void zip_number(String z, String n) {
		input_zipcode.sendKeys(z);
		mobile_number.sendKeys(n);
		
	}
	
	public void bt_create_account() {
		create_account.click();
	}
	
	public String save_user() {
		String resutl_obt;
		resutl_obt=msg_obt.getText();
		return resutl_obt;
	}
	
	
	
}
