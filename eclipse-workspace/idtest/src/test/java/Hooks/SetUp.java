package Hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.Before;
import io.cucumber.java.*;

public class SetUp {
	
	public static WebDriver driver; 
	
	
    @Before
	public void initial () {
		driver= driverManager.getDriver();
	}
	
    @BeforeStep
    public void debut_etape () {
    	System.out.println("etape en cours");
    }
	
	
	@AfterStep
	public void takeScreenshot(Scenario scenario) {
		final byte []screenshot= ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		scenario.attach(screenshot, "image/png", "image");
		
	}
	
	@After
	public void finish() {
		driver.close();
	}
	
}