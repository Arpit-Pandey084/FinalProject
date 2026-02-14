package hooks;

import io.cucumber.java.After;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import stepdefinitions.ValidateSearchStep;
import utils.ScreenshotUtil;
public class Hooks {
 @Before
 public void setup()
 {
	 System.out.println("=== Test Started ==== ");
 }
 @After
 public void tearDown(Scenario scenario)
 {
	 if(scenario.isFailed())
	 {
		 String path=ScreenshotUtil.captureScreenshot(ValidateSearchStep.driver, scenario.getName());
		 System.out.println("Screenshot saved at: "+path);
		 byte[] screenshot=((TakesScreenshot) ValidateSearchStep.driver).getScreenshotAs(OutputType.BYTES);
		 scenario.attach(screenshot,"image/png","Failed Screenshot");
	
	 }
	 System.out.println("=== Test Finished ====");
 }
}
