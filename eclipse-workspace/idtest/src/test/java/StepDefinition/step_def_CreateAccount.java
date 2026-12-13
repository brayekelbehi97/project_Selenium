package StepDefinition;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.util.Assert;
import org.junit.jupiter.api.Assertions;
import Hooks.SetUp;
import Pageobject.page_object_CreateAccount;
import io.cucumber.java.en.*;



public class step_def_CreateAccount{
	
	public  WebDriver driver =SetUp.driver;
	
	page_object_CreateAccount account = new page_object_CreateAccount(driver);
	
	@Given("open url home page {string}")
	public void open_url_home_page(String string) {
	    account.URL(string);
	}

	@When("click on signup_login")
	public void click_on_signup_login() {
		account.click_signLog();
	}

	@When("saisir name {string}")
	public void saisir_name(String string) {
		account.input_name(string);
	}

	@When("input email address {string}")
	public void input_email_address(String string) {
		account.input_mail(string);
	}

	@When("click on bt {string}")
	public void click_on_bt(String string) {
		account.bt_signup();
	}

	@When("select bt radio {string}")
	public void select_bt_radio(String string) {
		account.choose_sex(string);
	}

	@When("input pwd {string}")
	public void input_pwd(String string) {
		account.input_password(string);
	}

	@When("choose date of birth {string} , {string} et {string}")
	public void choose_date_of_birth_et(String string, String string2, String string3) {
		account.select_birth(string, string2, string3);
	}

	@When("input firstname {string} and lastname {string}")
	public void input_firstname_and_lastname(String string, String string2) {
		account.first_last_name(string, string2);
	}

	@When("input company {string}")
	public void input_company(String string) {
		account.input_company(string);
	}

	@When("input address1 {string} and address2 {string}")
	public void input_address1_and_address2(String string, String string2) {
		account.addr(string, string2);
	}

	@When("choose country {string}")
	public void choose_country(String string) {
		account.country(string);
	}

	@When("input state {string} and city {string}")
	public void input_state_and_city(String string, String string2) {
		account.stat_city(string, string2);
	}

	@When("input zipcode {string} and mobile number {string}")
	public void input_zipcode_and_mobile_number(String string, String string2) {
		account.zip_number(string, string2);
	}

	@Then("click on bt create account")
	public void click_on_bt_create_account() {
		account.bt_create_account();
		System.out.println("account created");
	}
	
	
	   
	

	
	
	
	
	
	
	
	
}