package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "./src/test/java/Features",glue="./src/test/java/Step_Definition",dryRun = false)
public class TestNG_Runner_Class  extends AbstractTestNGCucumberTests{

}
