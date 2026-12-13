package StepDefinition;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import Hooks.SetUp;
import Pageobject.POM_connexion;
import Pageobject.page_object_CreateAccount;
import io.cucumber.java.en.*;

public class StepDefinition_conctionUser{
	
	public static WebDriver driver = SetUp.driver;
	
	POM_connexion Login = new POM_connexion(driver);
	page_object_CreateAccount connection= new page_object_CreateAccount(driver);
	
	@Given("ouvrir url page home {string}")
	public void ouvrir_url_page_home(String string) {
		connection.URL(string);
	   
	}

	@Given("cliquer sur le bt signup\\/login")
	public void cliquer_sur_le_bt_signup_login() {
		connection.click_signLog();


	}

	@When("saisir l address mail {string}")
	public void saisir_l_address_mail(String string) {
		Login.input_email(string);
	}

	@When("saisir le password {string}")
	public void saisir_le_password(String string) {
		Login.input_pass(string);
	}

	@When("cliquer sur le bt login")
	public void cliquer_sur_le_bt_login() {
		Login.Login_BT();
	}

	@Then("verifier le nom de profile {string}")
	public void verifier_le_nom_de_profile(String string) {
	   Assertions.assertEquals(Login.verify_profil(), string);
	}
	
}