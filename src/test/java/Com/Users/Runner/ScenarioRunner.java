package Com.Users.Runner;

import org.junit.runner.RunWith;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features=".\\src\\test\\java\\Com\\Gmail\\Users\\Features\\Scenario.feature",
		glue="Com.Gmail.Users.StepDef",
		plugin = {"pretty", "html:Reports/cucumber-reports.html"}		
		)

public class ScenarioRunner extends AbstractTestNGCucumberTests{

}
