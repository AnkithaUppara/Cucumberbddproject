package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"C:\\Users\\USER\\eclipse-workspace\\cucumberbddproject\\Allfeaturefiles\\login.feature","C:\\Users\\USER\\eclipse-workspace\\cucumberbddproject\\Allfeaturefiles\\support.feature"},
glue = {"Stepdefination"},
plugin = {"pretty", "html:target/cucumber-reports"},
monochrome = true,
dryRun=false,
publish = true)

public class testrunner extends AbstractTestNGCucumberTests {
	

}
